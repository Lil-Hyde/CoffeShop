package com.example.coffe_shop;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Arabica extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.arabica);

        Button btn_Arab = findViewById(R.id.btn_Arab);
        btn_Arab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Arabica.this, Home_Page.class);
                startActivity(intent);
            }
        });

        Button review = findViewById(R.id.review);
        review.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Arabica.this, Reviews.class);
                startActivity(intent);
            }
        });

        Button btn_order = findViewById(R.id.btn_order);
       btn_order.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Arabica.this, Order_page.class);
                startActivity(intent);
            }
        });



    }
}