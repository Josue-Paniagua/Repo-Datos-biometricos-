package com.example.trabajoenclase.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "interviews")
public class Interview {
    @PrimaryKey(autoGenerate = true)
    private long id;

    private String nationality;
    private String gender;
    private int height;
    private long interviewDuration;
    private byte[] biometricData;
    private long timestamp;
    private boolean isPending;

    public Interview(String nationality, String gender, int height, long interviewDuration, byte[] biometricData) {
        this.nationality = nationality;
        this.gender = gender;
        this.height = height;
        this.interviewDuration = interviewDuration;
        this.biometricData = biometricData;
        this.timestamp = System.currentTimeMillis();
        this.isPending = true;
    }

    // Getters
    public long getId() { return id; }
    public String getNationality() { return nationality; }
    public String getGender() { return gender; }
    public int getHeight() { return height; }
    public long getInterviewDuration() { return interviewDuration; }
    public byte[] getBiometricData() { return biometricData; }
    public long getTimestamp() { return timestamp; }
    public boolean isPending() { return isPending; }

    // Setters
    public void setId(long id) { this.id = id; }
    public void setNationality(String nationality) { this.nationality = nationality; }
    public void setGender(String gender) { this.gender = gender; }
    public void setHeight(int height) { this.height = height; }
    public void setInterviewDuration(long interviewDuration) { this.interviewDuration = interviewDuration; }
    public void setBiometricData(byte[] biometricData) { this.biometricData = biometricData; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
    public void setPending(boolean pending) { isPending = pending; }
}
