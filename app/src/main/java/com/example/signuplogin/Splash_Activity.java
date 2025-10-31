package com.example.signuplogin;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

public class Splash_Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        // splash screen ka layout set karte hain
        setContentView(R.layout.activity_splash);

        // 2 second (2000 milliseconds) ke baad MainActivity open karo
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // MainActivity ko launch karo
                Intent intent = new Intent(Splash_Activity.this, LoginActivity.class);
                startActivity(intent);

                // Splash screen activity ko khatam kar do, taki back press pe wapas na aaye
                finish();
            }
        }, 2000);
    }
}