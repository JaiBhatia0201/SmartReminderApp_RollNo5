# Smart Reminder App 📍⏰

An Android application developed for **Assignment 1** that allows users to seamlessly schedule tasks, attach their current geographical GPS coordinates, and receive guaranteed background notifications. 

**Developer:** Jai Chandru Bhatia  
**Institute:** Vivekanand Education Society Institute of Technology (VESIT)  
**Roll Number:** 5  

---

## 🚀 Key Features

* **Context-Aware Reminders:** Users can log a Title, Description, Time, and a dynamically assigned `Status` field.
* **One-Tap GPS Integration:** Utilizes the Google Play Services `FusedLocationProviderClient` to fetch and store the user's exact Latitude and Longitude.
* **Persistent Local Storage:** Data is securely saved using a custom SQLite implementation.
* **Background Alerts:** Employs Android Jetpack's `WorkManager` to continuously check for pending tasks and trigger High-Priority system notifications, even if the app is closed.
* **Modern UI:** Features a clean, Material Design-inspired interface with a `RecyclerView` for viewing saved data.

---

## 🧮 Assignment Personalization Rules Applied

This application was dynamically built based on the mathematical constraints for **Roll Number 5**:

* **Database Name:** `ReminderDB_5`
* **Table Name:** `reminder_5`
* **Extra Database Field:** Calculated via `Roll No % 3` (5 % 3 = 2). Result: **`status`**.
* **Background Task Interval:** Calculated via `Roll No % 4` (5 % 4 = 1). Result: **10 Minutes**.
* **Notification Message:** Based on the last digit (5). Result: **"Alert: You have a pending reminder"**.

---

## 🛠️ Tech Stack

* **Language:** Java
* **UI:** XML (ConstraintLayout, CardView, RecyclerView)
* **Database:** SQLite (`SQLiteOpenHelper`)
* **Background Processing:** AndroidX WorkManager
* **Hardware APIs:** Fused Location Provider (GPS)
