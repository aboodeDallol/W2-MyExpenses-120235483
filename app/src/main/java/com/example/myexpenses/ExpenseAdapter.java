package com.example.myexpenses;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ExpenseViewHolder> {

    public interface OnExpenseLongClickListener {
        void onExpenseLongClick(Expense expense);
    }

    private final List<Expense> items = new ArrayList<>();

    private final OnExpenseLongClickListener listener;

    public ExpenseAdapter(OnExpenseLongClickListener listener) {
        this.listener = listener;
    }

    public void setItems(List<Expense> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ExpenseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_expense, parent, false);
        return new ExpenseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExpenseViewHolder holder, int position) {
        Expense expense = items.get(position);
        holder.textTitle.setText(expense.title);
        holder.textAmount.setText(String.format(Locale.US, "%.2f", expense.amount));
        holder.itemView.setOnLongClickListener(v -> {
            listener.onExpenseLongClick(expense);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ExpenseViewHolder extends RecyclerView.ViewHolder {

        final TextView textTitle;
        final TextView textAmount;

        ExpenseViewHolder(@NonNull View itemView) {
            super(itemView);
            textTitle = itemView.findViewById(R.id.text_expense_title);
            textAmount = itemView.findViewById(R.id.text_expense_amount);
        }
    }
}
