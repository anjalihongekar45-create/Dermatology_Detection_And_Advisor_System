package com.example.derm;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RemedyDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_remedy_detail);

        ImageView remedyImage = findViewById(R.id.remedyImage);
        TextView remedyDetails = findViewById(R.id.remedyDetails);

        // Get the data passed from the MainActivity
        String condition = getIntent().getStringExtra("condition");
        int imageResId = getIntent().getIntExtra("image", -1);

        // Set the image and remedy details based on the selected condition
        remedyImage.setImageResource(imageResId);
        remedyDetails.setText(getHomeRemedy(condition));
    }

    private String getHomeRemedy(String condition) {
        switch (condition) {
            case "Acne":
                return "1. Apply honey and cinnamon paste.\n2. Use aloe vera gel.\n3. Wash your face with mild soap.";
            case "Eczema":
                return "1. Use coconut oil.\n2. Apply oatmeal baths.\n3. Moisturize your skin with a fragrance-free lotion.";
            case "Psoriasis":
                return "1. Apply aloe vera gel.\n2. Use olive oil.\n3. Try turmeric paste.";
            case "Sunburn":
                return "1. Apply aloe vera gel.\n2. Use cool compresses.\n3. Drink plenty of water.";
            case "Rashes":
                return "1. Apply a mixture of baking soda and water.\n2. Use chamomile tea compresses.\n3. Apply coconut oil.";
            default:
                return "No remedy found.";
        }
    }
}
