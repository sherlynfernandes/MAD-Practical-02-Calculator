package com.example.practical2_c062;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText Textbox1, Textbox2;
    Button button1, button2, button3, button4, button5, button6;

    ArrayList<String> history = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Linking XML components with Java
        Textbox1 = findViewById(R.id.Textbox1);
        Textbox2 = findViewById(R.id.Textbox2);

        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);
        button5 = findViewById(R.id.button5);
        button6 = findViewById(R.id.button6);

        // Addition
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                calculate('+');
            }
        });

        // Subtraction
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                calculate('-');
            }
        });

        // Multiplication
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                calculate('*');
            }
        });

        // Division
        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                calculate('/');
            }
        });

        // Display History
        button5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (history.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "No History Available",
                            Toast.LENGTH_SHORT).show();
                } else {
                    String data = "";

                    for (String h : history) {
                        data = data + h + "\n";
                    }

                    Toast.makeText(MainActivity.this,
                            data,
                            Toast.LENGTH_LONG).show();
                }
            }
        });

        // Clear History
        button6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                history.clear();

                Toast.makeText(MainActivity.this,
                        "History Cleared",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Calculation Method
    public void calculate(char operator) {

        String s1 = Textbox1.getText().toString();
        String s2 = Textbox2.getText().toString();

        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Enter Both Numbers",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        double num1 = Double.parseDouble(s1);
        double num2 = Double.parseDouble(s2);

        double result = 0;

        switch (operator) {

            case '+':
                result = num1 + num2;
                break;

            case '-':
                result = num1 - num2;
                break;

            case '*':
                result = num1 * num2;
                break;

            case '/':
                if (num2 == 0) {
                    Toast.makeText(this, "Cannot Divide by Zero",
                            Toast.LENGTH_SHORT).show();
                    return;
                }
                result = num1 / num2;
                break;
        }

        String answer = num1 + " " + operator + " " + num2
                + " = " + result;

        history.add(answer);

        Toast.makeText(this, "Result: " + result,
                Toast.LENGTH_SHORT).show();
    }
}