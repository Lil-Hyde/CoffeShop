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

public class Order_page extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.order_page);

        Button btn_order = findViewById(R.id.btn_order);
        btn_order.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Order_page.this, Arabica.class);
                startActivity(intent);
            }
        });

        Button btn_order2 = findViewById(R.id.btn_order2);
        btn_order2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Order_page.this, canephore.class);
                startActivity(intent);
            }
        });

        Button btn_order3 = findViewById(R.id.btn_order3);
        btn_order3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Order_page.this, Liberica.class);
                startActivity(intent);
            }
        });

        Button btn_order4 = findViewById(R.id.btn_order4);
        btn_order4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Order_page.this, Excelsa.class);
                startActivity(intent);
            }
        });

        Button btn_order5 = findViewById(R.id.btn_order5);
        btn_order5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Order_page.this, Cakes.class);
                startActivity(intent);
            }
        });

        Button btn_submit = findViewById(R.id.btn_submit);
        btn_submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Order_page.this, Ready.class);
                startActivity(intent);
            }
        });

    }
}