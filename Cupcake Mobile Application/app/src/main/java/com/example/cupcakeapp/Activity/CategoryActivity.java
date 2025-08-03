package com.example.cupcakeapp.Activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cupcakeapp.Database.Databasehelp;
import com.example.cupcakeapp.R;
import com.example.cupcakeapp.UIClass.Category;

public class CategoryActivity extends AppCompatActivity {

    EditText EditTextCategoryId, EditTextCategoryName;

    Button ButtonAddCategory;

    private Databasehelp dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.category);
        EditTextCategoryId = (EditText) findViewById(R.id.txtCategoryIdcatepage);
        EditTextCategoryName = (EditText) findViewById(R.id.txtCategoryNamecatepage);
        ButtonAddCategory = (Button) findViewById(R.id.btnAddCategoryCatepage);

        dbHelper = new Databasehelp(this);
        dbHelper.OpenDB();

        ButtonAddCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (EditTextCategoryId.getText().toString().isEmpty() || EditTextCategoryName.getText().toString().isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Fields cannot be blank", Toast.LENGTH_LONG).show();
                }

                else {
                    Category categoryClass = new Category(
                            EditTextCategoryId.getText().toString(),
                            EditTextCategoryName.getText().toString());

                    if (dbHelper.CreateNewCategory(categoryClass)) {
                        Toast.makeText(getApplicationContext(), "New Category insert", Toast.LENGTH_SHORT).show();
                    }

                    else {
                        Toast.makeText(getApplicationContext(), "Failed inserting category",
                                Toast.LENGTH_LONG).show();
                    }
                }

            }
        });


    }
}
