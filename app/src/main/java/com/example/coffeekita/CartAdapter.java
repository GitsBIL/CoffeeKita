package com.example.coffeekita;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    private ArrayList<CartItem> items;
    private Runnable priceCallback;

    public CartAdapter(ArrayList<CartItem> items, Runnable priceCallback) {
        this.items = items;
        this.priceCallback = priceCallback;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cart, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CartItem item = items.get(position);

        holder.ivPhoto.setImageResource(item.getImageRes());
        holder.tvName.setText(item.getName());
        // Tampilkan harga dalam Rupiah (contoh: Rp 25.000)
        holder.tvPrice.setText(CurrencyUtil.formatRupiah(item.getPrice()));
        holder.tvQuantity.setText(String.valueOf(item.getQuantity()));
        holder.tvTotalPrice.setText(CurrencyUtil.formatRupiah(item.getTotalPrice()));

        holder.btnPlus.setOnClickListener(v -> {
            item.increase();
            notifyItemChanged(position);
            priceCallback.run();
        });

        holder.btnMin.setOnClickListener(v -> {
            item.decrease();
            notifyItemChanged(position);
            priceCallback.run();
        });

        holder.ivDelete.setOnClickListener(v -> {
            items.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, items.size());
            priceCallback.run();
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView ivPhoto, ivDelete, btnPlus, btnMin;
        TextView tvName, tvPrice, tvQuantity, tvTotalPrice;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPhoto = itemView.findViewById(R.id.iv_photo);
            ivDelete = itemView.findViewById(R.id.iv_delete);
            btnPlus = itemView.findViewById(R.id.btn_plus);
            btnMin = itemView.findViewById(R.id.tv_min);
            tvName = itemView.findViewById(R.id.tv_product_name);
            tvPrice = itemView.findViewById(R.id.tv_product_price);
            tvQuantity = itemView.findViewById(R.id.tv_quantity);
            tvTotalPrice = itemView.findViewById(R.id.tv_total_product_price);
        }
    }
}
