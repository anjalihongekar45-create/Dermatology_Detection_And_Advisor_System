package com.example.derm;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class FirstAidDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first_aid_detail);

        TextView detailTextView = findViewById(R.id.detailTextView);

        // Get the selected condition passed from the previous activity
        String condition = getIntent().getStringExtra("condition");

        // Provide first aid details based on the selected condition
        String firstAidDetails;
        firstAidDetails = getFirstAidDetails(condition);
        detailTextView.setText(firstAidDetails);
    }

    private String getFirstAidDetails(String condition) {
        switch (condition) {
            case "Burns":
                return "1. Cool the burn with cold water.\n2. Cover the burn with a sterile bandage.\n3. Seek medical attention if severe.";
            case "Cuts and Scrapes":
                return "1. Clean the wound with water.\n2. Apply antiseptic.\n3. Cover with a sterile bandage.";
            case "Rashes":
                return "1. Identify the cause of the rash.\n2. Use hydrocortisone cream.\n3. Keep the area clean and dry.";
            case "Insect Bites":
                return "1. Clean the area with soap and water.\n2. Apply anti-itch cream.\n3. Seek medical help if allergic reaction occurs.";
            case "Sunburn":
                return "1. Stay out of the sun.\n2. Apply aloe vera gel.\n3. Drink plenty of water.";
            default:
                return "No information available.";
        }
    }
}