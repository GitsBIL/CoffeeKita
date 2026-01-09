package com.example.coffeekita;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnLogin;

    // Password di-hardcode "admin" untuk simulasi login sederhana
    // Username dibiarkan dinamis agar bisa diisi nama siapa saja
    private static final String PASSWORD_KUNCI = "admin";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Cek sesi login: jika user sudah login sebelumnya, langsung arahkan ke Dashboard
        if (isLoggedIn()) {
            goToApp();
            return;
        }

        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            String namaUser = etUsername.getText().toString().trim();
            String passwordUser = etPassword.getText().toString().trim();

            // Validasi input: Pastikan kolom tidak kosong
            if (TextUtils.isEmpty(namaUser) || TextUtils.isEmpty(passwordUser)) {
                ToastUtil.showError(this, "Username dan password wajib diisi.");
                return;
            }

            // Cek kesesuaian password dengan kunci yang sudah ditentukan
            if (PASSWORD_KUNCI.equals(passwordUser)) {

                // Simpan status login agar user tidak perlu login ulang saat membuka aplikasi lagi
                setLoggedIn(true);

                // Simpan username ke SharedPreferences untuk ditampilkan di halaman Profil nanti
                prefs().edit().putString("username_key", namaUser).apply();

                ToastUtil.showSuccess(this, "Selamat datang, " + namaUser + "!");
                goToApp();
            } else {
                // Tampilkan pesan error jika password salah
                ToastUtil.showError(this, "Password salah! Coba ketik: admin");
            }
        });
    }

    private void goToApp() {
        startActivity(new Intent(this, DashboardActivity.class));
        finish();
    }

    private SharedPreferences prefs() {
        return getSharedPreferences("auth_prefs", MODE_PRIVATE);
    }

    private boolean isLoggedIn() {
        return prefs().getBoolean("logged_in", false);
    }

    private void setLoggedIn(boolean value) {
        prefs().edit().putBoolean("logged_in", value).apply();
    }
}