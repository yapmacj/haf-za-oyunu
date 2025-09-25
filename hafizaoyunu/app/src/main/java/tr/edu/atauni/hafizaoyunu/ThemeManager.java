package tr.edu.atauni.hafizaoyunu;

import android.content.Context;
import android.content.SharedPreferences;

public class ThemeManager {
    private static final String PREF_NAME = "ThemePrefs";
    private static final String KEY_THEME = "selected_theme";
    
    public static String getCurrentTheme(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getString(KEY_THEME, "pink");
    }
    
    public static int getCardBackgroundResource(Context context) {
        String theme = getCurrentTheme(context);
        switch (theme) {
            case "blue":
                return R.drawable.card_background_blue;
            case "green":
                return R.drawable.card_background_green;
            case "purple":
                return R.drawable.card_background_purple;
            case "orange":
                return R.drawable.card_background_orange;
            case "red":
                return R.drawable.card_background_red;
            case "teal":
                return R.drawable.card_background_teal;
            case "indigo":
                return R.drawable.card_background_indigo;
            case "brown":
                return R.drawable.card_background_brown;
            default:
                return R.drawable.card_background_dark_pink;
        }
    }
    
    public static int getPrimaryColor(Context context) {
        String theme = getCurrentTheme(context);
        switch (theme) {
            case "blue":
                return 0xFF2196F3; // Blue
            case "green":
                return 0xFF4CAF50; // Green
            case "purple":
                return 0xFF9C27B0; // Purple
            case "orange":
                return 0xFFFF9800; // Orange
            case "red":
                return 0xFFF44336; // Red
            case "teal":
                return 0xFF009688; // Teal
            case "indigo":
                return 0xFF3F51B5; // Indigo
            case "brown":
                return 0xFF795548; // Brown
            default:
                return 0xFFE91E63; // Pink
        }
    }
    
    public static int getThemeColor(String theme) {
        switch (theme) {
            case "blue":
                return 0xFF2196F3;
            case "green":
                return 0xFF4CAF50;
            case "purple":
                return 0xFF9C27B0;
            case "orange":
                return 0xFFFF9800;
            case "red":
                return 0xFFF44336;
            case "teal":
                return 0xFF009688;
            case "indigo":
                return 0xFF3F51B5;
            case "brown":
                return 0xFF795548;
            default:
                return 0xFFE91E63;
        }
    }
    
    public static int getLightColor(Context context) {
        String theme = getCurrentTheme(context);
        switch (theme) {
            case "blue": return 0xFFE3F2FD;
            case "green": return 0xFFE8F5E9;
            case "purple": return 0xFFF3E5F5;
            case "orange": return 0xFFFFF3E0;
            case "red": return 0xFFFFEBEE;
            case "teal": return 0xFFE0F2F1;
            case "indigo": return 0xFFE8EAF6;
            case "brown": return 0xFFD7CCC8;
            default: return 0xFFFCE4EC; // Pink
        }
    }
} 