package com.example.lab7;

import android.os.Bundle;
import android.content.Intent;
import android.database.Cursor;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private BookDbHelper db;
    private ListView listview;
    private SimpleCursorAdapter adapter;
    private Cursor cursor;

    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new BookDbHelper(this);
        listview = findViewById(R.id.lvBooks);
        Button btnAdd = findViewById(R.id.btnAdd);

        refreshList();

        listview.setOnItemClickListener((parent, view, position, id) -> {
            Intent i = new Intent(MainActivity.this, AddEditBookActivity.class);
            i.putExtra("BOOK_ID", id); // 'id' here is the _id from the cursor
            startActivity(i);
                });

        btnAdd.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AddEditBookActivity.class);
            startActivity(i);


        });
    }

    private void refreshList() {

        if (cursor != null && !cursor.isClosed()) cursor.close();
        cursor = db.getAllBooksCursor();

        // Map DB columns to row views
        String[] from = new String[]{BookDbHelper.TITLE, BookDbHelper.AUTHOR, BookDbHelper.GENRE,
                BookDbHelper.YEAR};
        int[] to = new int[]{R.id.txtTitle, R.id.txtAuthor, R.id.txtMeta, R.id.txtMeta};

        adapter = new SimpleCursorAdapter(
                this,
                R.layout.row_book,
                cursor,
                from,
                to,
                0
        );

        adapter.setViewBinder((view, c, columnIndex) -> {
            if (view.getId() == R.id.txtMeta) {
                String genre = c.getString(c.getColumnIndexOrThrow(BookDbHelper.GENRE));
                int year = c.getInt(c.getColumnIndexOrThrow(BookDbHelper.YEAR));
                ((android.widget.TextView) view).setText(genre + " • " + year);
                return true; // handled
            }
            return false; // let adapter handle default mappings
        });

        listview.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshList();

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (cursor != null) cursor.close();
    }


}
