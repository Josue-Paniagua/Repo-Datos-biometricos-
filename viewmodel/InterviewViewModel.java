package com.example.trabajoenclase.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;

import com.example.trabajoenclase.AirportApp;
import com.example.trabajoenclase.data.model.Interview;
import com.example.trabajoenclase.repository.InterviewRepository;

import java.util.List;

public class InterviewViewModel extends AndroidViewModel {
    private final InterviewRepository repository;
    private final MutableLiveData<String> nationality = new MutableLiveData<>();
    private final MutableLiveData<String> gender = new MutableLiveData<>();
    private final MutableLiveData<Integer> height = new MutableLiveData<>();
    private final MutableLiveData<byte[]> biometricData = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isProcessing = new MutableLiveData<>(false);

    public InterviewViewModel(Application application) {
        super(application);
        repository = new InterviewRepository(((AirportApp) application).getDatabase());
    }

    public void setPersonalData(String nationality, String gender, int height) {
        this.nationality.setValue(nationality);
        this.gender.setValue(gender);
        this.height.setValue(height);
    }

    public void setBiometricData(byte[] data) {
        this.biometricData.setValue(data);
    }

    public void saveInterview(long interviewDuration) {
        if (isValidData()) {
            isProcessing.setValue(true);
            Interview interview = new Interview(
                nationality.getValue(),
                gender.getValue(),
                height.getValue(),
                interviewDuration,
                biometricData.getValue()
            );
            repository.saveInterview(interview, () -> {
                isProcessing.postValue(false);
                clearData();
            });
        }
    }

    private boolean isValidData() {
        return nationality.getValue() != null &&
               gender.getValue() != null &&
               height.getValue() != null &&
               biometricData.getValue() != null;
    }

    private void clearData() {
        nationality.setValue(null);
        gender.setValue(null);
        height.setValue(null);
        biometricData.setValue(null);
    }

    public LiveData<List<Interview>> getAllInterviews() {
        return repository.getAllInterviews();
    }

    public LiveData<List<Interview>> getInterviewsByNationality(String nationality) {
        return repository.getInterviewsByNationality(nationality);
    }

    public LiveData<Double> getAverageInterviewDuration(String nationality) {
        return repository.getAverageInterviewDuration(nationality);
    }

    public LiveData<Boolean> isProcessing() {
        return isProcessing;
    }
}
