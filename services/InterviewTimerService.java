package com.example.trabajoenclase.services;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

public class InterviewTimerService extends Service {
    private final IBinder binder = new LocalBinder();
    private long startTime = 0L;
    private boolean isRunning = false;
    private final MutableLiveData<Long> elapsedTime = new MutableLiveData<>();
    private static final long MIN_INTERVIEW_TIME = 30 * 1000; // 30 segundos
    private static final long MAX_INTERVIEW_TIME = 2 * 60 * 60 * 1000; // 2 horas

    public class LocalBinder extends Binder {
        public InterviewTimerService getService() {
            return InterviewTimerService.this;
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        return binder;
    }

    public void startTimer() {
        if (!isRunning) {
            startTime = SystemClock.elapsedRealtime();
            isRunning = true;
            new Thread(() -> {
                while (isRunning) {
                    long currentTime = SystemClock.elapsedRealtime() - startTime;
                    elapsedTime.postValue(currentTime);
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }).start();
        }
    }

    public void stopTimer() {
        isRunning = false;
    }

    public LiveData<Long> getElapsedTime() {
        return elapsedTime;
    }

    public boolean isValidInterviewDuration(long duration) {
        return duration >= MIN_INTERVIEW_TIME && duration <= MAX_INTERVIEW_TIME;
    }
}
