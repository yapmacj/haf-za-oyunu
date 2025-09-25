package tr.edu.atauni.hafizaoyunu;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.os.Build;
import android.graphics.Color;

import com.google.android.material.button.MaterialButton;

public class ZorlukSecimi extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_zorluk_secimi);

        String playerName = getIntent().getStringExtra("ism");

        // Oyuncu ismini göster
        TextView playerNameText = findViewById(R.id.playerNameText);
        playerNameText.setText(String.format(getString(R.string.player_welcome), playerName));

        MaterialButton kolayBtn = findViewById(R.id.kolayBtn);
        MaterialButton ortaBtn = findViewById(R.id.ortaBtn);
        MaterialButton zorBtn = findViewById(R.id.zorBtn);

        // Tema renklerini uygula
        int primaryColor = ThemeManager.getPrimaryColor(this);
        int lightColor = ThemeManager.getLightColor(this);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(primaryColor);
        }
        View root = findViewById(android.R.id.content);
        root.setBackgroundColor(lightColor);
        
        // Buton renklerini uygula
        applyThemeColors(kolayBtn, ortaBtn, zorBtn);

        kolayBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startGame(playerName, "kolay", 2, 2, 5);
            }
        });

        ortaBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startGame(playerName, "orta", 4, 4, 20);
            }
        });

        zorBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startGame(playerName, "zor", 5, 6, 50);
            }
        });
    }

    private void applyThemeColors(MaterialButton... buttons) {
        int primaryColor = ThemeManager.getPrimaryColor(this);
        for (MaterialButton button : buttons) {
            button.setBackgroundTintList(android.content.res.ColorStateList.valueOf(primaryColor));
        }
    }

    private void startGame(String playerName, String difficulty, int rows, int cols, int moves) {
        Intent intent = new Intent(ZorlukSecimi.this, oyunEkrani.class);
        intent.putExtra("ism", playerName);
        intent.putExtra("zorluk", difficulty);
        intent.putExtra("satir", rows);
        intent.putExtra("sutun", cols);
        intent.putExtra("hamleHakki", moves);
        startActivity(intent);
        finish();
    }
} 