package com.example.derm;

import android.content.Context;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Map;

public class DiseaseData {
    private static final String TAG = "DiseaseData";

    public static Map<String, Disease> loadDiseaseData(Context context) {
        try {
            // Open the diseases.json file from the assets folder
            Reader reader = new InputStreamReader(context.getAssets().open("diseases.json"));
            // Parse the JSON into a map of disease names and their corresponding data
            Gson gson = new Gson();
            return gson.fromJson(reader, new TypeToken<Map<String, Disease>>() {}.getType());
        } catch (Exception e) {
            Log.e(TAG, "Error loading disease data", e);
            return null;
        }
    }
}

