package com.example.myapplication;
import android.view.View;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
int counter = 0;
int coincounter;
TextView textCounter;
ImageView imgcapybara;
TextView textcoin;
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
        textCounter = findViewById(R.id.text2);
        imgcapybara = findViewById(R.id.imgCapybara);
        textcoin = findViewById(R.id.textCoin);
    }
    public void tapCapybara(View view) {
        counter++;
        coincounter=counter/10;
        String end = " раз";
        if(counter%10>1 && counter%10<5 && counter/10%10!=1){
            end = " раза";
        }
        String s = "Тапнуто: " + counter + end;
        String rubend = "рубль";
        if( coincounter%10==1 && coincounter/10%10!=1) rubend=" рубль";
        else if(coincounter%10>1 && coincounter%10<5 && coincounter/10%10!=1) rubend=" рубля";
        else rubend = " рублей";
        String c = "Накопили: " + coincounter + rubend;
        textCounter.setText(s);
        textcoin.setText(c);
        if(counter>10) imgcapybara.setImageResource(R.drawable.capiimage2);
        if(counter>20) imgcapybara.setImageResource(R.drawable.capiimage3);
        }
    }