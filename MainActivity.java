package com.example.trabajoenclase;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;

import com.example.trabajoenclase.services.InterviewTimerService;
import com.example.trabajoenclase.ui.BiometricActivity;

public class MainActivity extends AppCompatActivity {
    private InterviewTimerService timerService;
    private boolean bound = false;
    private TextView timerTextView;
    private Button startButton;
    private Button stopButton;
    private Button biometricButton;

    private final ServiceConnection connection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName className, IBinder service) {
            InterviewTimerService.LocalBinder binder = (InterviewTimerService.LocalBinder) service;
            timerService = binder.getService();
            bound = true;
            setupTimerObserver();
        }

        @Override
        public void onServiceDisconnected(ComponentName arg0) {
            bound = false;
        }
    };

    private final ActivityResultLauncher<Intent> biometricLauncher = registerForActivityResult(
        new ActivityResultContracts.StartActivityForResult(),
        result -> {
            if (result.getResultCode() == RESULT_OK) {
                // Procesar datos biométricos capturados
                startInterview();
            }
        }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeViews();
        bindTimerService();
    }

    private void initializeViews() {
        timerTextView = findViewById(R.id.timerTextView);
        startButton = findViewById(R.id.startButton);
        stopButton = findViewById(R.id.stopButton);
        biometricButton = findViewById(R.id.biometricButton);

        startButton.setOnClickListener(v -> launchBiometricCapture());
        stopButton.setOnClickListener(v -> stopInterview());
        biometricButton.setOnClickListener(v -> launchBiometricCapture());
    }

    private void bindTimerService() {
        Intent intent = new Intent(this, InterviewTimerService.class);
        bindService(intent, connection, Context.BIND_AUTO_CREATE);
    }

    private void setupTimerObserver() {
        if (bound) {
            timerService.getElapsedTime().observe(this, elapsedTime -> {
                long seconds = elapsedTime / 1000;
                long minutes = seconds / 60;
                seconds = seconds % 60;
                timerTextView.setText(String.format("%02d:%02d", minutes, seconds));
            });
        }
    }

    private void launchBiometricCapture() {
        Intent intent = new Intent(this, BiometricActivity.class);
        biometricLauncher.launch(intent);
    }

    private void startInterview() {
        if (bound) {
            timerService.startTimer();
            updateButtonStates(true);
        }
    }

    private void stopInterview() {
        if (bound) {
            timerService.stopTimer();
            updateButtonStates(false);
        }
    }

    private void updateButtonStates(boolean interviewInProgress) {
        startButton.setEnabled(!interviewInProgress);
        stopButton.setEnabled(interviewInProgress);
        biometricButton.setEnabled(!interviewInProgress);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (bound) {
            unbindService(connection);
            bound = false;
        }
    }
}