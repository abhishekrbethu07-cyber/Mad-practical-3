package com.example.calculator;

import android.os.Bundle;

import android.widget.Button;

import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import androidx.core.graphics.Insets;

import androidx.core.view.ViewCompat;

import androidx.core.view.WindowCompat;

import androidx.core.view.WindowInsetsCompat;

import com.example.calculator.R;

public class MainActivity extends AppCompatActivity {

    EditText editText1;

    Button button0,button1,button2,button3,button4,button5,button6,button7,button8,button9,buttonF,buttonC,buttonA,buttonB,buttonD,buttonE;


    double num1;

    double num2;

    double result;

    String operator="";

    @Override

    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());

        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {

            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());

            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            return insets;

        });

        editText1=findViewById(R.id.editText1);

        button0=findViewById(R.id.button0);

        button1=findViewById(R.id.button1);

        button2=findViewById(R.id.button2);

        button3=findViewById(R.id.button3);

        button4=findViewById(R.id.button4);

        button5=findViewById(R.id.button5);

        button6=findViewById(R.id.button6);

        button7=findViewById(R.id.button7);

        button8=findViewById(R.id.button8);

        button9=findViewById(R.id.button9);

        buttonF=findViewById(R.id.buttonF);

        buttonC=findViewById(R.id.buttonC);

        buttonA=findViewById(R.id.buttonA);

        buttonB=findViewById(R.id.buttonB);

        buttonD=findViewById(R.id.buttonD);

        buttonE=findViewById(R.id.buttonE);


        //Button Logic

        button0.setOnClickListener(v->{

            editText1.append("0");

        });

        button1.setOnClickListener(v->{

            editText1.append("1");

        });

        button2.setOnClickListener(v->{

            editText1.append("2");

        });

        button3.setOnClickListener(v->{

            editText1.append("3");

        });

        button4.setOnClickListener(v->{

            editText1.append("4");

        });

        button5.setOnClickListener(v->{

            editText1.append("5");

        });

        button6.setOnClickListener(v->{

            editText1.append("6");

        });

        button7.setOnClickListener(v->{

            editText1.append("7");

        });

        button9.setOnClickListener(v->{

            editText1.append("8");

        });


        //Sign Logic

        buttonA.setOnClickListener(view -> {

            num1=Double.parseDouble(editText1.getText().toString());

            operator="+";

            editText1.setText("");

        });

        buttonB.setOnClickListener(view -> {

            num1=Double.parseDouble(editText1.getText().toString());

            operator="-";

            editText1.setText("");

        });

        buttonD.setOnClickListener(view -> {

            num1=Double.parseDouble(editText1.getText().toString());

            operator="*";

            editText1.setText("");

        });

        buttonE.setOnClickListener(view -> {

            num1=Double.parseDouble(editText1.getText().toString());

            operator="/";

            editText1.setText("");

        });

        buttonF.setOnClickListener(view -> {

            num2=Double.parseDouble(editText1.getText().toString());

            switch (operator){

                case "+":

                    result=num1+num2;

                    break;

                case "-":

                    result=num1-num2;

                    break;

                case "*":

                    result=num1*num2;

                    break;

                case "/":

                    if (num2==0){

                        editText1.setText("Cannot divide by zero");

                        return;

                    }

                    result=num1/num2;

                    break;

            }

            editText1.setText(String.valueOf(result));



        });

        buttonC.setOnClickListener(view -> {

            editText1.setText("");

            num1=0.0;

            num2=0.0;

            result=0.0;

        });

    }

}
