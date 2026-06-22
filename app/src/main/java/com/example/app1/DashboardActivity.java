package com.example.app1;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        Button tambah =
                findViewById(R.id.btnTambah);

        Button lihat =
                findViewById(R.id.btnLihat);

        tambah.setOnClickListener(v ->
                startActivity(
                        new Intent(this,
                                AddStudentActivity.class)));

        lihat.setOnClickListener(v ->
                startActivity(
                        new Intent(this,
                                StudentListActivity.class)));
    }
}