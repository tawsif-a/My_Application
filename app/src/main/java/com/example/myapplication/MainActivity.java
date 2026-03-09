package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText inputFirstNum;

    private EditText inputSecondNum;

    private TextView outputResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        inputFirstNum = findViewById(R.id.textFirstNum);

        inputSecondNum = findViewById(R.id.textSecondNum);

        outputResult = findViewById(R.id.textResult);

    }

    public void add(View view) {
        // 1. Get the strings from the EditTexts
        String firstStr = inputFirstNum.getText().toString();
        String secondStr = inputSecondNum.getText().toString();

        // 2. Convert strings to integers using Integer.parseInt()
        int num1 = Integer.parseInt(firstStr);
        int num2 = Integer.parseInt(secondStr);

        // 3. Calculate the result
        int result = num1 + num2;

        // 4. Convert the result back to a String and set it to the TextView
        outputResult.setText(String.valueOf(result));
    }

    public void subtract(View view) {
        // 1. Get the strings from the EditTexts
        String firstStr = inputFirstNum.getText().toString();
        String secondStr = inputSecondNum.getText().toString();

        // 2. Convert strings to integers using Integer.parseInt()
        int num1 = Integer.parseInt(firstStr);
        int num2 = Integer.parseInt(secondStr);

        // 3. Calculate the result
        int result = num1 - num2;

        // 4. Convert the result back to a String and set it to the TextView
        outputResult.setText(String.valueOf(result));
    }

    public void multiply(View view) {
        // 1. Get the strings from the EditTexts
        String firstStr = inputFirstNum.getText().toString();
        String secondStr = inputSecondNum.getText().toString();

        // 2. Convert strings to integers using Integer.parseInt()
        int num1 = Integer.parseInt(firstStr);
        int num2 = Integer.parseInt(secondStr);

        // 3. Calculate the result
        int result = num1 * num2;

        // 4. Convert the result back to a String and set it to the TextView
        outputResult.setText(String.valueOf(result));
    }

    public void divide(View view) {
        // 1. Get the strings from the EditTexts
        String firstStr = inputFirstNum.getText().toString();
        String secondStr = inputSecondNum.getText().toString();

        // 2. Convert strings to integers using Integer.parseInt()
        int num1 = Integer.parseInt(firstStr);
        int num2 = Integer.parseInt(secondStr);

        if (num2 == 0) {
            outputResult.setText("Cannot divide by zero");
            return;
        }

        // 3. Calculate the result
        int result = num1 / num2;

        // 4. Convert the result back to a String and set it to the TextView
        outputResult.setText(String.valueOf(result));
    }

}