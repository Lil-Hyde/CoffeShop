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

public class Excelsa extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.excelsa);

        Button btn_excelsa = findViewById(R.id.btn_excelsa);
        btn_excelsa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Excelsa.this, Home_Page.class);
                startActivity(intent);
            }
        });

        Button review = findViewById(R.id.review);
        review.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Excelsa.this, Reviews.class);
                startActivity(intent);
            }
        });

        Button btn_order4 = findViewById(R.id.btn_order4);
        btn_order4.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Excelsa.this, Order_page.class);
                startActivity(intent);
            }
        });

    }
}