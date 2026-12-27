package com.example.myexpenses;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private ExpenseDatabase db;

    private CategoryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = ExpenseDatabase.getInstance(this);

        TextView textHeader = findViewById(R.id.text_header);
        EditText editName = findViewById(R.id.edit_category_name);
        EditText editBudget = findViewById(R.id.edit_category_budget);
        Button buttonAdd = findViewById(R.id.button_add_category);
        RecyclerView recycler = findViewById(R.id.recycler_categories);

        adapter = new CategoryAdapter(new CategoryAdapter.OnCategoryClickListener() {
            @Override
            public void onCategoryClick(CategoryTotal item) {
                Intent intent = new Intent(MainActivity.this, ExpensesActivity.class);
                intent.putExtra("category_id", item.id);
                intent.putExtra("category_name", item.name);
                startActivity(intent);
            }

            @Override
            public void onCategoryLongClick(CategoryTotal item) {
                confirmDelete(item);
            }
        });
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        db.categoryDao().getCategoriesWithTotal().observe(this, items -> adapter.setItems(items));

        db.expenseDao().getOverallTotal().observe(this, total -> {
            if (total == null) {
                total = 0.0;
            }
            textHeader.setText(String.format(Locale.US, "مصاريفي - المجموع: %.2f", total));
        });

        buttonAdd.setOnClickListener(v -> {
            String name = editName.getText().toString().trim();
            String budgetText = editBudget.getText().toString().trim();
            if (name.isEmpty() || budgetText.isEmpty()) {
                Toast.makeText(this, "أدخل اسم القسم والموازنة", Toast.LENGTH_SHORT).show();
                return;
            }
            double budget = Double.parseDouble(budgetText);
            Category category = new Category(name, budget);
            ExpenseDatabase.IO.execute(() -> db.categoryDao().insert(category));
            editName.setText("");
            editBudget.setText("");
        });
    }

    private void confirmDelete(CategoryTotal item) {
        new AlertDialog.Builder(this)
                .setTitle("حذف " + item.name + "؟")
                .setMessage("مصاريف القسم رح تنحذف معه.")
                .setPositiveButton("حذف", (dialog, which) -> {
                    Category category = new Category(item.name, item.budget);
                    category.id = item.id;
                    ExpenseDatabase.IO.execute(() -> db.categoryDao().delete(category));
                })
                .setNegativeButton("إلغاء", null)
                .show();
    }
}
