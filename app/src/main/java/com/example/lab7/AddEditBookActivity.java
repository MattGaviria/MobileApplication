package com.example.lab7;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddEditBookActivity extends AppCompatActivity {

    private BookDbHelper db;
    private long bookId = -1;

    private EditText edtTitle, edtAuthor, edtGenre, edtYear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_book);

        db = new BookDbHelper(this);

        edtTitle = findViewById(R.id.edtTitle);
        edtAuthor = findViewById(R.id.edtAuthor);
        edtGenre  = findViewById(R.id.edtGenre);
        edtYear   = findViewById(R.id.edtYear);
        Button btnSave   = findViewById(R.id.btnSave);
        Button btnDelete = findViewById(R.id.btnDelete);

        if (getIntent() != null && getIntent().hasExtra("BOOK_ID")) {
            bookId = getIntent().getLongExtra("BOOK_ID", -1);
            if (bookId != -1) {
                try (Cursor c = db.getBookById(bookId)) {
                    if (c.moveToFirst()) {
                        edtTitle.setText(c.getString(c.getColumnIndexOrThrow(BookDbHelper.TITLE)));
                        edtAuthor.setText(c.getString(c.getColumnIndexOrThrow(BookDbHelper.AUTHOR)));
                        edtGenre.setText(c.getString(c.getColumnIndexOrThrow(BookDbHelper.GENRE)));
                        edtYear.setText(String.valueOf(c.getInt(c.getColumnIndexOrThrow(BookDbHelper.YEAR))));
                    }
                }
                btnDelete.setVisibility(android.view.View.VISIBLE);
            }
        }

        btnSave.setOnClickListener(v -> {
            String t = edtTitle.getText().toString().trim();
            String a = edtAuthor.getText().toString().trim();
            String g = edtGenre.getText().toString().trim();
            String ys = edtYear.getText().toString().trim();
            if (t.isEmpty() || a.isEmpty() || g.isEmpty() || ys.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            int y = 0; try { y = Integer.parseInt(ys); } catch (NumberFormatException ignored) {}

            if (bookId == -1) db.insertBook(t, a, g, y);
            else db.updateBook(bookId, t, a, g, y);

            finish();
        });

        btnDelete.setOnClickListener(v -> {
            if (bookId != -1) db.deleteBook(bookId);
            finish();
        });
    }
}