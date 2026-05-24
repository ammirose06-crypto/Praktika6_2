package com.example.booksprovider;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView textBooks = findViewById(R.id.textBooks);
        StringBuilder sb = new StringBuilder("Книги в базе:\n");

        Cursor cursor = getContentResolver().query(
                BookProvider.CONTENT_URI,
                new String[]{"_id", "title", "author"},
                null, null, "title ASC");

        if (cursor != null) {
            while (cursor.moveToNext()) {
                String title = cursor.getString(cursor.getColumnIndexOrThrow("title"));
                String author = cursor.getString(cursor.getColumnIndexOrThrow("author"));
                sb.append(title).append(" - ").append(author).append("\n");
            }
            cursor.close();
        }

        textBooks.setText(sb.toString());
    }
}
