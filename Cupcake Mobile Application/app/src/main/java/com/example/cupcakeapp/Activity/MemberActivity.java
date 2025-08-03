package com.example.cupcakeapp.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cupcakeapp.R;

public class MemberActivity extends AppCompatActivity {

    Button ButtonOrderCupcake,ButtonViewAllCupcake,ButtonBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.member);
        ButtonOrderCupcake=(Button) findViewById(R.id.btnMemAddOrder);
        ButtonViewAllCupcake=(Button) findViewById(R.id.btnMemViewCupcakes);
        ButtonBack=(Button) findViewById(R.id.btnMemBack);

        ButtonOrderCupcake.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intentCategory = new Intent(MemberActivity.this, OrderAddActivity.class);
                startActivity(intentCategory);
            }
        });

        ButtonViewAllCupcake.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intentCategory = new Intent(MemberActivity.this, CupcakeViewActivity.class);
                startActivity(intentCategory);
            }
        });
    }
}
