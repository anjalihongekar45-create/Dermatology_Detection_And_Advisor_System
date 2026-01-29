package com.example.derm;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SuggestionsActivity extends AppCompatActivity {

    private Map<String, String> symptomSuggestions = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_suggestions);

        TextView tvSuggestions = findViewById(R.id.tvSuggestions);

        // Define suggestions based on keywords
        symptomSuggestions.put("abdominal", "Consult with: GASTROENTEROLOGIST");
        symptomSuggestions.put("bad breath", "Consult with: DENTIST");
        symptomSuggestions.put("canker", "Consult with: DENTIST");
        symptomSuggestions.put("depression", "Consult with: PSYCHIATRIST");
        symptomSuggestions.put("skin", "Consult with: DERMATOLOGIST");
        symptomSuggestions.put("seizure", "Consult with: NEUROLOGIST");
        symptomSuggestions.put("chest pain", "Consult with: cardiologists");
        symptomSuggestions.put("changes in sleeping", "Consult with: NEUROLOGIST");
        symptomSuggestions.put("chest Tiredness", "Consult with: pulmonologist(lung spe");
        symptomSuggestions.put("Burning", "Consult with: podiatrist ");




        List<String> selectedSymptoms = getIntent().getStringArrayListExtra("selectedSymptoms");
        StringBuilder suggestions = new StringBuilder("Suggestions:\n\n");

        if (selectedSymptoms == null || selectedSymptoms.isEmpty()) {
            Toast.makeText(this, "No symptoms received", Toast.LENGTH_SHORT).show();
            Log.d("SuggestionsActivity", "No symptoms received");
            tvSuggestions.setText("No symptoms selected.");
            return;
        }

        for (String symptom : selectedSymptoms) {
            Log.d("SYMPTOM", "Received: " + symptom);
            for (Map.Entry<String, String> entry : symptomSuggestions.entrySet()) {
                if (symptom.toLowerCase().contains(entry.getKey().toLowerCase())) {
                    suggestions.append(symptom).append(" - ").append(entry.getValue()).append("\n\n");
                }
            }
        }

        if (suggestions.toString().equals("Suggestions:\n\n")) {
            suggestions.append("No matching suggestions found.");
        }

        tvSuggestions.setText(suggestions.toString());
    }
}
