package com.example.coffeekita;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class CartActivity extends BaseBottomNavActivity {

    private RecyclerView rvCart;
    private TextView tvSubTotal, tvFeeDelivery, tvTax, tvTotal;
    private TextView tvEmptyCart; // teks cart kosong

    private CartAdapter adapter;
    private ArrayList<CartItem> cartItems; // ambil dari CartStore (global)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        // Pasang bottom bar (menu bawah)
        setupBottomNav(R.id.nav_cart);

        // IMPORTANT: id ini harus sesuai layout kamu
        rvCart = findViewById(R.id.rv_cart);
        tvSubTotal = findViewById(R.id.tv_sub_total);
        tvFeeDelivery = findViewById(R.id.tv_fee_delivery);
        tvTax = findViewById(R.id.tv_tax);
        tvTotal = findViewById(R.id.tv_total);

        // kalau belum ada di layout, bikin TextView tvEmptyCart (lihat catatan bawah)
        tvEmptyCart = findViewById(R.id.tvEmptyCart);

        // ambil data cart dari penyimpanan global
        cartItems = CartStore.items;

        adapter = new CartAdapter(cartItems, this::updatePrice);
        rvCart.setLayoutManager(new LinearLayoutManager(this));
        rvCart.setAdapter(adapter);

        refreshUI();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // supaya kalau tambah produk dari halaman lain, cart otomatis ke-update saat balik ke sini
        if (adapter != null) adapter.notifyDataSetChanged();
        refreshUI();
    }

    private void refreshUI() {
        if (cartItems == null || cartItems.isEmpty()) {
            // cart kosong
            if (tvEmptyCart != null) tvEmptyCart.setVisibility(View.VISIBLE);
            rvCart.setVisibility(View.GONE);

            // reset angka-angka
            tvSubTotal.setText(CurrencyUtil.formatRupiah(0));
            tvFeeDelivery.setText(CurrencyUtil.formatRupiah(0));
            tvTax.setText(CurrencyUtil.formatRupiah(0));
            tvTotal.setText(CurrencyUtil.formatRupiah(0));
        } else {
            // cart ada isinya
            if (tvEmptyCart != null) tvEmptyCart.setVisibility(View.GONE);
            rvCart.setVisibility(View.VISIBLE);
            updatePrice();
        }
    }

    private void updatePrice() {
        int subtotal = 0;
        for (CartItem item : cartItems) {
            subtotal += item.getTotalPrice();
        }

        // kalau kamu mau, delivery & tax bisa 0 saat cart kosong (tapi ini sudah di-handle refreshUI)
        // Untuk tugas ini kita buat sederhana (tanpa ongkir & pajak)
        int delivery = 0;
        int tax = 0;
        int total = subtotal + delivery + tax;

        // Tampilkan angka dengan format Rupiah
        tvSubTotal.setText(CurrencyUtil.formatRupiah(subtotal));
        tvFeeDelivery.setText(CurrencyUtil.formatRupiah(delivery));
        tvTax.setText(CurrencyUtil.formatRupiah(tax));
        tvTotal.setText(CurrencyUtil.formatRupiah(total));
    }
}
