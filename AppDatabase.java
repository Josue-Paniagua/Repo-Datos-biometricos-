package com.example.trabajoenclase.data;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.example.trabajoenclase.data.dao.InterviewDao;
import com.example.trabajoenclase.data.model.Interview;
import com.example.trabajoenclase.data.util.Converters;

@Database(entities = {Interview.class}, version = 1)
@TypeConverters({Converters.class})
public abstract class AppDatabase extends RoomDatabase {
    public abstract InterviewDao interviewDao();
}
