package com.example.cupcakeapp.Activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cupcakeapp.Database.Databasehelp;
import com.example.cupcakeapp.R;
import com.example.cupcakeapp.UIClass.Cupcake;
import com.example.cupcakeapp.UIClass.Order;

import java.util.ArrayList;

public class OrderAddActivity extends AppCompatActivity {

    EditText EditTextCupcakeId, EditTextCupcakeName, EditTextCategoryName, EditTextPrice, EditTextQuantity, EditTextOrderId,
            EditTextBuyQuantity;
    Button ButtonSearchCupcake, ButtonBuyCupcake;
    private Databasehelp dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.addorder);

        dbHelper = new Databasehelp(this);
        dbHelper.OpenDB();

        EditTextCupcakeId = findViewById(R.id.txtAddorderOderpage);
        EditTextCupcakeName = findViewById(R.id.txtCupcakeNameOderpage);
        EditTextCategoryName = findViewById(R.id.txtCategoryNameOderpage);
        EditTextPrice = findViewById(R.id.txtPriceOderpage);
        EditTextQuantity = findViewById(R.id.txtQuantityOderpage);
        EditTextOrderId = findViewById(R.id.txtInvoiceOderpage);
        EditTextBuyQuantity = findViewById(R.id.txtBuyQuantityOderpage);

        ButtonSearchCupcake = findViewById(R.id.btnSearchOderpage);
        ButtonBuyCupcake = findViewById(R.id.btnBuyOderpage);

        ButtonSearchCupcake.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String Cid = EditTextCupcakeId.getText().toString();
                ArrayList<Cupcake> cupcakeList = dbHelper.SearchCupcake(Cid);
                if (cupcakeList.size() != 0) {
                    Cupcake product = cupcakeList.get(0);
                    EditTextCupcakeName.setText(product.getCupcakeName());
                    EditTextCategoryName.setText(product.getCategoryId());
                    EditTextPrice.setText(String.valueOf(product.getPrice()));
                    EditTextQuantity.setText(String.valueOf(product.getQuantity()));

                    Toast.makeText(getApplicationContext(), "Cupcake Found", Toast.LENGTH_SHORT).show();
                }
                else {
                    Toast.makeText(getApplicationContext(), "No cupcakes found under that Id", Toast.LENGTH_LONG).show();
                }
            }
        });
        ButtonBuyCupcake.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dbHelper.BuyCupcake(EditTextCupcakeId.getText().toString(), Integer.parseInt(EditTextBuyQuantity.getText().toString()));

                int Total = Integer.parseInt(EditTextBuyQuantity.getText().toString()) *
                        Integer.parseInt(EditTextPrice.getText().toString());

                int Quantity = Integer.parseInt(EditTextBuyQuantity.getText().toString());
                Order order = new Order(EditTextOrderId.getText().toString(), EditTextCupcakeId.getText().toString(),
                        Quantity, Total);

                if (dbHelper.InsertOrder(order)) {
                    Toast.makeText(getApplicationContext(), "Buy: " +
                            EditTextCupcakeId.getText().toString() +
                            " Total: " + Total, Toast.LENGTH_LONG).show();
                }
            }
        });
    }
    }
