package tr.edu.atauni.hafizaoyunu;

import androidx.appcompat.app.AppCompatActivity;
import androidx.gridlayout.widget.GridLayout;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.animation.AccelerateDecelerateInterpolator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class oyunEkrani extends AppCompatActivity {
    int sonkart=0;
    boolean bekle=false;
    boolean isShowingPreview = false;
    int kullanimHakki=10;
    int dogruTahmin=0;
    TextView movesCounter;
    String zorluk = "orta";
    int satir = 2;
    int sutun = 2;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_oyun_ekrani);
        Intent intnt = getIntent();
        String isim = intnt.getStringExtra("ism");
        zorluk = intnt.getStringExtra("zorluk");
        satir = intnt.getIntExtra("satir", 2);
        sutun = intnt.getIntExtra("sutun", 2);
        kullanimHakki = intnt.getIntExtra("hamleHakki", 10);
        
        TextView karsilama = findViewById(R.id.karsilamaTv);
        movesCounter = findViewById(R.id.movesCounter);
        
        // Tema renklerini al
        int primaryColor = ThemeManager.getPrimaryColor(this);
        int lightColor = ThemeManager.getLightColor(this);

        // Status bar rengini ayarla
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(primaryColor);
        }

        // Arka planı açık tema rengine ayarla
        View root = findViewById(android.R.id.content);
        root.setBackgroundColor(lightColor);
        
        // Hamle sayacının rengini tema rengine uygula
        movesCounter.setTextColor(primaryColor);
        
        karsilama.setText(String.format(getString(R.string.game_welcome), isim));
        updateMovesCounter();
        
        GridLayout gd = findViewById(R.id.grdLyt);
        // GridLayout arkaplanını ayarla
        gd.setBackgroundColor(lightColor);

        final int adet=satir*sutun;
        gd.setColumnCount(sutun);
        gd.setRowCount(satir);
        
        // Kart eşleştirme algoritması: Her çift için bir resim, büyük gridlerde döngüyle tekrar
        int[] kartResimleri = {0,2,4,6,8,10,12,14}; // 8 farklı resim
        int toplamCift = adet/2;
        List<Integer> kartResIdList = new ArrayList<>();
        for(int i=0; i<toplamCift; i++) {
            int resId = kartResimleri[i % kartResimleri.length];
            kartResIdList.add(resId);
            kartResIdList.add(resId);
        }
        Collections.shuffle(kartResIdList);
        
        Kart[] kartlar = new Kart[adet];
        for(int i =0;i<adet;i++) {
            int resId = kartResIdList.get(i);
            int renkIndex = i % 8;
            kartlar[i] = new Kart(getApplicationContext(), resId, i+10, renkIndex);

            // GridLayout.LayoutParams ile kart boyutunu ağırlık kullanarak ayarla
            GridLayout.LayoutParams params = new GridLayout.LayoutParams(
                    GridLayout.spec(GridLayout.UNDEFINED, 1f),
                    GridLayout.spec(GridLayout.UNDEFINED, 1f)
            );
            params.width = 0;
            params.height = 0;
            params.setMargins(8, 8, 8, 8); // Kartlar arası boşluğu artır
            kartlar[i].setLayoutParams(params);

            kartlar[i].setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Önizleme sırasında veya bekleme durumunda tıklamaları engelle
                    if (isShowingPreview || bekle) {
                        return;
                    }

                    if(kullanimHakki<1) {
                        Intent i = new Intent(getApplicationContext(),Sonuc.class);
                        i.putExtra("kazandiMi","hayır");
                        i.putExtra("zorluk", zorluk);
                        i.putExtra("playerName", getIntent().getStringExtra("ism"));
                        startActivity(i);
                        return;
                    }
                    final Kart suankiKart = (Kart)v;
                    if(suankiKart.acikMi==true || bekle==true) {
                        return;
                    }
                    SoundManager.playFlipSound();
                    suankiKart.dondur();
                    if(sonkart>0) {
                        final Kart oncekiKart = findViewById(sonkart);
                        if(oncekiKart.resId == suankiKart.resId) {
                            SoundManager.playSuccessSound();
                            dogruTahmin+=2;
                            oncekiKart.eslesti=true;
                            suankiKart.eslesti=true;
                            
                            animateMatch(oncekiKart);
                            animateMatch(suankiKart);

                            if(dogruTahmin == adet) {
                                Intent i = new Intent(getApplicationContext(),Sonuc.class);
                                i.putExtra("kazandiMi","evet");
                                i.putExtra("zorluk", zorluk);
                                i.putExtra("playerName", getIntent().getStringExtra("ism"));
                                i.putExtra("kalanHamle", kullanimHakki);
                                startActivity(i);
                                return;
                            }
                        } else {
                            SoundManager.playFailSound();
                            bekle = true;
                            kullanimHakki--;
                            updateMovesCounter();
                            Handler h1= new Handler();
                            h1.postDelayed(new Runnable() {
                                @Override
                                public void run() {
                                    oncekiKart.dondur();
                                    suankiKart.dondur();
                                    bekle=false;
                                }
                            },2000);
                        }
                        sonkart=0;
                    } else {
                        sonkart = suankiKart.getId();
                    }
                }
            });
        }
        for(Kart k: kartlar) {
            gd.addView(k);
        }

        // Kartları başlangıçta göster ve sonra kapat
        showCardsPreview(kartlar);

        // Ses yöneticisini başlat
        SoundManager.init(this);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        SoundManager.release(); // Kaynakları serbest bırak
    }

    private void showCardsPreview(final Kart[] kartlar) {
        isShowingPreview = true;
        
        // Tüm kartları aç
        for (Kart kart : kartlar) {
            kart.dondur(true); // Önizleme için açıldığını belirt
        }

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Tüm kartları kapat
                for (Kart kart : kartlar) {
                    kart.dondur(true); // Önizleme için kapandığını belirt
                }
                isShowingPreview = false; // Önizleme bitti
            }
        }, 3000); // 3 saniye bekle
    }

    private void animateMatch(Kart kart) {
        ObjectAnimator scaleAnimator = ObjectAnimator.ofPropertyValuesHolder(
                kart,
                PropertyValuesHolder.ofFloat("scaleX", 1.0f, 1.2f, 1.0f),
                PropertyValuesHolder.ofFloat("scaleY", 1.0f, 1.2f, 1.0f)
        );
        scaleAnimator.setDuration(500);
        scaleAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        scaleAnimator.start();
    }

    private void updateMovesCounter() {
        if (movesCounter != null) {
            movesCounter.setText(String.format(getString(R.string.moves_left), kullanimHakki));
        }
    }
}
