package com.example.ex11101;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    EditText etStart, etStep;
    RadioGroup rgBase;
    RadioButton rbDec, rbBin, rbHex;
    Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etStart = (EditText) findViewById(R.id.etStart);
        etStep = (EditText) findViewById(R.id.etStep);
        rgBase = (RadioGroup) findViewById(R.id.rgBase);
        rbDec = (RadioButton) findViewById(R.id.rbDec);
        rbBin = (RadioButton) findViewById(R.id.rbBin);
        rbHex = (RadioButton) findViewById(R.id.rbHex);
        btnNext = (Button) findViewById(R.id.btnNext);

        btnNext.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        String s1 = etStart.getText().toString();
        String s2 = etStep.getText().toString();

        if (s1.isEmpty() || s2.isEmpty() || s1.equals("-") || s2.equals("-")) {
            Toast.makeText(this, "Please enter valid integers in both fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int num1 = Integer.parseInt(s1);
        int num2 = Integer.parseInt(s2);

        if (num2 == 0) {
            Toast.makeText(this, "Step size cannot be 0", Toast.LENGTH_SHORT).show();
            return;
        }

        int id = rgBase.getCheckedRadioButtonId();
        if (id == -1) {
            Toast.makeText(this, "Please select a number base", Toast.LENGTH_SHORT).show();
            return;
        }

        int base = 10;
        if (id == R.id.rbBin) {
            base = 2;
        } else if (id == R.id.rbHex) {
            base = 16;
        }

        Intent si = new Intent(this, ResultActivity.class);
        si.putExtra("start", num1);
        si.putExtra("step", num2);
        si.putExtra("base", base);
        startActivity(si);
    }
}