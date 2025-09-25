package tr.edu.atauni.hafizaoyunu;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class TemaSecimi extends AppCompatActivity {

    private SharedPreferences sharedPreferences;
    private static final String PREF_NAME = "ThemePrefs";
    private static final String KEY_THEME = "selected_theme";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tema_secimi);

        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);

        View pinkThemeBtn = findViewById(R.id.pinkThemeBtn);
        View blueThemeBtn = findViewById(R.id.blueThemeBtn);
        View greenThemeBtn = findViewById(R.id.greenThemeBtn);
        View purpleThemeBtn = findViewById(R.id.purpleThemeBtn);
        View orangeThemeBtn = findViewById(R.id.orangeThemeBtn);
        View redThemeBtn = findViewById(R.id.redThemeBtn);
        View tealThemeBtn = findViewById(R.id.tealThemeBtn);
        View indigoThemeBtn = findViewById(R.id.indigoThemeBtn);

        // Mevcut temayı göster
        updateCurrentThemeDisplay();

        pinkThemeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveTheme("pink");
                updateCurrentThemeDisplay();
            }
        });

        blueThemeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveTheme("blue");
                updateCurrentThemeDisplay();
            }
        });

        greenThemeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveTheme("green");
                updateCurrentThemeDisplay();
            }
        });

        purpleThemeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveTheme("purple");
                updateCurrentThemeDisplay();
            }
        });

        orangeThemeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveTheme("orange");
                updateCurrentThemeDisplay();
            }
        });

        redThemeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveTheme("red");
                updateCurrentThemeDisplay();
            }
        });

        tealThemeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveTheme("teal");
                updateCurrentThemeDisplay();
            }
        });

        indigoThemeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveTheme("indigo");
                updateCurrentThemeDisplay();
            }
        });
    }

    private void saveTheme(String theme) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_THEME, theme);
        editor.apply();
    }

    private void updateCurrentThemeDisplay() {
        String currentTheme = sharedPreferences.getString(KEY_THEME, "pink");
        TextView currentThemeText = findViewById(R.id.currentThemeText);
        currentThemeText.setText("Mevcut Tema: " + getThemeDisplayName(currentTheme));
    }

    private String getThemeDisplayName(String theme) {
        switch (theme) {
            case "pink": return "Pembe";
            case "blue": return "Mavi";
            case "green": return "Yeşil";
            case "purple": return "Mor";
            case "orange": return "Turuncu";
            case "red": return "Kırmızı";
            case "teal": return "Turkuaz";
            case "indigo": return "İndigo";
            default: return "Pembe";
        }
    }
} 