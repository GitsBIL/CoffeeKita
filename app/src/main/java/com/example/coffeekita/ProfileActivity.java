package com.example.coffeekita;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class ProfileActivity extends BaseBottomNavActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Menginisialisasi navigasi bawah dan menandai menu 'Profil' sebagai menu aktif
        setupBottomNav(R.id.nav_profile);

        // Inisialisasi komponen UI
        TextView tvName = findViewById(R.id.tvName);
        TextView tvEmail = findViewById(R.id.tvEmail);
        Button btnLogout = findViewById(R.id.btnLogout);
        ImageView imgProfile = findViewById(R.id.imgProfile);

        // Menampilkan foto profil dari resource drawable
        imgProfile.setImageResource(R.drawable.profilepicture);

        // Mengambil data username yang disimpan di SharedPreferences saat proses Login
        SharedPreferences prefs = getSharedPreferences("auth_prefs", MODE_PRIVATE);

        // Mengambil string dengan key 'username_key', default value 'Tamu' jika data tidak ditemukan
        String savedName = prefs.getString("username_key", "Tamu");

        // Menampilkan nama pengguna ke layar
        if (tvName != null) {
            tvName.setText(savedName);
        }

        // Membuat format email dummy berdasarkan nama pengguna
        if (tvEmail != null) {
            tvEmail.setText(savedName + "@coffeekita.com");
        }

        // Menangani aksi tombol Logout
        if (btnLogout != null) {
            btnLogout.setOnClickListener(v -> {
                Toast.makeText(ProfileActivity.this, "Berhasil Logout", Toast.LENGTH_SHORT).show();

                // Menghapus status login dari SharedPreferences
                prefs.edit().putBoolean("logged_in", false).apply();

                // Mengarahkan kembali ke halaman Login
                Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);

                // Membersihkan back stack agar pengguna tidak bisa kembali ke halaman profil dengan tombol Back
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

                startActivity(intent);
                finish();
            });
        }
    }
}