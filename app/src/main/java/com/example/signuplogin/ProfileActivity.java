package com.example.signuplogin;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class ProfileActivity extends AppCompatActivity {

    EditText editName, editUsername;
    Button saveButton;
    String uid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // --- Initialize Views ---
        editName = findViewById(R.id.editName);
        editUsername = findViewById(R.id.editUsername);
        saveButton = findViewById(R.id.saveButton);

        // --- Get UID and current data from SharedPreferences ---
        SharedPreferences prefs = getSharedPreferences("UserSession", MODE_PRIVATE);
        uid = prefs.getString("uid", null); // UID of logged-in user
        if (uid == null) {
            Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Pre-fill the current name and username
        editName.setText(prefs.getString("name", ""));
        editUsername.setText(prefs.getString("username", ""));

        // --- Save Button Click ---
        saveButton.setOnClickListener(v -> {
            String newName = editName.getText().toString().trim();
            String newUsername = editUsername.getText().toString().trim();

            if (newName.isEmpty() || newUsername.isEmpty()) {
                Toast.makeText(this, "Name and Username cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            // --- Update Firebase under same UID ---
            DatabaseReference reference = FirebaseDatabase.getInstance().getReference("users").child(uid);
            reference.child("name").setValue(newName);
            reference.child("username").setValue(newUsername);

            // --- Update SharedPreferences for immediate Drawer update ---
            prefs.edit()
                    .putString("name", newName)
                    .putString("username", newUsername)
                    .apply();

            Toast.makeText(this, "Profile updated successfully!", Toast.LENGTH_SHORT).show();
        });
    }

    // Optional: handle back press
    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }
}
