package com.example.trabajoenclase;

import android.app.Application;
import androidx.room.Room;
import com.example.trabajoenclase.data.AppDatabase;

public class AirportApp extends Application {
    private static AirportApp instance;
    private AppDatabase database;

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;
        database = Room.databaseBuilder(
            getApplicationContext(),
            AppDatabase.class,
            "airport_database"
        ).build();
    }

    public static AirportApp getInstance() {
        return instance;
    }

    public AppDatabase getDatabase() {
        return database;
    }
}
