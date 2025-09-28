package com.example.calculator;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.content.Intent;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.calculator.R;

public class MainActivity extends AppCompatActivity {
    EditText et;
    Button add;
    Button sub;
    Button mul;
    Button div;
    Button ac;
    Button equ;
    int lastResult = 0;






    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        et = findViewById(R.id.et);
        add = findViewById(R.id.add);
        sub = findViewById(R.id.sub);
        mul = findViewById(R.id.mul);
        div = findViewById(R.id.div);
        ac = findViewById(R.id.ac);
        equ = findViewById(R.id.equ);
        Button crd = findViewById(R.id.crd);


        ac.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                et.setText("");
            }
        });

        add.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String answer = et.getText().toString();
                et.setText(answer + "+");
            }
        });

        sub.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String answer = et.getText().toString();
                et.setText(answer + "-");
            }
        });

        mul.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String answer = et.getText().toString();
                et.setText(answer + "*");
            }
        });

        div.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String answer = et.getText().toString();
                et.setText(answer + "/");
            }
        });
        equ.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String answer = et.getText().toString();

                if (answer.contains("+")) {
                    int index = answer.indexOf("+");
                    int num1 = Integer.parseInt(answer.substring(0, index));
                    int num2 = Integer.parseInt(answer.substring(index + 1));
                    int result = num1 + num2;
                    et.setText(String.valueOf(result));
                    lastResult = result;


                } else if (answer.contains("-")) {
                    int index = answer.indexOf("-");
                    int num1 = Integer.parseInt(answer.substring(0, index));
                    int num2 = Integer.parseInt(answer.substring(index + 1));
                    int result = num1 - num2;
                    et.setText(String.valueOf(result));
                    lastResult = result;


                } else if (answer.contains("*")) {
                    int index = answer.indexOf("*");
                    int num1 = Integer.parseInt(answer.substring(0, index));
                    int num2 = Integer.parseInt(answer.substring(index + 1));
                    int result = num1 * num2;
                    et.setText(String.valueOf(result));
                    lastResult = result;


                } else if (answer.contains("/")) {
                    int index = answer.indexOf("/");
                    int num1 = Integer.parseInt(answer.substring(0, index));
                    int num2 = Integer.parseInt(answer.substring(index + 1));
                    if (num2 != 0) {
                        int result = num1 / num2;
                        et.setText(String.valueOf(result));
                        lastResult = result;
                    } else {
                        et.setText("Error");
                    }
                }
                crd.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent si = new Intent(MainActivity.this, SecondActivity.class);
                        si.putExtra("n", lastResult);
                        startActivity(si);
                    }
                });

            }
        });



    }
}


