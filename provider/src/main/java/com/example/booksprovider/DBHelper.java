package com.example.booksprovider;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "books.db";
    private static final int DB_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE books (_id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT, author TEXT)");

        ContentValues v1 = new ContentValues();
        v1.put("title", "Война и мир");
        v1.put("author", "Толстой");
        db.insert("books", null, v1);

        ContentValues v2 = new ContentValues();
        v2.put("title", "Преступление и наказание");
        v2.put("author", "Достоевский");
        db.insert("books", null, v2);

        ContentValues v3 = new ContentValues();
        v3.put("title", "Мастер и Маргарита");
        v3.put("author", "Булгаков");
        db.insert("books", null, v3);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS books");
        onCreate(db);
    }
}
