package com.example.smartreminderapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Personalized Database and Table Names for Roll No 5
    private static final String DATABASE_NAME = "ReminderDB_5.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "reminder_5";

    // Column Names
    private static final String COL_ID = "id";
    private static final String COL_TITLE = "title";
    private static final String COL_DESC = "description";
    private static final String COL_TIME = "time";
    private static final String COL_LOCATION = "location";
    private static final String COL_STATUS = "status";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate (SQLiteDatabase db) {
        // SQL query to create the table
        String createTableQuery = "CREATE TABLE " + TABLE_NAME + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_TITLE + " TEXT, " +
                COL_DESC + " TEXT, " +
                COL_TIME + " TEXT, " +
                COL_LOCATION + " TEXT, " +
                COL_STATUS + " TEXT)";
        db.execSQL(createTableQuery);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop older table if it exists and recreate
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // Method to insert a new reminder
    public boolean insertReminder(String title, String description, String time, String location, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();

        contentValues.put(COL_TITLE, title);
        contentValues.put(COL_DESC, description);
        contentValues.put(COL_TIME, time);
        contentValues.put(COL_LOCATION, location);
        contentValues.put(COL_STATUS, status);

        // insert() returns -1 if there was an error
        long result = db.insert(TABLE_NAME, null, contentValues);
        return result != -1;
    }

    // Method to retrieve all reminders
    public Cursor getAllReminders() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
    }
}
