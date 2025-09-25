package tr.edu.atauni.hafizaoyunu;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HighScoreManager {

    private static final String PREFS_NAME = "HighScores";
    private static final String KEY_SCORES = "scores";
    private static final int MAX_SCORES = 5;

    // Skorları getir
    public static List<Score> getHighScores(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString(KEY_SCORES, null);
        if (json == null) {
            return new ArrayList<>();
        }
        Type type = new TypeToken<ArrayList<Score>>() {}.getType();
        return new Gson().fromJson(json, type);
    }

    // Yeni skor ekle
    public static void addScore(Context context, Score newScore) {
        List<Score> scores = getHighScores(context);
        scores.add(newScore);
        Collections.sort(scores); // Puanları sırala

        // Sadece en iyi 5 skoru tut
        if (scores.size() > MAX_SCORES) {
            scores = scores.subList(0, MAX_SCORES);
        }

        saveScores(context, scores);
    }

    // Skorları kaydet
    private static void saveScores(Context context, List<Score> scores) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        String json = new Gson().toJson(scores);
        editor.putString(KEY_SCORES, json);
        editor.apply();
    }
} 