package com.example.ex08;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ex08.R;

public class MainActivity extends AppCompatActivity {

     ImageButton iB;
    ImageView iV;
    int num;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        iB = findViewById(R.id.iB);
        iV = findViewById(R.id.iV);
    }
//Hello Word
    public void go(View view)
    {
        num = (int) (Math.random() * 3 + 1);
        if (num == 1) {
            iV.setImageResource(R.drawable.dog);
            iB.setImageResource(R.drawable.one);
        } else if (num == 2) {
            iV.setImageResource(R.drawable.cat);
            iB.setImageResource(R.drawable.two);
        } else {
            iV.setImageResource(R.drawable.sqr);
            iB.setImageResource(R.drawable.three);
        }
    }
}