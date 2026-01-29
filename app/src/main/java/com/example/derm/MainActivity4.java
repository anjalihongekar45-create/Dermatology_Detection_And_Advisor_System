package com.example.derm;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity4 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main4);

        ListView firstAidListView = findViewById(R.id.firstAidListView);

        // List of first aid conditions

        String[] items = getResources().getStringArray(R.array.first_aid_items);


        // ArrayAdapter to display the list
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items);
        firstAidListView.setAdapter(adapter);

        // Set an item click listener to show the first aid details
        firstAidListView.setOnItemClickListener((parent, view, position, id) -> {
            // Pass the selected condition to the next activity
            String selectedCondition = items[position];
            Intent intent = new Intent(MainActivity4.this, FirstAidDetailActivity.class);
            intent.putExtra("condition", selectedCondition);
            startActivity(intent);
        });
    }
}