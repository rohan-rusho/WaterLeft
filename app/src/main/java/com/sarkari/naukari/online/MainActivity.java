package com.sarkari.naukari.online;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextBottleSize, editTextConsumed;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textWaterLeftResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextBottleSize = findViewById(R.id.editTextBottleSize);
        editTextConsumed = findViewById(R.id.editTextConsumed);
        btnCalculate = findViewById(R.id.btnCalculateWaterLeft);
        btnCopy = findViewById(R.id.btnCopyWaterLeft);
        btnShare = findViewById(R.id.btnShareWaterLeft);
        btnReset = findViewById(R.id.btnResetWaterLeft);
        resultCard = findViewById(R.id.resultCardWaterLeft);
        textWaterLeftResult = findViewById(R.id.textWaterLeftResult);

        resultCard.setVisibility(View.VISIBLE);
        textWaterLeftResult.setText("Remaining water will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateWaterLeft();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateWaterLeft() {
        String bottleSizeStr = editTextBottleSize.getText().toString().trim();
        String consumedStr = editTextConsumed.getText().toString().trim();

        if (bottleSizeStr.isEmpty() || consumedStr.isEmpty()) {
            Toast.makeText(this, "Enter bottle size and consumed amount.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int bottleSize = Integer.parseInt(bottleSizeStr);
            int consumed = Integer.parseInt(consumedStr);

            if (bottleSize <= 0 || consumed < 0) {
                resultText = "Bottle size must be positive and consumed non-negative.";
            } else if (consumed > bottleSize) {
                resultText = "Consumed amount exceeds bottle size!";
            } else {
                int left = bottleSize - consumed;
                resultText = "Remaining water: " + left + " ml" +
                        "\nBottle size: " + bottleSize + " ml" +
                        "\nConsumed: " + consumed + " ml";
            }
            textWaterLeftResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("WaterLeft Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextBottleSize.setText("");
        editTextConsumed.setText("");
        resultText = "";
        textWaterLeftResult.setText("Remaining water will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}