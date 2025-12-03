package com.example.tp1progmobile;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    TextView tvNumber1, tvNumber2, tvResult;
    Button btnAdd, btnSubtract, btnMultiply, btnGenerate;
    int number1, number2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvNumber1 = findViewById(R.id.tvNumber1);
        tvNumber2 = findViewById(R.id.tvNumber2);
        tvResult = findViewById(R.id.tvResult);

        btnAdd = findViewById(R.id.btnAdd);
        btnSubtract = findViewById(R.id.btnSubtract);
        btnMultiply = findViewById(R.id.btnMultiply);
        btnGenerate = findViewById(R.id.btnGenerate);

        generateNumbers();

        btnAdd.setOnClickListener(v -> tvResult.setText("Résultat : " + (number1 + number2)));
        btnSubtract.setOnClickListener(v -> tvResult.setText("Résultat : " + (number1 - number2)));
        btnMultiply.setOnClickListener(v -> tvResult.setText("Résultat : " + (number1 * number2)));
        btnGenerate.setOnClickListener(v -> {
            generateNumbers();
            tvResult.setText("Résultat :");
        });
    }

    private void generateNumbers() {
        Random random = new Random();
        number1 = 111 + random.nextInt(889); // 111 à 999
        number2 = 111 + random.nextInt(889); // 111 à 999
        tvNumber1.setText(String.valueOf(number1));
        tvNumber2.setText(String.valueOf(number2));
    }
}
