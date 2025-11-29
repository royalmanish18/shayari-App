package com.example.signuplogin;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class activity_privacy_policy extends AppCompatActivity {

    private TextView tvPrivacyContent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_privacy_policy);

        // Show Up Button in ActionBar
        if(getSupportActionBar() != null){
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Privacy Policy");
        }

        tvPrivacyContent = findViewById(R.id.tvPrivacyContent);

        String privacyText = "Welcome to My Shayari! 🌸\n\n" +
                "1. Information We Collect:\n" +
                "We do not collect any personal information. All content is for reading and sharing purposes only.\n\n" +
                "2. Ads & Analytics:\n" +
                "Our app may display ads. Anonymous analytics data may be collected to improve user experience.\n\n" +
                "3. Sharing:\n" +
                "You can share Shayari content via WhatsApp, Instagram, Facebook, and other social apps.\n\n" +
                "4. Data Security:\n" +
                "We do not store your personal data. Any data shared through social apps is handled by those platforms.\n\n" +
                "5. Changes to This Policy:\n" +
                "We may update this privacy policy from time to time. Changes will be reflected here.\n\n" +
                "Contact Us:\n" +
                "If you have any questions about this privacy policy, contact us at: \n" +
                "📧 manishkumar8877028828@gmail.com\n\n" +
                "Thank you for using My Shayari! ❤️";

        tvPrivacyContent.setText(privacyText);
    }

    // Handle Back Button Press
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(activity_privacy_policy.this, Home_Activity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish();
    }

    // Handle ActionBar Up Button
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if(item.getItemId() == android.R.id.home){
            Intent intent = new Intent(activity_privacy_policy.this, Home_Activity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

}
