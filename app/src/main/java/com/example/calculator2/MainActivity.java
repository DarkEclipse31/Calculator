package com.example.calculator2;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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
    }

    public void Add (View view){
        EditText box1 = (EditText)findViewById(R.id.editTextNumber);
        EditText box2 = (EditText)findViewById(R.id.editTextNumber2);
        EditText box3 = (EditText)findViewById(R.id.editTextNumber3);

        int num1 = Integer.parseInt(box1.getText().toString());
        int num2 = Integer.parseInt(box2.getText().toString());

        int result = num1 + num2;

        box3.setText("Total: " + result);

    }

    public void Subtract (View view){
        EditText box1 = (EditText)findViewById(R.id.editTextNumber);
        EditText box2 = (EditText)findViewById(R.id.editTextNumber2);
        EditText box3 = (EditText)findViewById(R.id.editTextNumber3);

        int num1 = Integer.parseInt(box1.getText().toString());
        int num2 = Integer.parseInt(box2.getText().toString());

        int result = num1 - num2;

        box3.setText("Total: " + result);

    }

    public void Multiply (View view){
        EditText box1 = (EditText)findViewById(R.id.editTextNumber);
        EditText box2 = (EditText)findViewById(R.id.editTextNumber2);
        EditText box3 = (EditText)findViewById(R.id.editTextNumber3);

        int num1 = Integer.parseInt(box1.getText().toString());
        int num2 = Integer.parseInt(box2.getText().toString());

        int result = num1 * num2;

        box3.setText("Total: " + result);

    }

    public void Divide (View view){
        EditText box1 = (EditText)findViewById(R.id.editTextNumber);
        EditText box2 = (EditText)findViewById(R.id.editTextNumber2);
        EditText box3 = (EditText)findViewById(R.id.editTextNumber3);

        int num1 = Integer.parseInt(box1.getText().toString());
        int num2 = Integer.parseInt(box2.getText().toString());

        int result = num1 / num2;

        box3.setText("Total: " + result);

    }
}