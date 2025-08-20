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

public class canephore extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.canephore);

        Button btn_cane = findViewById(R.id.btn_cane);
        btn_cane.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(canephore.this, Home_Page.class);
                startActivity(intent);
            }
        });

        Button review =  findViewById(R.id.review);
        review.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(canephore.this, Reviews.class);
                startActivity(intent);
            }
        });

        Button btn_order2 = findViewById(R.id.btn_order2);
        btn_order2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent =  new Intent(canephore.this ,  Order_page.class);
                startActivity(intent);
            }
        });
    }
}