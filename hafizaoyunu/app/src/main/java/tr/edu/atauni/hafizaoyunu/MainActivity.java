package tr.edu.atauni.hafizaoyunu;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.os.Build;
import android.graphics.Color;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        // Tema renklerini uygula
        int primaryColor = ThemeManager.getPrimaryColor(this);
        int lightColor = ThemeManager.getLightColor(this);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(primaryColor);
        }
        View root = findViewById(android.R.id.content);
        root.setBackgroundColor(lightColor);
        
        MaterialButton basla = findViewById(R.id.baslaBtn);
        TextInputEditText isimText = findViewById(R.id.isimText);
        FloatingActionButton themeButton = findViewById(R.id.themeButton);
        FloatingActionButton highScoresButton = findViewById(R.id.highScoresButton);
        
        // Tema butonunun rengini güncelle
        updateThemeButtonColor(themeButton);
        updateHighScoresButtonColor(highScoresButton);
        
        // Başla butonunun rengini tema rengine uygula
        applyThemeColors(basla);
        
        basla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String isim = isimText.getText().toString();
                if (isim.trim().isEmpty()) {
                    isim = "Oyuncu"; // Varsayılan isim
                }
                Intent i = new Intent(getApplicationContext(), ZorlukSecimi.class);
                i.putExtra("ism", isim);
                startActivity(i);
            }
        });

        themeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(getApplicationContext(), TemaSecimi.class);
                startActivity(i);
            }
        });

        highScoresButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(getApplicationContext(), HighScoresActivity.class);
                startActivity(i);
            }
        });
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        // Tema değişikliği sonrası buton ve arkaplan rengini güncelle
        int primaryColor = ThemeManager.getPrimaryColor(this);
        int lightColor = ThemeManager.getLightColor(this);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(primaryColor);
        }
        View root = findViewById(android.R.id.content);
        root.setBackgroundColor(lightColor);

        FloatingActionButton themeButton = findViewById(R.id.themeButton);
        FloatingActionButton highScoresButton = findViewById(R.id.highScoresButton);
        MaterialButton basla = findViewById(R.id.baslaBtn);
        updateThemeButtonColor(themeButton);
        updateHighScoresButtonColor(highScoresButton);
        applyThemeColors(basla);
    }
    
    private void updateThemeButtonColor(FloatingActionButton themeButton) {
        int primaryColor = ThemeManager.getPrimaryColor(this);
        themeButton.setBackgroundTintList(android.content.res.ColorStateList.valueOf(primaryColor));
        themeButton.setImageTintList(android.content.res.ColorStateList.valueOf(0xFFFFFFFF)); // İkon rengi beyaz
    }

    private void updateHighScoresButtonColor(FloatingActionButton highScoresButton) {
        int primaryColor = ThemeManager.getPrimaryColor(this);
        highScoresButton.setBackgroundTintList(android.content.res.ColorStateList.valueOf(primaryColor));
        highScoresButton.setImageTintList(android.content.res.ColorStateList.valueOf(0xFFFFFFFF));
    }

    private void applyThemeColors(MaterialButton button) {
        int primaryColor = ThemeManager.getPrimaryColor(this);
        button.setBackgroundTintList(android.content.res.ColorStateList.valueOf(primaryColor));
    }
}
