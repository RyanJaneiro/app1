package com.example.app1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.*;

public class RegisterActivity extends AppCompatActivity {

    EditText email,password;
    Button register;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        email=findViewById(R.id.email);
        password=findViewById(R.id.password);
        register=findViewById(R.id.btnRegister);

        db=new DatabaseHelper(this);

        register.setOnClickListener(v -> {

            if(db.register(
                    email.getText().toString(),
                    password.getText().toString())){

                Toast.makeText(this,
                        "Berhasil Register",
                        Toast.LENGTH_SHORT).show();

                finish();
            }
        });
    }
}