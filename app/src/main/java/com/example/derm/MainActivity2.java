package com.example.derm;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
//import com.neatrots.languageapp.R;
//import com.neatrots.languageapp.databinding.ActivityLoginBinding;
import com.example.derm.databinding.ActivityMain2Binding;
import com.google.android.material.bottomsheet.BottomSheetDialog;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class MainActivity2 extends AppCompatActivity {

    ImageButton ScanUpload_btn, FirstAid_btn, SymptomsChekar_btn, Remidiese_btn,Location_btn ;


    public ActivityMain2Binding binding;
        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate (savedInstanceState);
            setContentView (R.layout.activity_main2);
            binding = ActivityMain2Binding.inflate (getLayoutInflater ());
            setContentView (binding.getRoot ());

            loadLocale ();
            binding.changeLanguage.setOnClickListener (new View.OnClickListener () {
                @Override
                public void onClick(View view) {
                    changeLanguage ();
                }
            });


            ScanUpload_btn = (ImageButton) findViewById (R.id.ScanUpload);
            FirstAid_btn = (ImageButton) findViewById (R.id.FirstAid);
            SymptomsChekar_btn = (ImageButton) findViewById (R.id.SymptomChekar);
            Remidiese_btn = (ImageButton) findViewById (R.id.Reamidease);
            Location_btn = (ImageButton) findViewById (R.id.Location);


            ScanUpload_btn.setOnClickListener (new View.OnClickListener () {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent (getBaseContext (), MainActivity3.class);
                    startActivity (intent);
                }
            });

            FirstAid_btn.setOnClickListener (new View.OnClickListener () {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent (getBaseContext (), MainActivity4.class);
                    startActivity (intent);
                }
            });


            SymptomsChekar_btn.setOnClickListener (new View.OnClickListener () {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent (getBaseContext (), SymptomsCheckerActivity.class);
                    startActivity (intent);
                }
            });

            Remidiese_btn.setOnClickListener (new View.OnClickListener () {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent (getBaseContext (), MainActivity6.class);
                    startActivity (intent);
                }
            });


            Location_btn.setOnClickListener (new View.OnClickListener () {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent (getBaseContext (), MainActivity7.class);
                    startActivity (intent);
                }
            });




        }



    public void changeLanguage() {
             final String languages[] = {"English" ,"Hindi" ,"Marathi","Urdu"};
             AlertDialog.Builder mBuilder = new AlertDialog.Builder( this);
             mBuilder.setTitle("Choose Language");
             mBuilder.setSingleChoiceItems (languages,-1,new  DialogInterface.OnClickListener(){
                @Override
                public void onClick(DialogInterface dialog, int which) {
               if (which == 0)

               {
                     setLocale("en");

                   recreate();


                }

                else if (which == 1)

            {

                setLocale("mr");

                recreate();

            }
            else if (which == 2)

            {

                setLocale("hi");

                recreate();

            }


        }

    });
        mBuilder.create();
        mBuilder.show();

}
    private void setLocale(String language){

        Locale locale= new Locale(language);
        Locale.setDefault(locale);

        Configuration configuration = new Configuration();
        configuration.locale=locale;

        getBaseContext().getResources().updateConfiguration(configuration , getBaseContext().getResources().getDisplayMetrics());

        SharedPreferences.Editor editor = getSharedPreferences ( "Settings", MODE_PRIVATE).edit();

        editor.putString("app_lang", language);

        editor.apply();

    }

    private void loadLocale() {

            SharedPreferences preferences = getSharedPreferences ("Settings", MODE_PRIVATE);

            String language = preferences.getString( "app_lang",  "");

            setLocale (language);

        }




}





