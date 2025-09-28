package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_second);
        TextView tv1 = findViewById(R.id.tv1);
        Button back  = findViewById(R.id.back);

        android.content.Intent gi = getIntent();
        int x = gi.getIntExtra("n", -1);

        tv1.setText("The last result is: " + x);

        back.setOnClickListener(new View.OnClickListener() {

            @Override public void onClick(View v) { finish(); }
        });
    }
}