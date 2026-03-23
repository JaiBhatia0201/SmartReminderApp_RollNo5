package com.example.smartreminderapp;

import java.util.concurrent.TimeUnit;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import org.jetbrains.annotations.NotNull;

public class MainActivity extends AppCompatActivity {

    // UI Elements
    private EditText etTitle, etDescription, etTime, etStatus;
    private TextView tvLocationCoords;
    private Button btnGetLocation, btnAddReminder, btnViewReminders;

    // Database and GPS Objects
    private DatabaseHelper dbHelper;
    private FusedLocationProviderClient fusedLocationClient;

    // Permission Code
    private static final int LOCATION_PERMISSION_CODE = 100;
    private String currentLocationString = "Location: Not Fetched";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (android.os.Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, 101);
            }
        }

        // Initialize UI Elements
        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        etTime = findViewById(R.id.etTime);
        etStatus = findViewById(R.id.etStatus);
        tvLocationCoords = findViewById(R.id.tvLocationCoords);
        btnGetLocation = findViewById(R.id.btnGetLocation);
        btnAddReminder = findViewById(R.id.btnAddReminder);
        btnViewReminders = findViewById(R.id.btnViewReminders);

        // Initialize Database and Location Client
        dbHelper = new DatabaseHelper(this);
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        // 1. GET LOCATION BUTTON CLICK
        btnGetLocation.setOnClickListener(v -> {
            // Check if user gave GPS permission
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                // Ask for permission if not granted
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, LOCATION_PERMISSION_CODE);
            } else {
                // Permission granted, fetch location
                fetchLocation();
            }
        });

        // 2. ADD REMINDER BUTTON CLICK
        btnAddReminder.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String desc = etDescription.getText().toString().trim();
            String time = etTime.getText().toString().trim();
            String status = etStatus.getText().toString().trim();

            // Basic validation to ensure fields aren't empty
            if (title.isEmpty() || desc.isEmpty() || time.isEmpty() || status.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // Insert into SQLite database
            boolean isInserted = dbHelper.insertReminder(title, desc, time, currentLocationString, status);

            if (isInserted) {
                Toast.makeText(MainActivity.this, "Reminder Saved Successfully!", Toast.LENGTH_SHORT).show();
                // Clear inputs after saving
                etTitle.setText("");
                etDescription.setText("");
                etTime.setText("");
                etStatus.setText("");
                tvLocationCoords.setText("Location: Not Fetched");
                currentLocationString = "Location: Not Fetched";
            } else {
                Toast.makeText(MainActivity.this, "Failed to save reminder", Toast.LENGTH_SHORT).show();
            }
        });

        // 3. VIEW REMINDERS BUTTON CLICK
        btnViewReminders.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(MainActivity.this, ViewReminderActivity.class);
            startActivity(intent);
        });

        PeriodicWorkRequest reminderRequest = new PeriodicWorkRequest.Builder(
                ReminderWorker.class,
                10, TimeUnit.MINUTES)
                .build();

        // Enqueue the unique background task
        WorkManager.getInstance(this).enqueue(reminderRequest);
    }

    // Method to actually get the GPS coordinates
    private void fetchLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            fusedLocationClient.getLastLocation().addOnSuccessListener(this, location -> {
                if (location != null) {
                    // Successfully grabbed GPS
                    double lat = location.getLatitude();
                    double lon = location.getLongitude();
                    currentLocationString = "Lat: " + lat +", Lon: " + lon;
                    tvLocationCoords.setText(currentLocationString);
                    Toast.makeText(MainActivity.this, "Location Fetched!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Turn on GPS and try again", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    // Handle the pop-up where the user clicks "Allow" or "Deny" for GPS
    @Override
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                fetchLocation();
            } else {
                Toast.makeText(this, "GPS Permission Denied", Toast.LENGTH_SHORT).show();
            }
        }
    }

}