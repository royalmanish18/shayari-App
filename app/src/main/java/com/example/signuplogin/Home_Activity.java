package com.example.signuplogin;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Home_Activity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    TabLayout tabLayout;
    ViewPager2 viewPager2;
    ViewPagerAdapter vpAdapter;

    DrawerLayout drawerLayout;
    private boolean isInternetDialogShown = false;
    private Handler handler = new Handler();
    private Runnable internetCheckRunnable;

    private String userId; // 🔑 Firebase userId

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // 🔑 Load userId from SharedPreferences
        userId = getSharedPreferences("UserSession", MODE_PRIVATE).getString("userId", null);

        // Tabs setup
        tabLayout = findViewById(R.id.tabLayout);
        viewPager2 = findViewById(R.id.viewpager);
        vpAdapter = new ViewPagerAdapter(this);
        viewPager2.setAdapter(vpAdapter);

        tabLayout.addTab(tabLayout.newTab().setText("Home"));
        tabLayout.addTab(tabLayout.newTab().setText("Photo"));

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager2.setCurrentItem(tab.getPosition());
            }
            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}
            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                tabLayout.getTabAt(position).select();
            }
        });

        // Toolbar & Drawer
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        drawerLayout = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar, R.string.open_nav, R.string.close_nav);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // 🔑 Update drawer header name
        updateDrawerName();

        // 🔥 Listen for Firebase name changes
        listenForNameChanges();

        // Internet check setup
        setupInternetCheck();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateDrawerName();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(internetCheckRunnable);
    }

    // 🔑 Update drawer name from SharedPreferences
    private void updateDrawerName() {
        NavigationView navigationView = findViewById(R.id.nav_view);
        View header = navigationView.getHeaderView(0);
        TextView navName = header.findViewById(R.id.navName);

        String name = getSharedPreferences("UserSession", MODE_PRIVATE)
                .getString("name", "Guest");
        navName.setText(name);
    }

    // 🔥 Listen for name changes in Firebase and update SharedPreferences & drawer
    private void listenForNameChanges() {
        if (userId == null) return;

        DatabaseReference ref = FirebaseDatabase.getInstance()
                .getReference("users").child(userId).child("name");

        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.getValue() != null) {
                    String updatedName = snapshot.getValue(String.class);
                    // Update SharedPreferences
                    getSharedPreferences("UserSession", MODE_PRIVATE).edit()
                            .putString("name", updatedName)
                            .apply();
                    // Update drawer
                    updateDrawerName();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(Home_Activity.this, "Failed to load name", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_home) {
            viewPager2.setCurrentItem(0);
        } else if (id == R.id.nav_photo) {
            viewPager2.setCurrentItem(1);
        } else if (id == R.id.nav_share) {
            shareApp();
        } else if (id == R.id.nav_about) {
            startActivity(new Intent(this, about_activity.class));
            finish();
        } else if (id == R.id.nav_edit) {
            startActivity(new Intent(this, EditProfileActivity.class));
            finish();
        } else if (id == R.id.nav_privacy) {
            startActivity(new Intent(this, activity_privacy_policy.class));
            finish();
        } else if (id == R.id.nav_logout) {
            logoutUser();
        } else if (id == R.id.nav_romantic) {
            startActivity(new Intent(this, romantic_activity.class));
            finish();
        } else if (id == R.id.nav_funny) {
            startActivity(new Intent(this, activity_funny.class));
            finish();
        } else if (id == R.id.nav_sad) {
            startActivity(new Intent(this, activity_sad.class));
            finish();
        } else if (id == R.id.nav_friend) {
            startActivity(new Intent(this, activity_friend.class));
            finish();
        } else if (id == R.id.nav_attitude) {
            startActivity(new Intent(this, activity_attitude.class));
            finish();
        } else if (id == R.id.nav_love) {
            startActivity(new Intent(this, activity_love.class));
            finish();
        } else if (id == R.id.nav_motivation) {
            startActivity(new Intent(this, activity_motivation.class));
            finish();
        }
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    private void logoutUser() {
        handler.removeCallbacks(internetCheckRunnable);
        getSharedPreferences("UserSession", MODE_PRIVATE).edit().clear().apply();
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            new AlertDialog.Builder(this)
                    .setTitle("Exit App")
                    .setMessage("Are you sure you want to exit?")
                    .setPositiveButton("Yes", (dialog, which) -> finishAffinity())
                    .setNegativeButton("No", (dialog, which) -> dialog.dismiss())
                    .show();
        }
    }

    private void setupInternetCheck() {
        internetCheckRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isInternetAvailable() && !isInternetDialogShown && !isFinishing()) {
                    showPersistentInternetDialog();
                }
                handler.postDelayed(this, 5000);
            }
        };
        handler.postDelayed(internetCheckRunnable, 1000);
    }

    private boolean isInternetAvailable() {
        ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo ni = cm.getActiveNetworkInfo();
        return ni != null && ni.isConnected();
    }

    private void showPersistentInternetDialog() {
        if (isFinishing()) return;
        isInternetDialogShown = true;

        new AlertDialog.Builder(this)
                .setTitle("No Internet Connection")
                .setMessage("Please connect to the internet to continue.")
                .setCancelable(false)
                .setPositiveButton("Open Settings", (dialog, which) -> {
                    startActivity(new Intent(android.provider.Settings.ACTION_WIFI_SETTINGS));
                    isInternetDialogShown = false;
                })
                .setNegativeButton("Retry", (dialog, which) -> {
                    if (!isInternetAvailable()) {
                        showPersistentInternetDialog();
                    } else {
                        isInternetDialogShown = false;
                    }
                })
                .show();
    }

    private void shareApp() {
        try {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            String shareBody = "Check out this amazing Shayari app! ❤️\nDownload here: https://play.google.com/store/apps/details?id=" + getPackageName();
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Shayari App");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareBody);
            startActivity(Intent.createChooser(shareIntent, "Share via"));
        } catch (Exception e) {
            Toast.makeText(this, "Error while sharing app", Toast.LENGTH_SHORT).show();
        }
    }
}
