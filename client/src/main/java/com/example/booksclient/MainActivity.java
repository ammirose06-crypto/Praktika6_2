package com.example.booksclient;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final Uri BOOKS_URI = Uri.parse("content://com.example.booksprovider/books");
    private static final String JSON_FILE = "books.json";

    private List<Book> bookList = new ArrayList<>();
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textResult = findViewById(R.id.textResult);

        Button btnReadProvider = findViewById(R.id.btnReadProvider);
        Button btnSaveJson = findViewById(R.id.btnSaveJson);
        Button btnLoadJson = findViewById(R.id.btnLoadJson);

        btnReadProvider.setOnClickListener(v -> readFromProvider());
        btnSaveJson.setOnClickListener(v -> saveToJson());
        btnLoadJson.setOnClickListener(v -> loadFromJson());
    }

    private void readFromProvider() {
        bookList.clear();
        StringBuilder sb = new StringBuilder("Книги из провайдера:\n");

        try {
            Cursor cursor = getContentResolver().query(
                    BOOKS_URI,
                    new String[]{"_id", "title", "author"},
                    null, null, "title ASC");

            if (cursor != null) {
                while (cursor.moveToNext()) {
                    Book book = new Book();
                    book.id = cursor.getInt(cursor.getColumnIndexOrThrow("_id"));
                    book.title = cursor.getString(cursor.getColumnIndexOrThrow("title"));
                    book.author = cursor.getString(cursor.getColumnIndexOrThrow("author"));
                    bookList.add(book);

                    sb.append(book.title).append(" - ").append(book.author).append("\n");
                }
                cursor.close();
            }
        } catch (Exception e) {
            sb.append("Ошибка! Сначала установите приложение Книги (провайдер)");
            e.printStackTrace();
        }

        textResult.setText(sb.toString());
    }

    private void saveToJson() {
        if (bookList.isEmpty()) {
            readFromProvider();
        }
        if (bookList.isEmpty()) {
            Toast.makeText(this, "Нет данных для сохранения", Toast.LENGTH_SHORT).show();
            return;
        }

        Gson gson = new Gson();
        String json = gson.toJson(bookList);

        File file = new File(getFilesDir(), JSON_FILE);
        try {
            FileWriter writer = new FileWriter(file);
            writer.write(json);
            writer.close();
            textResult.setText("Сохранено в файл:\n" + file.getAbsolutePath() + "\n\n" + json);
            Toast.makeText(this, "JSON сохранён", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Ошибка записи", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadFromJson() {
        File file = new File(getFilesDir(), JSON_FILE);
        if (!file.exists()) {
            Toast.makeText(this, "Сначала сохраните JSON", Toast.LENGTH_SHORT).show();
            return;
        }

        Gson gson = new Gson();
        Type listType = new TypeToken<List<Book>>() {}.getType();

        try {
            FileReader reader = new FileReader(file);
            List<Book> users = gson.fromJson(reader, listType);
            reader.close();

            StringBuilder sb = new StringBuilder("Из JSON файла:\n");
            for (Book book : users) {
                sb.append("ID: ").append(book.id).append("\n");
                sb.append("Название: ").append(book.title).append("\n");
                sb.append("Автор: ").append(book.author).append("\n\n");
            }
            textResult.setText(sb.toString());
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Ошибка чтения", Toast.LENGTH_SHORT).show();
        }
    }
}
