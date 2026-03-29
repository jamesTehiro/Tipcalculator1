package com.example.tipcalculator;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editBill, editTip;
    Button btnCalculate;
    TextView txtTipResult, txtTotalResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Bind views
        editBill = findViewById(R.id.editBill);
        editTip = findViewById(R.id.editTip);
        btnCalculate = findViewById(R.id.btnCalculate);
        txtTipResult = findViewById(R.id.txtTipResult);
        txtTotalResult = findViewById(R.id.txtTotalResult);

        btnCalculate.setOnClickListener(v -> calculateTip());
    }

    private void calculateTip() {
        String billStr = editBill.getText().toString();
        String tipStr = editTip.getText().toString();

        if (TextUtils.isEmpty(billStr) || TextUtils.isEmpty(tipStr)) {
            txtTipResult.setText("Enter values");
            txtTotalResult.setText("");
            return;
        }

        double bill = Double.parseDouble(billStr);
        double tipPercent = Double.parseDouble(tipStr);

        double tipAmount = bill * (tipPercent / 100);
        double total = bill + tipAmount;

        txtTipResult.setText("Tip: ₱" + String.format("%.2f", tipAmount));
        txtTotalResult.setText("Total: ₱" + String.format("%.2f", total));
    }
}