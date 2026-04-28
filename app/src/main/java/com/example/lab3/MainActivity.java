package com.example.lab3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView display;

    double previousResult = 0;
    String currentOperator = "";
    boolean isNewInput = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);
    }


    public void onDigitClick(View view) {
        Button btn = (Button) view;
        String digit = btn.getText().toString();

        if (isNewInput) {
            display.setText(digit);
            isNewInput = false;
        } else {
            display.append(digit);
        }
    }


    public void onOperatorClick(View view) {
        Button btn = (Button) view;
        String operator = btn.getText().toString();

        calculateResult();
        currentOperator = operator;
        isNewInput = true;
    }


    public void onEqualsClick(View view) {
        calculateResult();
        currentOperator = "";
        isNewInput = true;
    }


    public void onClearClick(View view) {
        display.setText("0");
        previousResult = 0;
        currentOperator = "";
        isNewInput = true;
    }


    public void onPowerClick(View view) {
        calculateResult();
        currentOperator = "^";
        isNewInput = true;
    }


    private void calculateResult() {
        double input = Double.parseDouble(display.getText().toString());

        if (currentOperator.isEmpty()) {
            previousResult = input;
        } else {
            switch (currentOperator) {
                case "+":
                    previousResult += input;
                    break;
                case "-":
                    previousResult -= input;
                    break;
                case "*":
                    previousResult *= input;
                    break;
                case "/":
                    if (input == 0) {
                        display.setText("Error");
                        previousResult = 0;
                        currentOperator = "";
                        isNewInput = true;
                        return;
                    }
                    previousResult /= input;
                    break;
                case "^":
                    previousResult = Math.pow(previousResult, input);
                    break;
            }
        }

        updateDisplay(previousResult);
    }

    private void updateDisplay(double value) {
        if (value == (int) value) {
            display.setText(String.valueOf((int) value));
        } else {
            display.setText(String.valueOf(value));
        }
    }
}