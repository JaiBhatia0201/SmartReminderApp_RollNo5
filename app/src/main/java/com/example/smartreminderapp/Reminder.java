package com.example.smartreminderapp;

public class Reminder {
    String title,description, time, location, status;

    public Reminder(String title, String description, String time, String location, String status) {
        this.title = title;
        this.description = description;
        this.time = time;
        this.location = location;
        this.status = status;
    }
}
