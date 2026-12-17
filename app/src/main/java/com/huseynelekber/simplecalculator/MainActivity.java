package com.huseynelekber.simplecalculator;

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
   EditText number1;
   EditText number2;
   TextView results;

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

        number1 = findViewById(R.id.number1);
        number2 = findViewById(R.id.number2);
        results = findViewById(R.id.Results);


    }
        public void Plus(View view) {
           if (number1.getText().toString().matches("")||number2.getText().toString().matches("")){
               results.setText("Zəhmət olmasa rəqəm yazın!");
           }
          else { int numberOne = Integer.parseInt(number1.getText().toString());
               int numberTwo = Integer.parseInt(number2.getText().toString());
               int result = numberOne + numberTwo;
               results.setText(String.valueOf(result));}
        }
        public void Minus(View view) {
            if (number1.getText().toString().matches("") || number2.getText().toString().matches("")) {
                results.setText("Zəhmət olmasa rəqəm yazın!");
            } else {
                int numberOne = Integer.parseInt(number1.getText().toString());
                int numberTwo = Integer.parseInt(number2.getText().toString());
                int result = numberOne - numberTwo;
                results.setText(String.valueOf(result));
            }
        }
            public void Vurma (View view){
                if (number1.getText().toString().matches("") || number2.getText().toString().matches("")) {
                    results.setText("Zəhmət olmasa rəqəm yazın!");
                } else {
                    int numberOne = Integer.parseInt(number1.getText().toString());
                    int numberTwo = Integer.parseInt(number2.getText().toString());
                    int result = numberOne * numberTwo;
                    results.setText(String.valueOf(result));
                }

            }
            public void Bolme (View view){
                if (number1.getText().toString().matches("") || number2.getText().toString().matches("")) {
                    results.setText("Zəhmət olmasa rəqəm yazın!");}
                    else if (number2.getText().toString().matches("0")){
                        results.setText("0-a bölə bilməzsənş");
                } else {
                    int numberOne = Integer.parseInt(number1.getText().toString());
                    int numberTwo = Integer.parseInt(number2.getText().toString());
                    int result = numberOne / numberTwo;
                    results.setText(String.valueOf(result));
                }
            }
        }

