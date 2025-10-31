package com.example.signuplogin;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class EditProfileActivity extends AppCompatActivity {

    EditText editName, editUsername, editPassword;
    Button saveButton;
    ImageView togglePassword;
    boolean isPasswordVisible = false;
    String userId;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile); // Ensure your XML name is correct

        editName = findViewById(R.id.editName);
        editUsername = findViewById(R.id.editUsername);
        editPassword = findViewById(R.id.editPassword);
        saveButton = findViewById(R.id.saveButton);
        togglePassword = findViewById(R.id.togglePassword);

        // 🔑 Load userId from SharedPreferences
        userId = getSharedPreferences("UserSession", MODE_PRIVATE).getString("userId", null);


        if(userId == null){
            Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // 🔥 Load user data from Firebase
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("users").child(userId);
        ref.get().addOnCompleteListener(task -> {
            if(task.isSuccessful() && task.getResult().exists()){
                DataSnapshot snapshot = task.getResult();
                String name = snapshot.child("name").getValue(String.class);
                String username = snapshot.child("username").getValue(String.class);
                String password = snapshot.child("password").getValue(String.class);

                editName.setText(name);
                editUsername.setText(username);
                editPassword.setText(password);
            }
        });

        // 👁️ Toggle password visibility
        togglePassword.setOnClickListener(v -> {
            if(isPasswordVisible){
                editPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                togglePassword.setImageResource(R.drawable.ic_visibility_off);
                isPasswordVisible = false;
            } else {
                editPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                togglePassword.setImageResource(R.drawable.ic_visibility);
                isPasswordVisible = true;
            }
            editPassword.setSelection(editPassword.getText().length());
        });

        // 💾 Save updated profile
        saveButton.setOnClickListener(v -> {
            String name = editName.getText().toString().trim();
            String username = editUsername.getText().toString().trim();
            String password = editPassword.getText().toString().trim();

            if(name.isEmpty() || username.isEmpty() || password.isEmpty()){
                Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
                return;
            }

            if(!isPasswordStrong(password)){
                editPassword.setError("Weak password! Min 6 chars, 1 uppercase, 1 lowercase, 1 number");
                return;
            }

            // 🔑 Update Firebase node using userId
            DatabaseReference refUpdate = FirebaseDatabase.getInstance().getReference("users").child(userId);
            refUpdate.child("name").setValue(name);
            refUpdate.child("username").setValue(username);
            refUpdate.child("password").setValue(password)
                    .addOnCompleteListener(task -> {
                        if(task.isSuccessful()){
                            Toast.makeText(this, "Profile updated successfully", Toast.LENGTH_SHORT).show();

                            // 🔑 Update SharedPreferences username
                            getSharedPreferences("UserSession", MODE_PRIVATE).edit()
                                    .putString("username", username)
                                    .apply();
                        } else {
                            Toast.makeText(this, "Failed to update profile", Toast.LENGTH_SHORT).show();
                        }
                    });
        });
    }

    // ✅ Password strength validation
    private boolean isPasswordStrong(String password){
        String pattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{6,}$";
        return password.matches(pattern);
    }
}
