package com.example.coffeekita;

import android.content.Context;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

/**
 * Utility untuk menampilkan toast custom
 * (ikon ceklis / silang, bukan icon android default)
 */
public class ToastUtil {

    // ✅ Toast sukses (icon centang)
    public static void showSuccess(Context context, String message) {
        showToast(context, message, true);
    }

    // ❌ Toast error (icon silang)
    public static void showError(Context context, String message) {
        showToast(context, message, false);
    }

    // 🔧 Internal method (dipakai oleh success & error)
    private static void showToast(Context context, String message, boolean success) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.toast_success, null);

        TextView tvMessage = view.findViewById(R.id.tvToastText);
        ImageView ivIcon = view.findViewById(R.id.ivIcon);

        tvMessage.setText(message);

        // Ganti icon sesuai kondisi
        if (success) {
            ivIcon.setImageResource(R.drawable.ic_success); // ✔ ceklis
        } else {
            ivIcon.setImageResource(R.drawable.ic_close); // ✖ silang
        }

        Toast toast = new Toast(context);
        toast.setView(view);
        toast.setDuration(Toast.LENGTH_SHORT);
        toast.setGravity(Gravity.BOTTOM, 0, 150);
        toast.show();
    }
}
