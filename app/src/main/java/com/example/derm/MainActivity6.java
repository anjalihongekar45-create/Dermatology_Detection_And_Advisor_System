package com.example.derm;


import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import android.widget.AdapterView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity6 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main6);

        ListView skinDiseasesListView = findViewById(R.id.skinDiseasesListView);

        // List of skin diseases
        String[] skinDiseases = new String[] {
                "Acne",
                "Eczema",
                "Psoriasis",
                "Sunburn",
                "Rashes"
        };

        // Image resources for the diseases (you will need to add images to the drawable folder)
        int[] diseaseImages = {
                R.drawable.acne_image,
                R.drawable.eczema_image,
                R.drawable.psoriasis_image,
                R.drawable.sunburn_image,
                R.drawable.rash_image
        };

        // Adapter to bind list data with images
        CustomAdapter adapter = new CustomAdapter(this, skinDiseases, diseaseImages);
        skinDiseasesListView.setAdapter(adapter);

        skinDiseasesListView.setOnItemClickListener((parent, view, position, id) -> {
            // Pass the selected condition and image to the next activity
            String selectedCondition = skinDiseases[position];
            int selectedImage = diseaseImages[position];

            Intent intent = new Intent(MainActivity6.this, RemedyDetailActivity.class);
            intent.putExtra("condition", selectedCondition);
            intent.putExtra("image", selectedImage);
            startActivity(intent);
        });
    }
}