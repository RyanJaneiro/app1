package com.example.app1;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;

public class LoginActivity extends AppCompatActivity {

    EditText email,password;
    Button login,register;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        email=findViewById(R.id.email);
        password=findViewById(R.id.password);

        login=findViewById(R.id.btnLogin);
        register=findViewById(R.id.btnRegister);

        db=new DatabaseHelper(this);

        login.setOnClickListener(v -> {

            if(db.login(
                    email.getText().toString(),
                    password.getText().toString())){

                SharedPreferences sp =
                        getSharedPreferences(
                                "session",
                                MODE_PRIVATE);

                sp.edit()
                        .putBoolean("login",true)
                        .apply();

                startActivity(
                        new Intent(
                                this,
                                DashboardActivity.class));

            }else{
                Toast.makeText(this,
                        "Login Gagal",
                        Toast.LENGTH_SHORT).show();
            }

        });

        register.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            this,
                            RegisterActivity.class));

        });
    }
}