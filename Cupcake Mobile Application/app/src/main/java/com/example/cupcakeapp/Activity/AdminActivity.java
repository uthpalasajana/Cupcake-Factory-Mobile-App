package com.example.cupcakeapp.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cupcakeapp.R;

public class AdminActivity extends AppCompatActivity {

    Button ButtonAddCategory;
    Button ButtonAddCupcake;
    Button ButtonViewOrders;
    Button ButtonBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admin);

        ButtonAddCategory=(Button) findViewById(R.id.btnAddNewCategoryAdmin);
        ButtonAddCupcake=(Button) findViewById(R.id.btnAddNewCupcakeAdmin);
        ButtonViewOrders=(Button) findViewById(R.id.btnViewOrdersAdmin);
        ButtonBack=(Button) findViewById(R.id.btnBackAdmin);

        ButtonAddCategory.setOnClickListener(view -> {
            Intent intentCategory = new Intent(AdminActivity.this, CategoryActivity.class);
            startActivity(intentCategory);
        });
        ButtonAddCupcake.setOnClickListener(view -> {
            Intent intentCategory = new Intent(AdminActivity.this, CupcakeActivity.class);
            startActivity(intentCategory);

        });
        ButtonViewOrders.setOnClickListener(view -> {
            Intent intentCategory = new Intent(AdminActivity.this, OrderViewActivity.class);
            startActivity(intentCategory);
        });
        ButtonBack.setOnClickListener(view -> {
            Intent intentCategory = new Intent(AdminActivity.this, MainActivity.class);
            startActivity(intentCategory);
        });
    }
}
