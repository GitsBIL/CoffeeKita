package com.example.coffeekita;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public abstract class BaseBottomNavActivity extends AppCompatActivity {

    /**
     * Pasang BottomNavigationView dan handle pindah halaman.
     * selectedItemId = menu yang sedang aktif di activity ini.
     */
    protected void setupBottomNav(int selectedItemId) {

        // Ambil view bottomNavigation dari layout activity (activity_dashboard, activity_cart, dll)
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setSelectedItemId(selectedItemId);

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == selectedItemId) return true;

            Intent intent = null;
            if (id == R.id.nav_home) intent = new Intent(this, DashboardActivity.class);
            else if (id == R.id.nav_products) intent = new Intent(this, ProductListActivity.class);
            else if (id == R.id.nav_cart) intent = new Intent(this, CartActivity.class);
            else if (id == R.id.nav_profile) intent = new Intent(this, ProfileActivity.class);

            if (intent != null) {
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                startActivity(intent);
            }
            return true;
        });


        // Tandai menu aktif (biar icon-nya nyala)
        bottomNav.setSelectedItemId(selectedItemId);

        // Listener saat user klik item menu bawah
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            // ✅ Kalau klik menu yang sedang aktif, jangan buat Activity baru (hindari numpuk/blank)
            if (id == selectedItemId) return true;

            Intent intent = null;

            // ✅ Pindah sesuai menu yang dipencet
            if (id == R.id.nav_home) {
                intent = new Intent(this, DashboardActivity.class);

            } else if (id == R.id.nav_products) {
                intent = new Intent(this, ProductListActivity.class);

            } else if (id == R.id.nav_cart) {
                intent = new Intent(this, CartActivity.class);

            } else if (id == R.id.nav_profile) {
                intent = new Intent(this, ProfileActivity.class);
            }

            if (intent != null) {
                // ✅ Biar ga numpuk Activity dan balikan aman
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);

                startActivity(intent);

                // ✅ Tutup activity lama supaya stack bersih (mengurangi blackscreen)
                //finish();
            }

            return true;
        });
    }
}
