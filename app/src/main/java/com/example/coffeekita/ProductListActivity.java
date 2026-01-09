package com.example.coffeekita;// Ganti sesuai package project kamu

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import android.content.Intent;


public class ProductListActivity extends BaseBottomNavActivity {

    // Deklarasi tombol tambah
    ImageButton btnAddCappuccino;
    ImageButton btnAddMocha;
    ImageButton btnAmericano;
    ImageButton btnEspresso;
    ImageButton btnButterscotch;
    ImageButton btnBrownSugar;

    /**
     * Helper biar kode tambah ke cart tidak berulang-ulang.
     */
    private void addToCartAndToast(String productName) {
        // 1) Tambah ke cart (global)
        CartStore.add(ProductCatalog.toCartItem(productName, 1));

        // 2) Tampilkan toast custom (pakai layout toast_success.xml yang sudah ada)
        View toastView = getLayoutInflater().inflate(R.layout.toast_success, null);
        TextView tvToast = toastView.findViewById(R.id.tvToastText);
        tvToast.setText(productName + " ditambahkan");

        Toast toast = new Toast(ProductListActivity.this);
        toast.setDuration(Toast.LENGTH_SHORT);
        toast.setView(toastView);
        toast.show();
    }

    /**
     * Helper untuk buka halaman detail.
     */
    private void openDetail(String productName) {
        Intent i = new Intent(ProductListActivity.this, ProductDetailActivity.class);
        // ProductDetailActivity membaca extra "coffeeName" / "name"
        i.putExtra("coffeeName", productName);
        startActivity(i);
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Menghubungkan Activity dengan layout XML
        setContentView(R.layout.activity_product_list);

        // Pasang bottom bar (menu bawah)
        setupBottomNav(R.id.nav_products);

        // Menghubungkan ImageButton dari XML ke Java
        btnAddCappuccino = findViewById(R.id.btnAddCappuccino);
        btnAddMocha = findViewById(R.id.btnAddMocha);
        btnAmericano = findViewById(R.id.btnAddAmericano);
        btnEspresso = findViewById((R.id.btnAddEspresso));
        btnButterscotch = findViewById(R.id.btnAddButterscotch);
        btnBrownSugar = findViewById(R.id.btnAddBrownSugar);


        // ====== Klik card -> buka detail ======
        findViewById(R.id.cardCappuccino).setOnClickListener(v -> openDetail("Cappuccino"));
        findViewById(R.id.cardMocha).setOnClickListener(v -> openDetail("Mocha"));
        findViewById(R.id.cardAmericano).setOnClickListener(v -> openDetail("Americano"));
        findViewById(R.id.cardEspresso).setOnClickListener(v -> openDetail("Espresso"));
        findViewById(R.id.cardButterscotch).setOnClickListener(v -> openDetail("Butterscotch Iced Coffee"));
        findViewById(R.id.cardBrownSugar).setOnClickListener(v -> openDetail("Brown Sugar Iced Coffee"));

        // ====== Tombol + -> tambah ke cart ======
        btnAddCappuccino.setOnClickListener(v -> addToCartAndToast("Cappuccino"));
        btnAddMocha.setOnClickListener(v -> addToCartAndToast("Mocha"));
        btnAmericano.setOnClickListener(v -> addToCartAndToast("Americano"));
        btnEspresso.setOnClickListener(v -> addToCartAndToast("Espresso"));
        btnButterscotch.setOnClickListener(v -> addToCartAndToast("Butterscotch Iced Coffee"));
        btnBrownSugar.setOnClickListener(v -> addToCartAndToast("Brown Sugar Iced Coffee"));
    }
}
