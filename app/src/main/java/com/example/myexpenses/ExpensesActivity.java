package com.example.myexpenses;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class ExpensesActivity extends AppCompatActivity {

    private ExpenseDatabase db;

    private ExpenseAdapter adapter;

    private int categoryId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_expenses);

        categoryId = getIntent().getIntExtra("category_id", -1);
        String categoryName = getIntent().getStringExtra("category_name");
        setTitle(categoryName);

        db = ExpenseDatabase.getInstance(this);

        Button buttonBack = findViewById(R.id.button_back);
        EditText editTitle = findViewById(R.id.edit_expense_title);
        EditText editAmount = findViewById(R.id.edit_expense_amount);
        Button buttonAdd = findViewById(R.id.button_add_expense);
        RecyclerView recycler = findViewById(R.id.recycler_expenses);

        adapter = new ExpenseAdapter(this::confirmDelete);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        db.expenseDao().getByCategory(categoryId).observe(this, items -> adapter.setItems(items));

        buttonBack.setOnClickListener(v -> finish());

        buttonAdd.setOnClickListener(v -> {
            String title = editTitle.getText().toString().trim();
            String amountText = editAmount.getText().toString().trim();
            if (title.isEmpty() || amountText.isEmpty()) {
                Toast.makeText(this, "أدخل الوصف والمبلغ", Toast.LENGTH_SHORT).show();
                return;
            }
            double amount = Double.parseDouble(amountText);
            Expense expense = new Expense(categoryId, title, amount);
            ExpenseDatabase.IO.execute(() -> db.expenseDao().insert(expense));
            editTitle.setText("");
            editAmount.setText("");
        });
    }

    private void confirmDelete(Expense expense) {
        new AlertDialog.Builder(this)
                .setTitle("حذف " + expense.title + "؟")
                .setPositiveButton("حذف", (dialog, which) ->
                        ExpenseDatabase.IO.execute(() -> db.expenseDao().delete(expense)))
                .setNegativeButton("إلغاء", null)
                .show();
    }
}
