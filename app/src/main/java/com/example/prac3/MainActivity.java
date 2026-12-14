
package com.example.prac3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText text1;

    int num1, num2, result;
    String operator = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        text1 = findViewById(R.id.text1);


        Button b0 = findViewById(R.id.b_0);
        b0.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                text1.setText("0");
            }
        });


        Button b1 = findViewById(R.id.b_1);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                text1.setText("1");
            }
        });


        Button b2 = findViewById(R.id.b_2);
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                text1.setText("2");
            }
        });


        Button b3 = findViewById(R.id.b_3);
        b3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                text1.setText("3");
            }
        });


        Button b4 = findViewById(R.id.b_4);
        b4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                text1.setText("4");
            }
        });


        Button b5 = findViewById(R.id.b_5);
        b5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                text1.setText("5");
            }
        });


        Button b6 = findViewById(R.id.b_6);
        b6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                text1.setText("6");
            }
        });


        Button b7 = findViewById(R.id.b_7);
        b7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                text1.setText("7");
            }
        });


        Button b8 = findViewById(R.id.b_8);
        b8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                text1.setText("8");
            }
        });


        Button b9 = findViewById(R.id.b_9);
        b9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                text1.setText("9");
            }
        });


        Button add = findViewById(R.id.b_add);
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                num1 = Integer.parseInt(text1.getText().toString());
                operator = "+";
                text1.setText("+");
            }
        });


        Button sub = findViewById(R.id.b_sub);
        sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                num1 = Integer.parseInt(text1.getText().toString());
                operator = "-";
                text1.setText("-");
            }
        });


        Button mul = findViewById(R.id.b_mul);
        mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                num1 = Integer.parseInt(text1.getText().toString());
                operator = "*";
                text1.setText("*");
            }
        });

        // Division
        Button div = findViewById(R.id.b_div);
        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                num1 = Integer.parseInt(text1.getText().toString());
                operator = "/";
                text1.setText("/");
            }
        });

        // Modulus
        Button mod = findViewById(R.id.b_mod);
        mod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                num1 = Integer.parseInt(text1.getText().toString());
                operator = "%";
                text1.setText("%");
            }
        });

        // Equal
        Button equal = findViewById(R.id.b_equal);
        equal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (operator.isEmpty()) {
                    return;
                }

                num2 = Integer.parseInt(text1.getText().toString());

                if (operator.equals("+")) {
                    result = num1 + num2;
                }
                else if (operator.equals("-")) {
                    result = num1 - num2;
                }
                else if (operator.equals("*")) {
                    result = num1 * num2;
                }
                else if (operator.equals("/")) {

                    if (num2 == 0) {
                        text1.setText("Cannot divide by 0");
                        operator = "";
                        return;
                    }

                    result = num1 / num2;
                }
                else if (operator.equals("%")) {

                    if (num2 == 0) {
                        text1.setText("Cannot divide by 0");
                        operator = "";
                        return;
                    }

                    result = num1 % num2;
                }

                text1.setText(String.valueOf(result));
                operator = "";
            }
        });
    }
}
