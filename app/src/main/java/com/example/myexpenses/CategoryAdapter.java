package com.example.myexpenses;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder> {

    public interface OnCategoryClickListener {
        void onCategoryClick(CategoryTotal item);

        void onCategoryLongClick(CategoryTotal item);
    }

    private final List<CategoryTotal> items = new ArrayList<>();

    private final OnCategoryClickListener listener;

    public CategoryAdapter(OnCategoryClickListener listener) {
        this.listener = listener;
    }

    public void setItems(List<CategoryTotal> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_category, parent, false);
        return new CategoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {
        CategoryTotal item = items.get(position);
        holder.textName.setText(item.name);
        holder.textTotal.setText(
                String.format(Locale.US, "%.2f / %.2f", item.total, item.budget));
        if (item.total > item.budget) {
            holder.textTotal.setTextColor(Color.RED);
        } else {
            holder.textTotal.setTextColor(Color.BLACK);
        }
        holder.itemView.setOnClickListener(v -> listener.onCategoryClick(item));
        holder.itemView.setOnLongClickListener(v -> {
            listener.onCategoryLongClick(item);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class CategoryViewHolder extends RecyclerView.ViewHolder {

        final TextView textName;
        final TextView textTotal;

        CategoryViewHolder(@NonNull View itemView) {
            super(itemView);
            textName = itemView.findViewById(R.id.text_category_name);
            textTotal = itemView.findViewById(R.id.text_category_total);
        }
    }
}
