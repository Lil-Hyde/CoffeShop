package com.example.coffe_shop;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Home_Page extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.home_page);

        Button btn_Arab = findViewById(R.id.btn_Arab);
        btn_Arab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home_Page.this, Arabica.class);
                startActivity(intent);
            }
        });


        Button btn_cane = findViewById(R.id.btn_cane);
        btn_cane.setOnClickListener(new View.OnClickListener() {
                                        @Override
                                        public void onClick(View v) {
                                            Intent intent = new Intent(Home_Page.this, canephore.class);
                                            startActivity(intent);
                                        }
                                    });


        Button btn_Lib = findViewById(R.id.btn_Lib);
        btn_Lib.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home_Page.this, Liberica.class);
                startActivity(intent);
            }
        });


        Button btn_hybrids = findViewById(R.id.btn_excelsa);
        btn_hybrids.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home_Page.this, Excelsa.class);
                startActivity(intent);
            }
        });


        Button btnCakes = findViewById(R.id.btnCakes);
        btnCakes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home_Page.this, Cakes.class);
                startActivity(intent);
            }

        });


        Button loginBtn = findViewById(R.id.loginBtn);
        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home_Page.this, Log_in.class);
                startActivity(intent);
            }
        });


        Button signupBtn = findViewById(R.id.signupBtn);
        signupBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home_Page.this, Sign_up.class);
                startActivity(intent);
            }
        });



    }
}