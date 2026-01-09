package com.example.coffeekita;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.*;
import android.content.Intent;
import androidx.cardview.widget.CardView;

public class ProductDetailActivity extends BaseBottomNavActivity {

    ImageView btnBack, btnLove, btnPlus, btnMinus, imgCoffee;
    TextView txtName, txtPrice, txtQty, txtDesc, txtRating;
    CardView cardSmall, cardMedium, cardLarge;
    Button btnAddToCart;

    int qty = 1;
    int basePrice = 0;
    int sizePrice = 0;
    String selectedSize = "Small"; // default size

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        // Pasang bottom bar (menu bawah)
        setupBottomNav(R.id.nav_products);

        btnBack = findViewById(R.id.btnBack);
        btnLove = findViewById(R.id.btnLove);
        btnPlus = findViewById(R.id.btnPlus);
        btnMinus = findViewById(R.id.btnMinus);
        imgCoffee = findViewById(R.id.imgCoffee);

        txtName = findViewById(R.id.txtName);
        txtPrice = findViewById(R.id.txtPrice);
        txtQty = findViewById(R.id.txtQty);
        txtDesc = findViewById(R.id.txtDesc);
        txtRating = findViewById(R.id.txtRating);

        cardSmall = findViewById(R.id.cardSmall);
        cardMedium = findViewById(R.id.cardMedium);
        cardLarge = findViewById(R.id.cardLarge);

        // Tombol untuk menambahkan produk ke cart
        // (tombol ini ada di content_product_detail.xml)
        btnAddToCart = findViewById(R.id.btnAddToCart);

        // ===== Ambil data dari Intent =====
        // Dari Dashboard (RecyclerView) kita kirim: name, imageRes, price
        // Dari Product List (card) kita kirim: coffeeName
        String coffeeName = getIntent().getStringExtra("name");
        if (coffeeName == null || coffeeName.trim().isEmpty()) {
            coffeeName = getIntent().getStringExtra("coffeeName");
        }
        if (coffeeName == null || coffeeName.trim().isEmpty()) coffeeName = "Brown Sugar Iced Coffee";

        setCoffeeData(coffeeName);

        selectSize("Small");
        updatePrice();

        cardSmall.setOnClickListener(v -> selectSize("Small"));
        cardMedium.setOnClickListener(v -> selectSize("Medium"));
        cardLarge.setOnClickListener(v -> selectSize("Large"));

        btnPlus.setOnClickListener(v -> {
            qty++;
            txtQty.setText(String.valueOf(qty));
            updatePrice();
        });

        btnMinus.setOnClickListener(v -> {
            if (qty > 1) {
                qty--;
                txtQty.setText(String.valueOf(qty));
                updatePrice();
            }
        });

        btnLove.setOnClickListener(v ->
                Toast.makeText(this, "Coffee yang anda sukai ❤️", Toast.LENGTH_SHORT).show()
        );

        // Klik "Add to Cart" -> simpan ke CartStore (global)
        btnAddToCart.setOnClickListener(v -> {
            // Harga per item ikut size (Small/Medium/Large)
            int unitPrice = basePrice + sizePrice;
            String displayName = txtName.getText().toString() + " (" + selectedSize + ")";

            CartStore.add(new CartItem(displayName, unitPrice, qty, ProductCatalog.getImageRes(txtName.getText().toString())));
            ToastUtil.showSuccess(this, "Telah di tambahkan ke keranjang :)");
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private void selectSize(String size) {
        selectedSize = size; // simpan size yg dipilih
        cardSmall.setCardBackgroundColor(Color.WHITE);
        cardMedium.setCardBackgroundColor(Color.WHITE);
        cardLarge.setCardBackgroundColor(Color.WHITE);
        sizePrice = 0;

        if (size.equals("Small")) {
            cardSmall.setCardBackgroundColor(Color.parseColor("#E6D3B3"));
        } else if (size.equals("Medium")) {
            sizePrice = 3000;
            cardMedium.setCardBackgroundColor(Color.parseColor("#E6D3B3"));
        } else {
            sizePrice = 5000;
            cardLarge.setCardBackgroundColor(Color.parseColor("#E6D3B3"));
        }
        updatePrice();
    }

    private void setCoffeeData(String coffee) {
        switch (coffee) {
            case "Cappuccino":
                basePrice = 25000;
                txtName.setText("Cappuccino");
                txtRating.setText("4.7 ★");
                txtDesc.setText("Nikmati keseimbangan sempurna antara espresso yang kaya rasa , susu hangat , dan foam lembut yang creamy di setiap tegukan cappuccino. Aroma kopinya yang khas dan rasanya yang halus menjadikan minuman ini pilihan tepat untuk menemani pagi harimu atau waktu santai, memberikan kenyamanan dan kenikmatan dalam satu cangkir.");
                imgCoffee.setImageResource(R.drawable.cappuccino);
                break;

            case "Mocha":
                basePrice = 27000;
                txtName.setText("Mocha");
                txtRating.setText("4.8 ★");
                txtDesc.setText("Mocha adalah pilihan ideal untuk kamu yang ingin menikmati kopi dengan sentuhan manis yang menggoda. Perpaduan espresso berkualitas, cokelat lembut, dan susu segar menghadirkan rasa yang creamy dan hangat, membuat setiap tegukan terasa lebih nikmat dan cocok dinikmati kapan saja.");
                imgCoffee.setImageResource(R.drawable.mocha);
                break;

            case "Americano":
                basePrice = 24000;
                txtName.setText("Americano");
                txtRating.setText("4.6 ★");
                txtDesc.setText("Bagi pecinta kopi hitam, Americano menawarkan cita rasa kopi yang bersih dan autentik. Dibuat dari espresso pilihan yang dicampur air panas , minuman ini menghadirkan aroma kopi yang kuat namun ringan di lidah, cocok untuk Anda yang ingin menikmati kopi murni tanpa tambahan apa pun.");
                imgCoffee.setImageResource(R.drawable.americano);
                break;

            case "Espresso":
                basePrice = 25000;
                txtName.setText("Espresso");
                txtRating.setText("4.7 ★");
                txtDesc.setText("Espresso hadir untuk kamu yang menyukai kopi dengan karakter kuat dan penuh energi. Diseduh dengan tekanan tinggi, espresso menghasilkan rasa yang pekat, intens, dan beraroma tajam , memberikan sensasi kopi sejati yang siap menemani aktivitas dan meningkatkan semangatmu.");
                imgCoffee.setImageResource(R.drawable.espresso);
                break;

            case "Butterscotch Iced Coffee":
                basePrice = 30000;
                txtName.setText("Butterscotch Iced Coffee");
                txtRating.setText("4.9 ★");
                txtDesc.setText("Segarkan harimu dengan Butterscotch Iced Coffee yang memadukan kopi dingin dengan manisnya saus butterscotch yang creamy . Rasa karamel yang lembut berpadu dengan kesegaran es, menjadikan minuman ini pilihan sempurna untuk kamu yang ingin kopi dingin dengan rasa manis yang memanjakan.");
                imgCoffee.setImageResource(R.drawable.butterscotchicedcoffee);
                break;

            case "Brown Sugar Iced Coffee":
                basePrice = 28000;
                txtName.setText("Brown Sugar Iced Coffee");
                txtRating.setText("4.8 ★");
                txtDesc.setText("Brown Sugar Iced Coffee menawarkan perpaduan kopi dingin dengan manisnya gula merah alami yang menghasilkan aroma karamel yang menggoda. Rasanya yang seimbang antara pahit dan manis membuat minuman ini mudah dinikmati dan menjadi favorit untuk menemani waktu santai atau aktivitas harianmu.");
                imgCoffee.setImageResource(R.drawable.brownsugaricedcoffee);
                break;
        }
    }

    private void updatePrice() {
        int total = (basePrice + sizePrice) * qty;
        txtPrice.setText(CurrencyUtil.formatRupiah(total));
    }
}
