package com.example.app1;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;

public class StudentListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_list);

        TextView tv =
                findViewById(R.id.tvData);

        DatabaseHelper db =
                new DatabaseHelper(this);

        Cursor c = db.getStudents();

        StringBuilder data =
                new StringBuilder();

        while(c.moveToNext()){

            data.append("NIM : ")
                    .append(c.getString(1))
                    .append("\n");

            data.append("Nama : ")
                    .append(c.getString(2))
                    .append("\n\n");
        }

        tv.setText(data.toString());
    }
}