package com.fireaimx.panel;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {
    private Handler handler;
    private Runnable advance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        ImageView logo = findViewById(R.id.splash_logo);
        TextView subtitle = findViewById(R.id.splash_subtitle);

        AlphaAnimation fadeIn = new AlphaAnimation(0f, 1f);
        fadeIn.setDuration(1400);
        fadeIn.setFillAfter(true);
        logo.startAnimation(fadeIn);
        subtitle.startAnimation(fadeIn);

        handler = new Handler(Looper.getMainLooper());
        advance = () -> {
            if (!isFinishing() && !isDestroyed()) {
                startActivity(new Intent(SplashActivity.this, MainActivity.class));
                finish();
            }
        };
        handler.postDelayed(advance, 1800);
    }

    @Override
    protected void onDestroy() {
        if (handler != null && advance != null) handler.removeCallbacks(advance);
        super.onDestroy();
    }
}
