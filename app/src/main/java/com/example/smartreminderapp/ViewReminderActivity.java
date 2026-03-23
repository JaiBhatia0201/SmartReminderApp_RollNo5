package com.example.smartreminderapp;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ViewReminderActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private DatabaseHelper dbHelper;
    private ArrayList<Reminder> reminderList;
    private ReminderAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_reminders);

        recyclerView = findViewById(R.id.recyclerViewReminders);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DatabaseHelper(this);
        reminderList = new ArrayList<>();

        loadRemindersFromDatabase();
    }

    private void loadRemindersFromDatabase() {
        Cursor cursor = dbHelper.getAllReminders();

        if (cursor.getCount() == 0) {
            Toast.makeText(this, "No Reminders Found", Toast.LENGTH_SHORT).show();
            return;
        }

        while (cursor.moveToNext()) {
            // Read columns exactly as defined in DatabaseHelper
            String title = cursor.getString(1);
            String desc = cursor.getString(2);
            String time = cursor.getString(3);
            String location = cursor.getString(4);
            String status = cursor.getString(5);

            reminderList.add(new Reminder(title, desc, time, location, status));
        }

        adapter = new ReminderAdapter(reminderList);
        recyclerView.setAdapter(adapter);
    }
}
