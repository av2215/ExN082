package com.example.exn082;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SolveActivity extends AppCompatActivity {
    ImageView iv;
     private TextView tv;
    private  Intent i1;
    private double a;
     private double b;
     private double c;
    private double x;
    private double x1;
    private double x2;
    private final int ONE_SOLVE=1;
    private final int TWO_SOLVE=2;
    private final int ZERO_SOLVE=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_solve);
        iv=findViewById(R.id.iv);
        tv=findViewById(R.id.tv);
        i1=getIntent();
        a=i1.getDoubleExtra("a",1);
        b=i1.getDoubleExtra("b",1);
        c=i1.getDoubleExtra("c",1);
        if (b*b-4*a*c<0)
        {
            if (a>0)
            {
                iv.setImageResource(R.drawable.up0);
                tv.setText("no answer");
            }
            else
            {
                iv.setImageResource(R.drawable.down0);
                tv.setText("no answer");
            }
        }
        else if (b*b-4*a*c==0)
        {
            if (a>0)
            {
                iv.setImageResource(R.drawable.up1);
                x=(-b+-0)/(2*a);
                tv.setText(x+"");
            }
            else
            {
                iv.setImageResource(R.drawable.down1);
                x=(-b+-0)/(2*a);
                tv.setText(x+"");
            }
        }
        else
        {
            if (a>0)
            {
                iv.setImageResource(R.drawable.up2);
                x1=(-b+Math.sqrt(b*b-4*a*c))/(2*a);
                x2=(-b-Math.sqrt(b*b-4*a*c))/(2*a);
                tv.setText(x1+" , "+x2);
            }
            else
            {
                iv.setImageResource(R.drawable.down2);
                x1=(-b+Math.sqrt(b*b-4*a*c))/(2*a);
                x2=(-b-Math.sqrt(b*b-4*a*c))/(2*a);
                tv.setText(x1+" , "+x2);
            }

        }
    }

    public void ret(View view) {

        if(b*b-4*a*c>0)
        {
            i1.putExtra("x1",x1);
            i1.putExtra("x2",x2);
            setResult(TWO_SOLVE,i1);

        }
        else if(b*b-4*a*c==0)
        {
            i1.putExtra("x1",x);
            setResult(ONE_SOLVE,i1);
        }
        else
        {
            setResult(ZERO_SOLVE,i1);
        }
        finish();
    }
}