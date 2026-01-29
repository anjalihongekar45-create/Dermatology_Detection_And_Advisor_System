package com.example.derm;


import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.squareup.picasso.Picasso;

import org.tensorflow.lite.Interpreter;
import org.tensorflow.lite.support.tensorbuffer.TensorBuffer;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.Random;

public class MainActivity3 extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;
    private static final int TAKE_PHOTO_REQUEST = 2;

    private ImageView imageView;
    private TextView txtResult;
    private Button btnChooseImage, btnTakePhoto, btnShowDetails, btnViewTip;
    private Interpreter tflite;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        // Initialize UI elements
        btnChooseImage = findViewById(R.id.btnChooseImage);
        btnTakePhoto = findViewById(R.id.btnTakePhoto);
        imageView = findViewById(R.id.imageView);
        txtResult = findViewById(R.id.txtResult);
        btnShowDetails = findViewById(R.id.btnShowDetails);
        btnViewTip = findViewById(R.id.btnViewTip);

        // Load the TensorFlow Lite model
        loadModel();

        // Set up click listener for image selection (gallery)
        btnChooseImage.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(intent, PICK_IMAGE_REQUEST);
        });

        // Set up click listener for photo capture (camera)
        btnTakePhoto.setOnClickListener(v -> {
            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivityForResult(intent, TAKE_PHOTO_REQUEST);
        });

        // Set up click listener for showing details
        btnShowDetails.setOnClickListener(v -> {
            String predictedDisease = txtResult.getText().toString().replace("Predicted Disease: ", "").trim();
            Intent intent = new Intent(getBaseContext(), DiseaseDetailActivity.class);
            intent.putExtra("disease_name", predictedDisease); // Pass the disease name to the next activity
            startActivity(intent);
        });

        // Set up the click listener for viewing a random tip
        String[] tipsArray = {
                "Drink plenty of water to stay hydrated.",
                "Use sunscreen to protect your skin from UV rays.",
                "Wash your face twice daily with a gentle cleanser.",
                "Moisturize your skin daily to prevent dryness.",
                "Eat a balanced diet rich in vitamins and antioxidants.",
                "Get at least 7–8 hours of sleep for healthy skin.",
                "Avoid touching your face to reduce acne.",
                "Exfoliate once or twice a week to remove dead skin cells."
        };

        btnViewTip.setOnClickListener(v -> {
            Random random = new Random();
            int tipIndex = random.nextInt(tipsArray.length);
            String selectedTip = tipsArray[tipIndex];

            // Show the tip in an AlertDialog
            new AlertDialog.Builder(this)
                    .setTitle("Daily Skin Care Tip")
                    .setMessage(selectedTip)
                    .setPositiveButton("OK", null)
                    .show();
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && data != null) {
            if (requestCode == PICK_IMAGE_REQUEST) {
                Uri imageUri = data.getData();
                Picasso.get().load(imageUri).into(imageView); // Display selected image
                try {
                    Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), imageUri);
                    predictSkinDisease(bitmap); // Run the prediction
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else if (requestCode == TAKE_PHOTO_REQUEST) {
                Bitmap bitmap = (Bitmap) data.getExtras().get("data");
                imageView.setImageBitmap(bitmap); // Display captured image
                predictSkinDisease(bitmap); // Run the prediction
            }
        }
    }

    private void loadModel() {
        try {
            tflite = new Interpreter(loadModelFile("skin_disease_model.tflite"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private ByteBuffer loadModelFile(String modelPath) throws IOException {
        FileInputStream inputStream = new FileInputStream(getAssets().openFd(modelPath).getFileDescriptor());
        FileChannel fileChannel = inputStream.getChannel();
        long startOffset = getAssets().openFd(modelPath).getStartOffset();
        long declaredLength = getAssets().openFd(modelPath).getDeclaredLength();
        return fileChannel.map(FileChannel.MapMode.READ_ONLY, startOffset, declaredLength);
    }

    private Bitmap preprocessImage(Bitmap bitmap) {
        return Bitmap.createScaledBitmap(bitmap, 224, 224, false);
    }

    private void predictSkinDisease(Bitmap bitmap) {
        Bitmap resizedBitmap = preprocessImage(bitmap);

        TensorBuffer inputBuffer = TensorBuffer.createFixedSize(new int[]{1, 224, 224, 3}, org.tensorflow.lite.DataType.FLOAT32);
        ByteBuffer byteBuffer = ByteBuffer.allocateDirect(4 * 224 * 224 * 3);
        byteBuffer.order(ByteOrder.nativeOrder());

        int[] intValues = new int[224 * 224];
        resizedBitmap.getPixels(intValues, 0, 224, 0, 0, 224, 224);

        for (int pixel : intValues) {
            byteBuffer.putFloat(((pixel >> 16) & 0xFF) / 255.0f); // Red
            byteBuffer.putFloat(((pixel >> 8) & 0xFF) / 255.0f);  // Green
            byteBuffer.putFloat((pixel & 0xFF) / 255.0f);         // Blue
        }

        inputBuffer.loadBuffer(byteBuffer);

        TensorBuffer outputBuffer = TensorBuffer.createFixedSize(new int[]{1, 23}, org.tensorflow.lite.DataType.FLOAT32);
        tflite.run(inputBuffer.getBuffer(), outputBuffer.getBuffer());

        float[] result = outputBuffer.getFloatArray();
        int predictedClass = getMaxIndex(result);
        String predictedDisease = getClassName(predictedClass);
        txtResult.setText("Predicted Disease: " + predictedDisease);

        btnShowDetails.setEnabled(true);
    }

    private int getMaxIndex(float[] result) {
        int maxIndex = 0;
        float maxVal = result[0];
        for (int i = 1; i < result.length; i++) {
            if (result[i] > maxVal) {
                maxVal = result[i];
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    private String getClassName(int classIndex) {
        String[] classes = {
                "Acne", "Atopic Dermatitis", "Basal Cell Carcinoma", "Contact Dermatitis", "Eczema",
                "Hives", "Impetigo", "Melanoma", "Psoriasis", "Ringworm",
                "Rosacea", "Shingles", "Squamous Cell Carcinoma", "Tinea", "Vitiligo",
                "Warts", "Alopecia", "Actinic Keratosis", "Candidiasis", "Lupus",
                "Lichen Planus", "Scabies", "Seborrheic Dermatitis"
        };
        return classes[classIndex];
    }
}

