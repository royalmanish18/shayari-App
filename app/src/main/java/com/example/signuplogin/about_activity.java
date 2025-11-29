package com.example.signuplogin;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class about_activity extends AppCompatActivity {

    private TextView tvAboutContent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // Show Up Button in ActionBar
        if(getSupportActionBar() != null){
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("About My Shayari");
        }

        tvAboutContent = findViewById(R.id.tvAboutContent);

        // Full About Content with Photos Mentioned
        String aboutText = "Welcome to My Shayari! 🌸\n\n" +
                "My Shayari App आपके लिए लाया है पूरी दुनिया की Shayari सिर्फ एक App में। अब आप अपनी पसंदीदा Shayari के साथ beautiful photos / pictures भी देख सकते हैं! 📷✨\n\n" +

                "Features:\n" +
                "• Love Shayari ❤️\n" +
                "• Funny Shayari 😂\n" +
                "• Sad Shayari 😢\n" +
                "• Romantic Shayari 💞\n" +
                "• Attitude / Gangster Shayari 😎\n" +
                "• Motivational / Inspirational Shayari 💪\n" +
                "• Friendship / Dost Shayari 👬\n" +
                "• Army & Police Shayari 🇮🇳\n" +
                "• Festival & Special Shayari 🎉\n" +
                "• Photos / Pictures with Shayari 📸\n\n" +
                "Other Features:\n" +
                "• Random Shayari – हर बार नया अनुभव\n" +
                "• Favorite – अपनी पसंदीदा Shayari save करें\n" +
                "• Share – WhatsApp, Instagram, Facebook पर साझा करें\n" +
                "• Copy – Shayari आसानी से copy करें\n\n" +
                "Developer: Manish Kumar\n" +
                "Contact: 📧 manishkumar8877028828@gmail.com\n\n" +
                "Thank you for using My Shayari! ❤️";

        tvAboutContent.setText(aboutText);
    }

    // Back button press -> HomeActivity
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(about_activity.this, Home_Activity.class);
        // Clear all intermediate activities and bring MainActivity to top
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish();
    }



    // ActionBar up arrow -> HomeActivity
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if(item.getItemId() == android.R.id.home){
            Intent intent = new Intent(about_activity.this, Home_Activity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
