package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText display;
    private String input = "";
    private String operation = "";
    private double firstNumber = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);
    }

    public void onNumberClick(View view) {
        Button button = (Button) view;
        input += button.getText().toString();
        display.setText(input);
    }

    public void onOperationClick(View view) {
        Button button = (Button) view;
        if (!input.isEmpty()) {
            firstNumber = Double.parseDouble(input);
            operation = button.getText().toString();
            input = "";
        }
    }

    public void onEqualsClick(View view) {
        if (!input.isEmpty() && !operation.isEmpty()) {
            double secondNumber = Double.parseDouble(input);
            double result = 0;

            switch (operation) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;
                case "-":
                    result = firstNumber - secondNumber;
                    break;
                case "*":
                    result = firstNumber * secondNumber;
                    break;
                case "/":
                    if (secondNumber != 0) {
                        result = firstNumber / secondNumber;
                    }
                    break;
            }

            input = String.valueOf(result);
            display.setText(input);
            operation = "";
        }
    }

    public void onClearClick(View view) {
        input = "";
        operation = "";
        firstNumber = 0;
        display.setText("");
    }
}
