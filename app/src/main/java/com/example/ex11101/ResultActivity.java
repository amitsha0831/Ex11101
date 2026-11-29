package com.example.ex11101;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity implements AdapterView.OnItemClickListener, View.OnClickListener {

    TextView tV;
    ListView lV;
    Button btnBack;

    int[] nums = new int[20];
    String[] arr = new String[20];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tV = (TextView) findViewById(R.id.tV);
        lV = (ListView) findViewById(R.id.lV);
        btnBack = (Button) findViewById(R.id.btnBack);

        Intent gi = getIntent();
        int start = gi.getIntExtra("start", 0);
        int step = gi.getIntExtra("step", 1);
        int base = gi.getIntExtra("base", 10);

        for (int i = 0; i < 20; i++) {
            nums[i] = start + (i * step);

            if (base == 2) {
                arr[i] = toBase(nums[i], 2);
            } else if (base == 16) {
                arr[i] = toBase(nums[i], 16);
            } else {
                arr[i] = "" + nums[i];
            }
        }

        lV.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        lV.setOnItemClickListener(this);
        btnBack.setOnClickListener(this);

        ArrayAdapter<String> adp = new ArrayAdapter<String>(this,
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item, arr);
        lV.setAdapter(adp);
    }

    public String toBase(int num, int base) {
        if (num == 0) {
            return "0";
        }
        boolean neg = false;
        if (num < 0) {
            neg = true;
            num = -num;
        }

        String chars = "0123456789ABCDEF";
        String res = "";
        while (num > 0) {
            int rem = num % base;
            res = chars.charAt(rem) + res;
            num = num / base;
        }

        if (neg) {
            res = "-" + res;
        }
        return res;
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onItemClick(AdapterView<?> adapterView, View view, int pos, long rowid) {
        int n = nums[pos];

        String bin = toBase(n, 2);
        String hex = toBase(n, 16);

        String type;
        if (n % 2 == 0) {
            type = "Even";
        } else {
            type = "Odd";
        }

        int count = 0;
        for (int i = 0; i < bin.length(); i++) {
            if (bin.charAt(i) == '1') {
                count++;
            }
        }

        tV.setText("DEC: " + n + "\n" +
                "BIN: " + bin + "\n" +
                "HEX: " + hex + "\n" +
                "Type: " + type + "\n" +
                "1s count: " + count);
    }

    @Override
    public void onClick(View view) {
        finish();
    }
}