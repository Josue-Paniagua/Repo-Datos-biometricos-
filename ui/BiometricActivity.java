package com.example.trabajoenclase.ui;

import android.os.Bundle;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.trabajoenclase.viewmodel.InterviewViewModel;

import java.util.concurrent.Executor;

public class BiometricActivity extends AppCompatActivity {
    private BiometricPrompt biometricPrompt;
    private BiometricPrompt.PromptInfo promptInfo;
    private InterviewViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        viewModel = new ViewModelProvider(this).get(InterviewViewModel.class);

        if (!checkBiometricSupport()) {
            Toast.makeText(this, "Autenticación biométrica no disponible", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        setupBiometricAuth();
    }

    private boolean checkBiometricSupport() {
        BiometricManager biometricManager = BiometricManager.from(this);
        switch (biometricManager.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_STRONG)) {
            case BiometricManager.BIOMETRIC_SUCCESS:
                return true;
            case BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE:
            case BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE:
            case BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED:
            default:
                return false;
        }
    }

    private void setupBiometricAuth() {
        Executor executor = ContextCompat.getMainExecutor(this);

        biometricPrompt = new BiometricPrompt(this, executor,
                new BiometricPrompt.AuthenticationCallback() {
                    @Override
                    public void onAuthenticationSucceeded(@NonNull BiometricPrompt.AuthenticationResult result) {
                        super.onAuthenticationSucceeded(result);

                        // Procesamos los datos biométricos
                        BiometricPrompt.CryptoObject cryptoObject = result.getCryptoObject();
                        byte[] biometricData = processBiometricData(result);

                        // Guardamos los datos en el ViewModel
                        viewModel.setBiometricData(biometricData);

                        Toast.makeText(BiometricActivity.this,
                            "Datos biométricos capturados correctamente", Toast.LENGTH_SHORT).show();

                        setResult(RESULT_OK);
                        finish();
                    }

                    @Override
                    public void onAuthenticationError(int errorCode, @NonNull CharSequence errString) {
                        super.onAuthenticationError(errorCode, errString);
                        Toast.makeText(BiometricActivity.this,
                            "Error de autenticación: " + errString, Toast.LENGTH_SHORT).show();
                        setResult(RESULT_CANCELED);
                        finish();
                    }

                    @Override
                    public void onAuthenticationFailed() {
                        super.onAuthenticationFailed();
                        Toast.makeText(BiometricActivity.this,
                            "Autenticación fallida", Toast.LENGTH_SHORT).show();
                    }
                });

        promptInfo = new BiometricPrompt.PromptInfo.Builder()
                .setTitle("Captura de datos biométricos")
                .setSubtitle("Coloque su huella digital para continuar")
                .setNegativeButtonText("Cancelar")
                .build();

        // Mostrar el prompt biométrico
        biometricPrompt.authenticate(promptInfo);
    }

    private byte[] processBiometricData(BiometricPrompt.AuthenticationResult result) {
        // En un caso real, aquí procesaríamos los datos biométricos
        // Por ahora, generamos datos de prueba
        long timestamp = System.currentTimeMillis();
        String dummyData = "BIOMETRIC_" + timestamp;
        return dummyData.getBytes();
    }
}
