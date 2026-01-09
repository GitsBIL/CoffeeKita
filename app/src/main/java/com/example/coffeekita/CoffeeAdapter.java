package com.example.coffeekita;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CoffeeAdapter extends RecyclerView.Adapter<CoffeeAdapter.ViewHolder> {

    private Context context;
    private List<CoffeeModel> coffeeList;

    public CoffeeAdapter(Context context, List<CoffeeModel> coffeeList) {
        this.context = context;
        this.coffeeList = coffeeList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_coffee, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CoffeeModel coffee = coffeeList.get(position);

        holder.imgCoffee.setImageResource(coffee.getImage());
        holder.txtName.setText(coffee.getName());
        holder.txtDesc.setText(coffee.getDesc());
        holder.txtPrice.setText(coffee.getPrice());

        // Klik kartu -> buka halaman detail produk
        holder.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, ProductDetailActivity.class);
            // kirim data minimum supaya detail bisa menampilkan sesuai item yang diklik
            i.putExtra("name", coffee.getName());
            i.putExtra("imageRes", coffee.getImage());
            i.putExtra("price", ProductCatalog.getPrice(coffee.getName()));
            context.startActivity(i);
        });

        // Tombol + -> langsung tambah ke keranjang (CartStore)
        holder.btnAdd.setOnClickListener(v -> {
            CartStore.add(ProductCatalog.toCartItem(coffee.getName(), 1));
            ToastUtil.showSuccess(context, coffee.getName() + " ditambah ke keranjang");
        });
    }

    @Override
    public int getItemCount() {
        return coffeeList.size();
    }

    public void setFilteredList(List<CoffeeModel> filteredList) {
        this.coffeeList = filteredList;
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgCoffee, btnAdd;
        TextView txtName, txtDesc, txtPrice;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgCoffee = itemView.findViewById(R.id.imgCoffee);
            btnAdd = itemView.findViewById(R.id.btnAdd);
            txtName = itemView.findViewById(R.id.txtName);
            txtDesc = itemView.findViewById(R.id.txtDesc);
            txtPrice = itemView.findViewById(R.id.txtPrice);
        }
    }
}
