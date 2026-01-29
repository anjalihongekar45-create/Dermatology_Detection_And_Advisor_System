package com.example.derm;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;

public class DiseaseDetailActivity extends AppCompatActivity {
    private TextView txtDiseaseName, txtDescription, txtSymptoms, txtTreatment;
    private Button btnBack, btnGeneratePdf;

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_disease_detail);

        // Initialize UI elements
        txtDiseaseName = findViewById(R.id.txtDiseaseName);
        txtDescription = findViewById(R.id.txtDescription);
        txtSymptoms = findViewById(R.id.txtSymptoms);
        txtTreatment = findViewById(R.id.txtTreatment);
        btnBack = findViewById(R.id.btnBack);
        btnGeneratePdf = findViewById(R.id.btnGeneratePdf);

        // Get the predicted disease name from the Intent
        String predictedDisease = getIntent().getStringExtra("disease_name");

        // Load disease data
        Map<String, Disease> diseaseData = DiseaseData.loadDiseaseData(this);

        // Display the disease details
        if (diseaseData != null && diseaseData.containsKey(predictedDisease)) {
            Disease disease = diseaseData.get(predictedDisease);
            txtDiseaseName.setText(predictedDisease);
            txtDescription.setText("Description: " + disease.getDescription());
            txtSymptoms.setText("Symptoms: " + String.join(", ", disease.getSymptoms()));
            txtTreatment.setText("Treatment: " + String.join(", ", disease.getTreatment()));
        } else {
            Toast.makeText(this, "No details found for " + predictedDisease, Toast.LENGTH_SHORT).show();
        }

        // Set up back button
        btnBack.setOnClickListener(v -> finish());

        // Set up Generate PDF button
        btnGeneratePdf.setOnClickListener(v -> generatePdf(predictedDisease));
    }
    private static final int CREATE_FILE_REQUEST_CODE = 102;

    private void generatePdf(String diseaseName) {
        Intent intent = new Intent(Intent.ACTION_CREATE_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("application/pdf");
        intent.putExtra(Intent.EXTRA_TITLE, diseaseName + "_details.pdf");
        startActivityForResult(intent, CREATE_FILE_REQUEST_CODE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == CREATE_FILE_REQUEST_CODE && resultCode == RESULT_OK) {
            if (data != null && data.getData() != null) {
                Uri uri = data.getData();
                savePdf(uri);
            }
        }
    }

    private void savePdf(Uri uri) {
        android.graphics.pdf.PdfDocument document = new android.graphics.pdf.PdfDocument();

        android.graphics.pdf.PdfDocument.PageInfo pageInfo = new android.graphics.pdf.PdfDocument.PageInfo.Builder(595, 842, 1).create();
        android.graphics.pdf.PdfDocument.Page page = document.startPage(pageInfo);

        Canvas canvas = page.getCanvas();
        Paint paint = new Paint();
        paint.setColor(Color.BLACK);
        paint.setTextSize(16);

        // Write details to PDF
        canvas.drawText("Disease Name: " + txtDiseaseName.getText().toString(), 40, 40, paint);
        canvas.drawText(txtDescription.getText().toString(), 40, 80, paint);
        canvas.drawText(txtSymptoms.getText().toString(), 40, 120, paint);
        canvas.drawText(txtTreatment.getText().toString(), 40, 160, paint);

        document.finishPage(page);

        try {
            // Save PDF to user-selected path
            OutputStream outputStream = getContentResolver().openOutputStream(uri);
            if (outputStream != null) {
                document.writeTo(outputStream);
                outputStream.close();
                Toast.makeText(this, "PDF saved successfully", Toast.LENGTH_LONG).show();
            }
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Failed to save PDF", Toast.LENGTH_SHORT).show();
        } finally {
            document.close();
        }
    }

}
