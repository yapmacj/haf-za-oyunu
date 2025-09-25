package tr.edu.atauni.hafizaoyunu;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;

public class HighScoresActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_high_scores);

        // Tema Renklerini Uygula
        int primaryColor = ThemeManager.getPrimaryColor(this);
        int lightColor = ThemeManager.getLightColor(this);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(primaryColor);
        }
        View root = findViewById(android.R.id.content);
        root.setBackgroundColor(lightColor);

        LinearLayout scoresContainer = findViewById(R.id.scoresContainer);
        List<Score> highScores = HighScoreManager.getHighScores(this);
        
        // Başlık rengini de tema rengi yap
        TextView titleText = findViewById(R.id.highScoresTitle);
        titleText.setTextColor(primaryColor);

        if (highScores.isEmpty()) {
            // Eğer hiç skor yoksa bir mesaj göster
            TextView noScoresText = new TextView(this);
            noScoresText.setText("Henüz kaydedilmiş bir skor yok.");
            noScoresText.setTextSize(18);
            noScoresText.setTextColor(primaryColor);
            scoresContainer.addView(noScoresText);
        } else {
            // Skorları ekrana ekle
            for (int i = 0; i < highScores.size(); i++) {
                Score score = highScores.get(i);
                View scoreView = getLayoutInflater().inflate(R.layout.score_item, scoresContainer, false);

                TextView rankText = scoreView.findViewById(R.id.rankText);
                TextView nameText = scoreView.findViewById(R.id.nameText);
                TextView scoreText = scoreView.findViewById(R.id.scoreText);

                rankText.setText((i + 1) + ".");
                nameText.setText(score.getPlayerName());
                scoreText.setText(String.valueOf(score.getScore()));
                
                // Yazı renklerini tema rengi yap
                rankText.setTextColor(primaryColor);
                nameText.setTextColor(primaryColor);
                scoreText.setTextColor(primaryColor);

                scoresContainer.addView(scoreView);
            }
        }
    }
} 