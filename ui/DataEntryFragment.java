package com.example.trabajoenclase.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.trabajoenclase.R;
import com.example.trabajoenclase.viewmodel.InterviewViewModel;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Arrays;
import java.util.List;

public class DataEntryFragment extends Fragment {
    private InterviewViewModel viewModel;
    private AutoCompleteTextView nationalityInput;
    private AutoCompleteTextView genderInput;
    private TextInputEditText heightInput;

    private static final List<String> EXCLUDED_NATIONALITIES = Arrays.asList("USA", "Guatemala");
    private static final List<String> GENDERS = Arrays.asList("Masculino", "Femenino", "Otro");

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(InterviewViewModel.class);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_data_entry, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        nationalityInput = view.findViewById(R.id.nationalityInput);
        genderInput = view.findViewById(R.id.genderInput);
        heightInput = view.findViewById(R.id.heightInput);

        setupNationalityDropdown();
        setupGenderDropdown();
        setupSubmitButton(view);
    }

    private void setupNationalityDropdown() {
        // Lista de países (podrías cargarla desde un recurso)
        List<String> countries = Arrays.asList("México", "Colombia", "Perú", "Argentina", "Chile",
            "Brasil", "Ecuador", "Venezuela", "Bolivia", "Paraguay", "Uruguay");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            countries
        );
        nationalityInput.setAdapter(adapter);
    }

    private void setupGenderDropdown() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            GENDERS
        );
        genderInput.setAdapter(adapter);
    }

    private void setupSubmitButton(View view) {
        view.findViewById(R.id.submitButton).setOnClickListener(v -> validateAndSubmitData());
    }

    private void validateAndSubmitData() {
        String nationality = nationalityInput.getText().toString();
        String gender = genderInput.getText().toString();
        String heightStr = heightInput.getText().toString();

        if (nationality.isEmpty() || gender.isEmpty() || heightStr.isEmpty()) {
            showError("Todos los campos son obligatorios");
            return;
        }

        if (EXCLUDED_NATIONALITIES.contains(nationality)) {
            showError("No se permiten entrevistas para la nacionalidad seleccionada");
            return;
        }

        try {
            int height = Integer.parseInt(heightStr);
            if (height < 50 || height > 250) {
                showError("La altura debe estar entre 50 y 250 cm");
                return;
            }

            // Si todo es válido, guardamos los datos en el ViewModel
            viewModel.setPersonalData(nationality, gender, height);
            // Notificamos al usuario
            Toast.makeText(requireContext(), "Datos guardados correctamente", Toast.LENGTH_SHORT).show();

        } catch (NumberFormatException e) {
            showError("Altura inválida");
        }
    }

    private void showError(String message) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
    }
}
