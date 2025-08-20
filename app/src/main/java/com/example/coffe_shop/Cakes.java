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

public class Cakes extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.cakes);

        Button btnCakes = findViewById(R.id.btnCakes);
        btnCakes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Cakes.this, Home_Page.class);
                startActivity(intent);
            }
        });

        Button review = findViewById(R.id.review);
        review.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Cakes.this, Reviews.class);
                startActivity(intent);
            }
        });

        Button btn_order5 = findViewById(R.id.btn_order5);
        btn_order5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Cakes.this, Order_page.class);
                startActivity(intent);
            }
        });
            }
}