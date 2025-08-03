package com.example.cupcakeapp.Activity;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cupcakeapp.Database.Databasehelp;
import com.example.cupcakeapp.R;

import java.util.ArrayList;

public class OrderViewActivity extends AppCompatActivity {

    ListView Lst_I_Orders;
    private Databasehelp dbHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.vieworder);
        dbHelper = new Databasehelp(this);
        dbHelper.OpenDB();
        Lst_I_Orders = (ListView) findViewById(R.id.lstOrdersViewOrder);
        ArrayList<String> theList = new ArrayList<>();
        Cursor cursor = dbHelper.SearchAllOrders();
        if (cursor.getCount() == 0) {
            Toast.makeText(getApplicationContext(), "No Orders Found", Toast.LENGTH_LONG).show();
        } else {
            while (cursor.moveToNext()) {
                theList.add(cursor.getString(0));
                ListAdapter listAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, theList);
                Lst_I_Orders.setAdapter(listAdapter);
            }
        }
    }
}
