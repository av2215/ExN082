package com.example.exn082;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private double a;
    private double b;
    private double c;
    private Random rnd;
    private EditText edA;
    private EditText edB;
    private EditText edC;
    private Intent i1;
    private TextView tv;
    double solution1;
    double solution2;
    private final int ONE_SOLVE=1;
    private final int TWO_SOLVE=2;
    private final int ZERO_SOLVE=0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        rnd=new Random();
        edA=findViewById(R.id.etA);
        edB=findViewById(R.id.etB);
        edC=findViewById(R.id.etC);
        i1=new Intent(this,SolveActivity.class);
        tv=findViewById(R.id.tv);
    }

    public void random(View view) {
        a=rnd.nextInt(70)-20;
        b=rnd.nextInt(70)-20;
        c=rnd.nextInt(70)-20;
        edA.setText(a+"");
        edB.setText(b+"");
        edC.setText(c+"");
    }

    public void solve(View view) {
        if (!(edA.getText().toString().matches("-?\\d+(\\.\\d+)?|\\.\\d+") && edB.getText().toString().matches("-?\\d+(\\.\\d+)?|\\.\\d+") && edC.getText().toString().matches("-?\\d+(\\.\\d+)?|\\.\\d+")))
        {


        }
        else
        {
            a=Double.parseDouble(edA.getText().toString());
            b=Double.parseDouble(edB.getText().toString());
            c=Double.parseDouble(edC.getText().toString());
            i1.putExtra("a",a);
            i1.putExtra("b",b);
            i1.putExtra("c",c);
            startActivityForResult(i1,123);
        }
    }
    @Override
    protected void onActivityResult(int source, int result, @Nullable Intent data_back)
    {
        super.onActivityResult(source,result,data_back);
        if(source==123)
        {
            if(result==2)
            {
                solution1=data_back.getDoubleExtra("x1",0.0);
                solution2=data_back.getDoubleExtra("x2",0.0);
                tv.setText("x1="+solution1+" x2="+solution2);
            }
            else if(result==1)
            {
                solution1=data_back.getDoubleExtra("x1",0.0);
                tv.setText("x1="+solution1);
            }
            else
            {
                tv.setText("no solution");
            }
        }
    }
}