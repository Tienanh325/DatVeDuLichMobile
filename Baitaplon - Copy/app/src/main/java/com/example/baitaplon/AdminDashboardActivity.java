package com.example.baitaplon;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class AdminDashboardActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        bottomNavigationView = findViewById(R.id.bottomNavigation);
        setupNavigation();

        // Load default fragment
        if (savedInstanceState == null) {
            loadFragment(new AdminHomeFragment());
        }
    }

    private void setupNavigation() {
        bottomNavigationView.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                selectedFragment = new AdminHomeFragment();
            } else if (itemId == R.id.nav_bookings) {
                selectedFragment = new AdminBookingsFragment();
            } else if (itemId == R.id.nav_services) {
                selectedFragment = new AdminServicesFragment();
            } else if (itemId == R.id.nav_partners) {
                selectedFragment = new AdminProfileFragment();
            }
            if (selectedFragment != null) {
                loadFragment(selectedFragment);
                return true;
            }
            return false;
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.adminContentFrame, fragment)
                .commit();
    }
}