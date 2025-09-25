package tr.edu.atauni.hafizaoyunu;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.os.Build;
import android.graphics.Color;
import android.media.MediaPlayer;

import com.google.android.material.button.MaterialButton;

public class Sonuc extends AppCompatActivity {

    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sonuc);
        Intent i = getIntent();
        String sonuc;
        sonuc = i.getStringExtra("kazandiMi");
        String zorluk = i.getStringExtra("zorluk");
        
        TextView sonucTv = findViewById(R.id.sonucText);
        TextView resultDescription = findViewById(R.id.resultDescription);

        if(sonuc.equals("evet")) {
            sonucTv.setText(getString(R.string.congratulations));
            resultDescription.setText("Harika bir performans gösterdiniz!");
            playSound(R.raw.game_win);
            
            // Skoru kaydet
            String playerName = i.getStringExtra("playerName");
            int kalanHamle = i.getIntExtra("kalanHamle", 0);
            if (playerName != null) {
                HighScoreManager.addScore(this, new Score(playerName, kalanHamle));
            }

        } else {
            sonucTv.setText(getString(R.string.game_over));
            resultDescription.setText("Daha iyi şanslar bir dahaki sefere!");
            playSound(R.raw.game_lose);
        }

        // Buton işlevselliği
        MaterialButton playAgainBtn = findViewById(R.id.playAgainBtn);
        MaterialButton backToMenuBtn = findViewById(R.id.backToMenuBtn);

        // Tema renklerini uygula
        int primaryColor = ThemeManager.getPrimaryColor(this);
        int lightColor = ThemeManager.getLightColor(this);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(primaryColor);
        }
        View root = findViewById(android.R.id.content);
        root.setBackgroundColor(lightColor);
        
        // Buton renklerini uygula
        applyThemeColors(playAgainBtn, backToMenuBtn);

        playAgainBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Aynı zorlukta tekrar oyna
                Intent gameIntent = new Intent(Sonuc.this, oyunEkrani.class);
                gameIntent.putExtra("ism", "Oyuncu");
                gameIntent.putExtra("zorluk", zorluk);
                
                // Zorluk seviyesine göre parametreleri ayarla
                if ("kolay".equals(zorluk)) {
                    gameIntent.putExtra("satir", 2);
                    gameIntent.putExtra("sutun", 2);
                    gameIntent.putExtra("hamleHakki", 5);
                } else if ("orta".equals(zorluk)) {
                    gameIntent.putExtra("satir", 4);
                    gameIntent.putExtra("sutun", 4);
                    gameIntent.putExtra("hamleHakki", 20);
                } else if ("zor".equals(zorluk)) {
                    gameIntent.putExtra("satir", 5);
                    gameIntent.putExtra("sutun", 6);
                    gameIntent.putExtra("hamleHakki", 50);
                }
                
                startActivity(gameIntent);
                finish();
            }
        });

        backToMenuBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Ana menüye dön
                Intent mainIntent = new Intent(Sonuc.this, MainActivity.class);
                mainIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(mainIntent);
                finish();
            }
        });
    }

    private void playSound(int soundId) {
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        mediaPlayer = MediaPlayer.create(this, soundId);
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    private void applyThemeColors(MaterialButton... buttons) {
        int primaryColor = ThemeManager.getPrimaryColor(this);
        for (MaterialButton button : buttons) {
            button.setBackgroundTintList(android.content.res.ColorStateList.valueOf(primaryColor));
            button.setTextColor(0xFFFFFFFF);
            button.setStrokeColor(android.content.res.ColorStateList.valueOf(primaryColor));
        }
    }
}
