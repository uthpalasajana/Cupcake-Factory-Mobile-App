package com.example.cupcakeapp.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cupcakeapp.Database.Databasehelp;
import com.example.cupcakeapp.R;
import com.example.cupcakeapp.UIClass.User;

import java.util.ArrayList;

public class LoginActivity extends AppCompatActivity {

    EditText EditTextUserId, EditTextPassword;
    Button ButtonLogin;
    private Databasehelp dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);

        EditTextUserId = findViewById(R.id.txtUsername);
        EditTextPassword = findViewById(R.id.txtPassword);
        ButtonLogin = findViewById(R.id.btnLogin);

        dbHelper = new Databasehelp(this);
        dbHelper.OpenDB();

        ButtonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ArrayList<User> userDetails = dbHelper.ValidLogin(EditTextUserId.getText().toString(),
                        EditTextPassword.getText().toString());
                if (userDetails.size() != 0) {
                    User user = userDetails.get(0);
                    String userType = user.getUserType(); // Admin

                    Toast.makeText(getApplicationContext(), "User found: " + userType, Toast.LENGTH_LONG).show();
                    if (userType.equals("Admin")) {
                        Intent intentAdmin = new Intent(LoginActivity.this, AdminActivity.class);
                        startActivity(intentAdmin);
                    } else {
                        Intent intentMember = new Intent(LoginActivity.this, MemberActivity.class);
                        startActivity(intentMember);
                    }
                } else {
                    Toast.makeText(getApplicationContext(), "Invalid User", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
