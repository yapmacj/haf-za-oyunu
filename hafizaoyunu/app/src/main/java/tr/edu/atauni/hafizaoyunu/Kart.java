package tr.edu.atauni.hafizaoyunu;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.animation.AccelerateDecelerateInterpolator;

import androidx.appcompat.widget.AppCompatButton;

public class Kart extends AppCompatButton {
    Drawable arkaPlan, onPlan;
    Boolean acikMi=false;
    int resId;
    Boolean  eslesti=false;
    Context context;
    
    public Kart(Context cnt, int resimId, int kartId, int renkIndex) {
        super(cnt);
        setId(kartId);
        resId=resimId;
        context = cnt;
        
        // Tema rengine göre arka plan ayarla
        updateBackground();
        
        // Kart resmini ayarla
        if(resimId == 0) {
            onPlan = cnt.getDrawable(R.drawable.kart1);
        }
        if(resimId == 2) {
            onPlan = cnt.getDrawable(R.drawable.kart2);
        }
        if(resimId == 4) {
            onPlan = cnt.getDrawable(R.drawable.kart3);
        }
        if(resimId == 6) {
            onPlan = cnt.getDrawable(R.drawable.kart4);
        }
        if(resimId == 8) {
            onPlan = cnt.getDrawable(R.drawable.kart5);
        }
        if(resimId == 10) {
            onPlan = cnt.getDrawable(R.drawable.kart6);
        }
        if(resimId == 12) {
            onPlan = cnt.getDrawable(R.drawable.kart7);
        }
        if(resimId == 14) {
            onPlan = cnt.getDrawable(R.drawable.kart8);
        }
        setBackground(arkaPlan);
    }
    
    public void updateBackground() {
        // Tema yöneticisinden güncel arka planı al
        arkaPlan = context.getDrawable(ThemeManager.getCardBackgroundResource(context));
    }
    
    // Normal oyun içi döndürme
    public void dondur() {
        dondur(false);
    }
    
    // Önizleme için veya normal oyun için döndürme
    public void dondur(boolean isPreview) {
        if(eslesti && !isPreview) { // Eğer eşleşmişse ve bu bir önizleme değilse, döndürme
            return;
        }

        ObjectAnimator animator = ObjectAnimator.ofFloat(this, "rotationY", 0f, 90f);
        animator.setInterpolator(new AccelerateDecelerateInterpolator());
        animator.setDuration(250);
        animator.addListener(new android.animation.AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(android.animation.Animator animation) {
                if (acikMi) {
                    setBackground(arkaPlan);
                    acikMi = false;
                } else {
                    setBackground(onPlan);
                    acikMi = true;
                }
                // Kartın arkasını çevir
                setRotationY(-90); // Görüntü değişiminden sonra açıyı anında ayarla
                ObjectAnimator reverseAnimator = ObjectAnimator.ofFloat(Kart.this, "rotationY", -90f, 0f);
                reverseAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                reverseAnimator.setDuration(250);
                reverseAnimator.start();
            }
        });
        animator.start();
    }
}
