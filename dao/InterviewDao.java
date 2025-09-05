package com.example.trabajoenclase.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.example.trabajoenclase.data.model.Interview;
import java.util.List;

@Dao
public interface InterviewDao {
    @Insert
    long insert(Interview interview);

    @Update
    void update(Interview interview);

    @Delete
    void delete(Interview interview);

    @Query("SELECT * FROM interviews ORDER BY timestamp DESC")
    LiveData<List<Interview>> getAllInterviews();

    @Query("SELECT * FROM interviews WHERE isPending = 1")
    List<Interview> getPendingInterviews();

    @Query("SELECT * FROM interviews WHERE nationality = :nationality")
    LiveData<List<Interview>> getInterviewsByNationality(String nationality);

    @Query("SELECT AVG(interviewDuration) FROM interviews WHERE nationality = :nationality")
    LiveData<Double> getAverageInterviewDurationByNationality(String nationality);

    @Query("DELETE FROM interviews WHERE nationality IN ('USA', 'Guatemala')")
    void deleteExcludedNationalities();
}
