package com.example.lab7;

import android.content.Context;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteDatabase;
import android.content.ContentValues;
import android.database.Cursor;


public class BookDbHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "library.db";
    public static final int DB_VERSION = 1;

    public static final String TABLE_BOOKS = "books";
    public static final String  ID = "id";

    public static final String TITLE = "title";

    public static final String AUTHOR = "author";
    public static final String GENRE = "genre";

    public static final String YEAR = "year";

    public BookDbHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db){
        String sql = "CREATE TABLE " + TABLE_BOOKS + " ( "
                + ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                TITLE + " TEXT, " +
                AUTHOR + " TEXT, " +
                GENRE + " TEXT, " +
                YEAR + " INTEGER" +
                ")";
        db.execSQL(sql);

        ContentValues cv = new ContentValues();
        cv.put(TITLE, "The Lord of the Rings");
        cv.put(AUTHOR, "J.R.R. Tolkien");
        cv.put(GENRE, "Fantasy");
        cv.put(YEAR, 1954);
        db.insert(TABLE_BOOKS, null, cv);

        cv.clear();
        cv.put(TITLE, "The Alchemist");
        cv.put(AUTHOR, "Paulo Coelho");
        cv.put(GENRE, "Fiction");
        cv.put(YEAR, 1988);
        db.insert(TABLE_BOOKS, null, cv);

        cv.clear();
        cv.put(TITLE, "A Song of Ice and Fire");
        cv.put(AUTHOR, "George R. R. Martin");
        cv.put(GENRE, "Fantasy");
        cv.put(YEAR, 1996);
        db.insert(TABLE_BOOKS, null, cv);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKS);
        onCreate(db);
    }

    public long insertBook(String title, String author, String genre, int year) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(TITLE, title);
        cv.put(AUTHOR, author);
        cv.put(GENRE, genre);
        cv.put(YEAR, year);
        return db.insert(TABLE_BOOKS, null, cv);
    }

    public int updateBook(long id, String title, String author, String genre, int year) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(TITLE, title);
        cv.put(AUTHOR, author);
        cv.put(GENRE, genre);
        cv.put(YEAR, year);
        return db.update(TABLE_BOOKS, cv, ID + "=?", new String[]{String.valueOf(id)});


    }

    public int deleteBook(long id) {
        SQLiteDatabase db = getWritableDatabase();
        return db.delete(TABLE_BOOKS, ID + "=?",  new String[]{String.valueOf(id)});
    }

    public Cursor getAllBooksCursor() {
        SQLiteDatabase db = getWritableDatabase();
        String sql = "SELECT " + ID + " AS _id, "
        + TITLE + ", " + AUTHOR + ", " + GENRE +
        ", " + YEAR + " FROM " + TABLE_BOOKS + " ORDER BY " + TITLE;
        return db.rawQuery(sql, null);
    }

    public Cursor getBookById(long id) {
        SQLiteDatabase db = getReadableDatabase();
        String sql = "SELECT " + ID + " AS _id, " +
                TITLE + ", " + AUTHOR + ", " + GENRE + ", " + YEAR +
                " FROM " + TABLE_BOOKS +
                " WHERE " + ID + " = ?";
        return db.rawQuery(sql, new String[]{ String.valueOf(id) });
    }


}
