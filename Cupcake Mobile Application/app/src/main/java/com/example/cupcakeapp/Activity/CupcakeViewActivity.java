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

public class CupcakeViewActivity extends AppCompatActivity {

    ListView lst_Vf_VievCupcake;
    private Databasehelp dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.viewcupcake);
        dbHelper = new Databasehelp(this);
        dbHelper.OpenDB();

        lst_Vf_VievCupcake = (ListView) findViewById(R.id.lstViewCupcake);

        ArrayList<String> theList =new ArrayList<>();
        Cursor cursor = dbHelper.SearchAllCupcake();
        if (cursor.getCount() == 0) {
            Toast.makeText(getApplicationContext(), "No Cupcake Found", Toast.LENGTH_LONG).show();
        } else {
            while (cursor.moveToNext()) {
                theList.add(cursor.getString(0));
                ListAdapter listAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, theList);
                lst_Vf_VievCupcake.setAdapter(listAdapter);
            }
        }
    }
}
