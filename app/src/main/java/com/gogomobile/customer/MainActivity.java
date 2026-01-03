package com.gogomobile.customer;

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
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextPower, editTextVoltage;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextPower = findViewById(R.id.editTextPower);
        editTextVoltage = findViewById(R.id.editTextVoltage);
        btnCalculate = findViewById(R.id.btnCalculateCurrent);
        btnCopy = findViewById(R.id.btnCopyCurrent);
        btnShare = findViewById(R.id.btnShareCurrent);
        btnReset = findViewById(R.id.btnResetCurrent);
        resultCard = findViewById(R.id.resultCardPowerVoltageX);
        textResult = findViewById(R.id.textCurrentResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(v -> calculateCurrent());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateCurrent() {
        String powerStr = editTextPower.getText().toString().trim();
        String voltageStr = editTextVoltage.getText().toString().trim();

        if (powerStr.isEmpty() || voltageStr.isEmpty()) {
            Toast.makeText(this, "Enter power and voltage.", Toast.LENGTH_SHORT).show();
            return;
        }

        double power, voltage;
        try {
            power = Double.parseDouble(powerStr.replaceAll("[^0-9.\\-]", ""));
            voltage = Double.parseDouble(voltageStr.replaceAll("[^0-9.\\-]", ""));
        } catch (Exception e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (voltage == 0) {
            Toast.makeText(this, "Voltage cannot be zero.", Toast.LENGTH_SHORT).show();
            return;
        }

        double current = power / voltage;
        DecimalFormat df = new DecimalFormat("#.######");
        resultText = "Current = " + df.format(current) + " Ampere";
        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("PowerVoltageX Result", resultText);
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
        editTextPower.setText("");
        editTextVoltage.setText("");
        resultText = "";
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}