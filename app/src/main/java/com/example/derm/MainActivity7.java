package com.example.derm;


import androidx.appcompat.app.AppCompatActivity;



import android.os.Bundle;
import android.text.method.LinkMovementMethod;

import android.widget.TextView;

public class MainActivity7 extends AppCompatActivity {


    TextView linkTextView1,linkTextView2,linkTextView3,linkTextView4,linkTextView5,linkTextView6,linkTextView7,linkTextView8,linkTextView9,linkTextView10;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main7);


        linkTextView1=findViewById(R.id.activity_main4_hyperlink1);
        linkTextView1.setMovementMethod(LinkMovementMethod.getInstance());
        linkTextView2=findViewById(R.id.activity_main4_hyperlink2);
        linkTextView2.setMovementMethod(LinkMovementMethod.getInstance());
        linkTextView3=findViewById(R.id.activity_main4_hyperlink3);
        linkTextView3.setMovementMethod(LinkMovementMethod.getInstance());
        linkTextView4=findViewById(R.id.activity_main4_hyperlink4);
        linkTextView4.setMovementMethod(LinkMovementMethod.getInstance());
        linkTextView5=findViewById(R.id.activity_main4_hyperlink5);
        linkTextView5.setMovementMethod(LinkMovementMethod.getInstance());
        linkTextView6=findViewById(R.id.activity_main4_hyperlink6);
        linkTextView6.setMovementMethod(LinkMovementMethod.getInstance());
        linkTextView7=findViewById(R.id.activity_main4_hyperlink7);
        linkTextView7.setMovementMethod(LinkMovementMethod.getInstance());
        linkTextView8=findViewById(R.id.activity_main4_hyperlink8);
        linkTextView8.setMovementMethod(LinkMovementMethod.getInstance());
        linkTextView9=findViewById(R.id.activity_main4_hyperlink9);
        linkTextView9.setMovementMethod(LinkMovementMethod.getInstance());
        linkTextView10=findViewById(R.id.activity_main4_hyperlink10);
        linkTextView10.setMovementMethod(LinkMovementMethod.getInstance());

    }
}