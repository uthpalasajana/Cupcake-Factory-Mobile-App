package com.example.cupcakeapp.Activity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cupcakeapp.Database.Databasehelp;
import com.example.cupcakeapp.R;
import com.example.cupcakeapp.UIClass.User;

public class RegisterActivity extends AppCompatActivity {

    EditText EditTextUserId, EditTextPassword, EditTextConfirmPassword;
    Spinner SpinnerUserType;
    Button ButtonRegister;
    String UserType[] = {"Admin", "Member"};

    private Databasehelp dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.registerform);
        EditTextUserId=(EditText) findViewById(R.id.txtRegisterUsername);
        SpinnerUserType=(Spinner) findViewById(R.id.spnUsertypes);
        EditTextPassword=(EditText) findViewById(R.id.txtRegisterPassword);
        EditTextConfirmPassword=(EditText) findViewById(R.id.txtRegisterConPassword);
        ButtonRegister=(Button) findViewById(R.id.btnRegisterButton);

        dbHelper=new Databasehelp(this);
        dbHelper.OpenDB();

        ArrayAdapter ad=new ArrayAdapter(this, android.R.layout.simple_spinner_item,UserType);
        ad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        SpinnerUserType.setAdapter(ad);

        ButtonRegister.setOnClickListener(view -> {

            if (EditTextUserId.getText().toString().isEmpty() ||
                    EditTextPassword.getText().toString().isEmpty() ||
                    EditTextConfirmPassword.getText().toString().isEmpty()){

                Toast.makeText(getApplicationContext(), "Fields Can't be blank",
                        Toast.LENGTH_LONG).show();
            }
            else if (EditTextPassword.getText().toString().length()<3){
                Toast.makeText(getApplicationContext(),
                        "Password must have more than 3 characters",Toast.LENGTH_LONG).show();

            }
            else if (!EditTextPassword.getText().toString().equals(EditTextConfirmPassword.getText().toString()))
            {
                Toast.makeText(getApplicationContext(),
                        "Password and confirm password should match Login",Toast.LENGTH_LONG).show();
            }
            else {
                User userClass=new User
                        (EditTextUserId.getText().toString(),
                                EditTextPassword.getText().toString(),
                                SpinnerUserType.getSelectedItem().toString());


                if(dbHelper.CreateNewUser(userClass)) {
                    Toast.makeText(getApplicationContext(), "User Created",
                            Toast.LENGTH_LONG).show();

                    Toast.makeText(getApplicationContext(), EditTextUserId.getText().toString() + " has registered as " + SpinnerUserType.getSelectedItem().toString(),
                            Toast.LENGTH_LONG).show();

                }

                else {
                    Toast.makeText(getApplicationContext(), "User Creation Failed",
                            Toast.LENGTH_LONG).show();
                }
            }
        });

    }
}
