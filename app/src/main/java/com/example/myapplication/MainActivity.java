package com.example.myapplication;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText buyPrice, sellPrice;
    Button calculate;
    TextView displayProfit;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        buyPrice=findViewById(R.id.buyP);
        sellPrice=findViewById(R.id.sellP);
        calculate=findViewById(R.id.calculateButton);
        displayProfit=findViewById(R.id.profitDisplay);

        calculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                float buyP= Float.parseFloat(String.valueOf(buyPrice.getText().toString()));
                float sellP= Float.parseFloat(String.valueOf(sellPrice.getText().toString()));
                float profit= sellP-buyP;
                float profitParsent=profit/buyP*100;
                displayProfit.setText("Profit is : "+profit+"\nProfit % : "+profitParsent);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}