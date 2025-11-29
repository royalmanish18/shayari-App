package com.example.signuplogin;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Splash_Activity extends AppCompatActivity {

    private static final int SPLASH_DELAY = 2000; // 2 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);



        // Splash screen layout set karo
        setContentView(R.layout.activity_splash);

        // TextView aur ImageView find karo
        TextView textView = findViewById(R.id.textView);
        ImageView imageView = findViewById(R.id.imageView);

        // Animations load karo
        Animation textAnim = AnimationUtils.loadAnimation(this, R.anim.slide_fade);
        Animation imageAnim = AnimationUtils.loadAnimation(this, R.anim.zoom_in);

        // Animations start karo
        textView.startAnimation(textAnim);
        imageView.startAnimation(imageAnim);

        // SPLASH_DELAY ke baad LoginActivity open karo
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(Splash_Activity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        }, 2000);
    }
}
