package com.example.coffeekita;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class DashboardActivity extends BaseBottomNavActivity {

    RecyclerView rvCoffee, rvCategory;
    CoffeeAdapter coffeeAdapter;
    CategoryAdapter categoryAdapter;

    List<CoffeeModel> allCoffeeList;
    List<CategoryModel> categoryList;

    EditText etSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Pasang bottom bar (menu bawah)
        setupBottomNav(R.id.nav_home);

        rvCoffee = findViewById(R.id.rvCoffee);
        rvCategory = findViewById(R.id.rvCategory);
        etSearch = findViewById(R.id.etSearch);

        setupCoffee();
        setupCategory();
        setupSearch();
    }

    // ================= COFFEE =================
    private void setupCoffee() {
        allCoffeeList = new ArrayList<>();

        // ====== Produk sesuai list yang kamu minta ======
        // Harga ditaruh di ProductCatalog, di sini kita tampilkan pakai CurrencyUtil.
        allCoffeeList.add(new CoffeeModel(
                R.drawable.cappuccino,
                "Cappuccino",
                "Milk & foam",
                CurrencyUtil.formatRupiah(ProductCatalog.getPrice("Cappuccino")),
                "Cappuccino"
        ));

        allCoffeeList.add(new CoffeeModel(
                R.drawable.mocha,
                "Mocha",
                "Coffee + chocolate",
                CurrencyUtil.formatRupiah(ProductCatalog.getPrice("Mocha")),
                "Mocha"
        ));

        allCoffeeList.add(new CoffeeModel(
                R.drawable.americano,
                "Americano",
                "Classic black coffee",
                CurrencyUtil.formatRupiah(ProductCatalog.getPrice("Americano")),
                "Americano"
        ));

        allCoffeeList.add(new CoffeeModel(
                R.drawable.espresso,
                "Espresso",
                "Strong coffee",
                CurrencyUtil.formatRupiah(ProductCatalog.getPrice("Espresso")),
                "Espresso"
        ));

        allCoffeeList.add(new CoffeeModel(
                R.drawable.butterscotchicedcoffee,
                "Butterscotch Iced Coffee",
                "Sweet & icy",
                CurrencyUtil.formatRupiah(ProductCatalog.getPrice("Butterscotch Iced Coffee")),
                "Butterscotch"
        ));

        allCoffeeList.add(new CoffeeModel(
                R.drawable.brownsugaricedcoffee,
                "Brown Sugar Iced Coffee",
                "Caramel taste",
                CurrencyUtil.formatRupiah(ProductCatalog.getPrice("Brown Sugar Iced Coffee")),
                "Brown Sugar"
        ));


        coffeeAdapter = new CoffeeAdapter(this, allCoffeeList);

        rvCoffee.setLayoutManager(new GridLayoutManager(this, 2));
        rvCoffee.setAdapter(coffeeAdapter);
    }

    // ================= CATEGORY =================
    private void setupCategory() {
        categoryList = new ArrayList<>();

        categoryList.add(new CategoryModel("All", true));
        categoryList.add(new CategoryModel("Cappuccino", false));
        categoryList.add(new CategoryModel("Mocha", false));
        categoryList.add(new CategoryModel("Americano", false));
        categoryList.add(new CategoryModel("Espresso", false));
        categoryList.add(new CategoryModel("Butterscotch Iced Coffee", false));
        categoryList.add(new CategoryModel("Brown Sugar Iced Coffee", false));

        categoryAdapter = new CategoryAdapter(categoryList, category -> {
            filterByCategory(category);
        });

        rvCategory.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );
        rvCategory.setAdapter(categoryAdapter);
    }

    private void filterByCategory(String category) {
        if (category.equals("All")) {
            coffeeAdapter.setFilteredList(allCoffeeList);
            return;
        }

        List<CoffeeModel> filtered = new ArrayList<>();
        for (CoffeeModel coffee : allCoffeeList) {
            if (coffee.getName().equalsIgnoreCase(category)) {
                filtered.add(coffee);
            }
        }

        coffeeAdapter.setFilteredList(filtered);
    }

    // ================= SEARCH =================
    private void setupSearch() {
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterByName(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void filterByName(String keyword) {
        List<CoffeeModel> filtered = new ArrayList<>();

        for (CoffeeModel coffee : allCoffeeList) {
            if (coffee.getName().toLowerCase()
                    .contains(keyword.toLowerCase())) {
                filtered.add(coffee);
            }
        }

        coffeeAdapter.setFilteredList(filtered);
    }
}
