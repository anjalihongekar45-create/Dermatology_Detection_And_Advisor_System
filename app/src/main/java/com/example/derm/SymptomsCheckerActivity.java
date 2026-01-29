package com.example.derm;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class SymptomsCheckerActivity extends AppCompatActivity {

    private List<String> selectedSymptoms = new ArrayList<>();
    private String[] symptomsList = {
            "Abdominal Pain", "Alzheimer/ Parkinson/ Seizure Epilepsy",
            "Bad breath", "Blurred or double vision", "Burning",
            "Canker or Cold sore", "Changes in sleeping",
            "Chest Pain", "Chest Tiredness"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_symptoms_checker);

        LinearLayout symptomsContainer = findViewById(R.id.symptomsContainer);
        Button btnGetSuggestions = findViewById(R.id.btnGetSuggestions);

        for (String symptom : symptomsList) {
            CheckBox checkBox = new CheckBox(this);
            checkBox.setText(symptom);
            checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) {
                    selectedSymptoms.add(symptom);
                } else {
                    selectedSymptoms.remove(symptom);
                }
            });
            symptomsContainer.addView(checkBox);
        }

        btnGetSuggestions.setOnClickListener(view -> {
            Intent intent = new Intent(getBaseContext(),SuggestionsActivity.class);
            intent.putStringArrayListExtra("selectedSymptoms", new ArrayList<>(selectedSymptoms));
            startActivity(intent);
        });
    }
}

