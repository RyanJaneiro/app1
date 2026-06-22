package com.example.app1;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.*;

public class AddStudentActivity extends AppCompatActivity {

    EditText nim,nama;
    Button simpan;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_student);

        nim=findViewById(R.id.nim);
        nama=findViewById(R.id.nama);
        simpan=findViewById(R.id.btnSimpan);

        db=new DatabaseHelper(this);

        simpan.setOnClickListener(v -> {

            db.addStudent(
                    nim.getText().toString(),
                    nama.getText().toString());

            Toast.makeText(this,
                    "Data Tersimpan",
                    Toast.LENGTH_SHORT).show();

            finish();
        });
    }
}