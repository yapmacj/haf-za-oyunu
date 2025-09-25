package tr.edu.atauni.hafizaoyunu;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;

public class SoundManager {

    private static SoundPool soundPool;
    private static int flipSound, successSound, failSound;

    public static void init(Context context) {
        AudioAttributes audioAttributes = new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build();

        soundPool = new SoundPool.Builder()
                .setMaxStreams(5)
                .setAudioAttributes(audioAttributes)
                .build();

        // Ses dosyalarını yükle (dosyalar eklendiğinde çalışacak)
        flipSound = soundPool.load(context, R.raw.card_flip, 1);
        successSound = soundPool.load(context, R.raw.match_success, 1);
        failSound = soundPool.load(context, R.raw.match_fail, 1);
    }

    public static void playFlipSound() {
        if (soundPool != null) {
            soundPool.play(flipSound, 1.0f, 1.0f, 1, 0, 1.0f);
        }
    }

    public static void playSuccessSound() {
        if (soundPool != null) {
            soundPool.play(successSound, 1.0f, 1.0f, 1, 0, 1.0f);
        }
    }

    public static void playFailSound() {
        if (soundPool != null) {
            soundPool.play(failSound, 1.0f, 1.0f, 1, 0, 1.0f);
        }
    }

    public static void release() {
        if (soundPool != null) {
            soundPool.release();
            soundPool = null;
        }
    }
} 