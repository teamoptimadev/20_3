package com.example.a20_3;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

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

        EditText nameET=findViewById(R.id.nameET);
        EditText fatherET=findViewById(R.id.fatherET);
        RadioGroup rg=findViewById(R.id.radioGroup);
        AutoCompleteTextView autoET=findViewById(R.id.autoCompleteTextView);
        Button btn=findViewById(R.id.button);
        TextView tv=findViewById(R.id.res);

        String[] places={"Bengaluru","Hyderabad","Delhi","Pune","Chenni"};

        ArrayAdapter ad=new ArrayAdapter(MainActivity.this, android.R.layout.select_dialog_item,places);

        autoET.setAdapter(ad);
        autoET.setThreshold(1);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name=nameET.getText().toString();
                String fname=fatherET.getText().toString();
                RadioButton rb=findViewById(rg.getCheckedRadioButtonId());
                String gender=rb.getText().toString();
                String place=autoET.getText().toString();

                tv.setText(
                        "Name: " + name +
                                "\nFather: " + fname +
                                "\nGender: " + gender +
                                "\nPlace: " + place
                );

            }
        });

    }
}