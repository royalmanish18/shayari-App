package com.example.signuplogin;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.text.InputType;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.SignInButton;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

public class LoginActivity extends AppCompatActivity {

    EditText loginUsername, loginPassword;
    Button loginButton;
    TextView signupRedirectText, forgotPasswordText;
    ImageView loginPasswordToggle;
    boolean isLoginPasswordVisible = false;

    private boolean isInternetDialogShown = false;
    private static final int RC_SIGN_IN = 100;
    private GoogleSignInClient mGoogleSignInClient;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Auto-login check
        if (getSharedPreferences("UserSession", MODE_PRIVATE).getBoolean("isLoggedIn", false)) {
            startActivity(new Intent(LoginActivity.this, Home_Activity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_login);

        repeatInternetCheck();

        loginUsername = findViewById(R.id.login_username);
        loginPassword = findViewById(R.id.login_password);
        loginButton = findViewById(R.id.login_button);
        signupRedirectText = findViewById(R.id.signupRedirectText);
        loginPasswordToggle = findViewById(R.id.login_password_toggle);
        forgotPasswordText = findViewById(R.id.login_forgotPassword);
        SignInButton googleSignInButton = findViewById(R.id.google_signin_button);

        // Google Sign-In Config
        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestEmail()
                .build();
        mGoogleSignInClient = GoogleSignIn.getClient(this, gso);

        // Force Google chooser every time
        mGoogleSignInClient.signOut();

        googleSignInButton.setOnClickListener(v -> startGoogleSignIn());

        // Password show/hide toggle for login
        loginPasswordToggle.setOnClickListener(v -> {
            if (isLoginPasswordVisible) {
                loginPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                loginPasswordToggle.setImageResource(R.drawable.ic_visibility_off);
                isLoginPasswordVisible = false;
            } else {
                loginPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                loginPasswordToggle.setImageResource(R.drawable.ic_visibility);
                isLoginPasswordVisible = true;
            }
            loginPassword.setSelection(loginPassword.getText().length());
        });

        // Normal login
        loginButton.setOnClickListener(view -> {
            if (!validateUsername() | !validatePassword()) return;

            if (!isInternetAvailable()) {
                showPersistentInternetDialog();
                return;
            }

            checkUser();
        });

        signupRedirectText.setOnClickListener(view -> startActivity(new Intent(LoginActivity.this, SignupActivity.class)));

        forgotPasswordText.setOnClickListener(view -> {
            if (!isInternetAvailable()) {
                showPersistentInternetDialog();
            } else {
                showForgotPasswordDialog();
            }
        });
    }

    // Google Sign-In
    private void startGoogleSignIn() {
        mGoogleSignInClient.signOut().addOnCompleteListener(task -> {
            Intent signInIntent = mGoogleSignInClient.getSignInIntent();
            startActivityForResult(signInIntent, RC_SIGN_IN);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == RC_SIGN_IN) {
            Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);
            try {
                GoogleSignInAccount account = task.getResult(ApiException.class);
                if (account != null) {
                    String email = account.getEmail();
                    String name = account.getDisplayName();
                    checkGoogleUserInFirebase(email, name);
                }
            } catch (ApiException e) {
                Toast.makeText(this, "Google Sign-In Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void checkGoogleUserInFirebase(String email, String name) {
        DatabaseReference reference = FirebaseDatabase.getInstance().getReference("users");
        Query query = reference.orderByChild("email").equalTo(email);
        query.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                String userId;
                if (snapshot.exists()) {
                    userId = snapshot.getChildren().iterator().next().getKey();
                } else {
                    userId = reference.push().getKey();
                    reference.child(userId).child("email").setValue(email);
                    reference.child(userId).child("name").setValue(name);
                    reference.child(userId).child("username").setValue(email.split("@")[0]);
                }

                getSharedPreferences("UserSession", MODE_PRIVATE)
                        .edit()
                        .putBoolean("isLoggedIn", true)
                        .putString("userId", userId)
                        .putString("name", name)
                        .apply();

                startActivity(new Intent(LoginActivity.this, Home_Activity.class));
                finish();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(LoginActivity.this, "Firebase Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Username/email validation
    public Boolean validateUsername() {
        String val = loginUsername.getText().toString();
        if (val.isEmpty()) {
            loginUsername.setError("Username or Email cannot be empty");
            return false;
        } else {
            loginUsername.setError(null);
            return true;
        }
    }

    public Boolean validatePassword() {
        String val = loginPassword.getText().toString();
        if (val.isEmpty()) {
            loginPassword.setError("Password cannot be empty");
            return false;
        } else {
            loginPassword.setError(null);
            return true;
        }
    }

    // Normal login
    public void checkUser() {
        String enteredValue = loginUsername.getText().toString().trim();
        String enteredPassword = loginPassword.getText().toString().trim();

        DatabaseReference reference = FirebaseDatabase.getInstance().getReference("users");

        Query checkUser = reference.orderByChild("username").equalTo(enteredValue);
        checkUser.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (!snapshot.exists()) {
                    Query checkEmail = reference.orderByChild("email").equalTo(enteredValue);
                    checkEmail.addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot emailSnapshot) {
                            if (emailSnapshot.exists()) {
                                for (DataSnapshot userSnapshot : emailSnapshot.getChildren()) {
                                    validateLogin(userSnapshot, enteredPassword);
                                }
                            } else {
                                loginUsername.setError("User does not exist");
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {
                            Toast.makeText(LoginActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
                } else {
                    for (DataSnapshot userSnapshot : snapshot.getChildren()) {
                        validateLogin(userSnapshot, enteredPassword);
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(LoginActivity.this, "Database error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void validateLogin(DataSnapshot userSnapshot, String enteredPassword) {
        String passwordFromDB = userSnapshot.child("password").getValue(String.class);
        if (passwordFromDB != null && passwordFromDB.equals(enteredPassword)) {
            getSharedPreferences("UserSession", MODE_PRIVATE).edit().clear().apply();

            String userId = userSnapshot.getKey();
            String name = userSnapshot.child("name").getValue(String.class);

            getSharedPreferences("UserSession", MODE_PRIVATE)
                    .edit()
                    .putBoolean("isLoggedIn", true)
                    .putString("userId", userId)
                    .putString("name", name)
                    .apply();

            startActivity(new Intent(LoginActivity.this, Home_Activity.class));
            finish();
        } else {
            loginPassword.setError("Invalid Credentials");
            loginPassword.requestFocus();
        }
    }

    // Internet check
    private boolean isInternetAvailable() {
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
        return networkInfo != null && networkInfo.isConnected();
    }

    private void repeatInternetCheck() {
        final Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (!isInternetAvailable()) {
                    if (!isInternetDialogShown) showPersistentInternetDialog();
                    handler.postDelayed(this, 3000);
                }
            }
        }, 1000);
    }

    private void showPersistentInternetDialog() {
        isInternetDialogShown = true;
        Toast.makeText(this, "Internet is required. Please turn it on.", Toast.LENGTH_SHORT).show();

        new AlertDialog.Builder(this)
                .setTitle("No Internet Connection")
                .setMessage("Please connect to the internet to continue.")
                .setCancelable(false)
                .setPositiveButton("Open Settings", (dialog, which) -> {
                    startActivity(new Intent(android.provider.Settings.ACTION_WIFI_SETTINGS));
                    isInternetDialogShown = false;
                })
                .setNegativeButton("Retry", (dialog, which) -> isInternetDialogShown = false)
                .show();
    }

    // Forgot Password: Accept username or email
    private void showForgotPasswordDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Forgot Password");

        final EditText inputIdentifier = new EditText(this);
        inputIdentifier.setHint("Enter your username or email");
        inputIdentifier.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);

        builder.setView(inputIdentifier);
        builder.setPositiveButton("Submit", null);
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());

        AlertDialog dialog = builder.create();
        dialog.show();

        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String identifier = inputIdentifier.getText().toString().trim();
            if (identifier.isEmpty()) {
                inputIdentifier.setError("Please enter username or email");
                return;
            }

            DatabaseReference reference = FirebaseDatabase.getInstance().getReference("users");

            Query checkByUsername = reference.orderByChild("username").equalTo(identifier);
            checkByUsername.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if (snapshot.exists()) {
                        dialog.dismiss();
                        showResetPasswordDialog(identifier);
                    } else {
                        Query checkByEmail = reference.orderByChild("email").equalTo(identifier);
                        checkByEmail.addListenerForSingleValueEvent(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot emailSnapshot) {
                                if (emailSnapshot.exists()) {
                                    String username = emailSnapshot.getChildren().iterator().next().child("username").getValue(String.class);
                                    dialog.dismiss();
                                    showResetPasswordDialog(username);
                                } else {
                                    inputIdentifier.setError("User does not exist");
                                }
                            }

                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {
                                Toast.makeText(LoginActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    Toast.makeText(LoginActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    // Reset password dialog with show/hide toggle and fixed icon size
    private void showResetPasswordDialog(String username) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Reset Password for " + username);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.HORIZONTAL);
        layout.setPadding(20, 20, 20, 20);

        final EditText inputNewPassword = new EditText(this);
        inputNewPassword.setHint("Enter new strong password");
        inputNewPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        LinearLayout.LayoutParams editParams = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        inputNewPassword.setLayoutParams(editParams);

        final ImageView togglePassword = new ImageView(this);
        LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        iconParams.width = 120;  // fixed width in pixels
        iconParams.height = 120; // fixed height in pixels
        togglePassword.setLayoutParams(iconParams);
        togglePassword.setImageResource(R.drawable.ic_visibility_off); // Initially hidden
        togglePassword.setScaleType(ImageView.ScaleType.FIT_CENTER);
        togglePassword.setPadding(10, 10, 10,0);

        togglePassword.setOnClickListener(v -> {
            if (inputNewPassword.getTransformationMethod() instanceof PasswordTransformationMethod) {
                inputNewPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                togglePassword.setImageResource(R.drawable.ic_visibility);
            } else {
                inputNewPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                togglePassword.setImageResource(R.drawable.ic_visibility_off);
            }
            inputNewPassword.setSelection(inputNewPassword.getText().length());
        });

        layout.addView(inputNewPassword);
        layout.addView(togglePassword);

        builder.setView(layout);
        builder.setPositiveButton("Reset", null);
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());

        AlertDialog dialog = builder.create();
        dialog.show();

        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String newPassword = inputNewPassword.getText().toString().trim();

            if (newPassword.isEmpty()) {
                inputNewPassword.setError("Password cannot be empty");
                return;
            }

            if (!isPasswordStrong(newPassword)) {
                inputNewPassword.setError("Weak password!\n• Min 6 chars\n• 1 uppercase\n• 1 lowercase\n• 1 number");
                return;
            }

            DatabaseReference reference = FirebaseDatabase.getInstance().getReference("users");
            Query query = reference.orderByChild("username").equalTo(username);
            query.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if (snapshot.exists()) {
                        for (DataSnapshot userSnap : snapshot.getChildren()) {
                            userSnap.getRef().child("password").setValue(newPassword)
                                    .addOnCompleteListener(task -> {
                                        if (task.isSuccessful()) {
                                            Toast.makeText(LoginActivity.this, "Password reset successful!", Toast.LENGTH_SHORT).show();
                                            dialog.dismiss();
                                        } else {
                                            Toast.makeText(LoginActivity.this, "Failed to reset password", Toast.LENGTH_SHORT).show();
                                        }
                                    });
                        }
                    } else {
                        Toast.makeText(LoginActivity.this, "User not found!", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    Toast.makeText(LoginActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    // Password strength check
    private boolean isPasswordStrong(String password) {
        if (password.length() < 6) return false;
        if (!password.matches(".*[A-Z].*")) return false;
        if (!password.matches(".*[a-z].*")) return false;
        if (!password.matches(".*[0-9].*")) return false;
        return true;
    }
}
