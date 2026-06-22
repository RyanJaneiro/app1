package com.example.app1;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.*;

public class DatabaseHelper extends SQLiteOpenHelper {

    public DatabaseHelper(Context context) {
        super(context, "app.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(
                "CREATE TABLE users(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "email TEXT," +
                        "password TEXT)"
        );

        db.execSQL(
                "CREATE TABLE students(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "nim TEXT," +
                        "nama TEXT)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion,
                          int newVersion) {

    }

    public boolean register(String email,
                            String password){

        SQLiteDatabase db = getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("email", email);
        cv.put("password", password);

        long result = db.insert("users",
                null,
                cv);

        return result != -1;
    }

    public boolean login(String email,
                         String password){

        SQLiteDatabase db = getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT * FROM users WHERE email=? AND password=?",
                new String[]{email,password});

        return c.getCount() > 0;
    }

    public boolean addStudent(String nim,
                              String nama){

        SQLiteDatabase db = getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("nim", nim);
        cv.put("nama", nama);

        long result = db.insert(
                "students",
                null,
                cv);

        return result != -1;
    }

    public Cursor getStudents(){
        SQLiteDatabase db = getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM students",
                null);
    }
}