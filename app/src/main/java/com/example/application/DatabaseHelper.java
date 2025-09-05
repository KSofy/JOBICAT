package com.example.application;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "jobicat.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_HOBBIES = "hobbies";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NOMBRE = "nombre";
    public static final String COLUMN_DIFICULTAD = "dificultad";

    private static final String CREATE_TABLE_HOBBIES =
            "CREATE TABLE " + TABLE_HOBBIES + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_NOMBRE + " TEXT NOT NULL, " +
                    COLUMN_DIFICULTAD + " TEXT NOT NULL);";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_HOBBIES);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HOBBIES);
        onCreate(db);
    }

    // CRUD
    public long addHobby(Hobby hobby) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOMBRE, hobby.getNombre());
        values.put(COLUMN_DIFICULTAD, hobby.getDificultad());
        return db.insert(TABLE_HOBBIES, null, values);
    }

    public List<Hobby> getAllHobbies() {
        List<Hobby> hobbies = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_HOBBIES, null, null, null, null, null, COLUMN_ID + " DESC");
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String nombre = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOMBRE));
                String dificultad = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DIFICULTAD));
                hobbies.add(new Hobby(id, nombre, dificultad));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return hobbies;
    }

    public int updateHobby(Hobby hobby) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOMBRE, hobby.getNombre());
        values.put(COLUMN_DIFICULTAD, hobby.getDificultad());
        return db.update(TABLE_HOBBIES, values, COLUMN_ID + "=?", new String[]{String.valueOf(hobby.getId())});
    }

    public void deleteHobby(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_HOBBIES, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
    }
}

