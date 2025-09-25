package tr.edu.atauni.hafizaoyunu;

import java.io.Serializable;

public class Score implements Serializable, Comparable<Score> {
    private String playerName;
    private int score; // Kalan hamle sayısı

    public Score(String playerName, int score) {
        this.playerName = playerName;
        this.score = score;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getScore() {
        return score;
    }

    // Yüksek puana göre sıralama yapmak için
    @Override
    public int compareTo(Score other) {
        return Integer.compare(other.score, this.score); // Büyükten küçüğe
    }
} 