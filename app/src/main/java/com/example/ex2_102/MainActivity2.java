package com.example.ex2_102;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    TextView tvDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        tvDetails = findViewById(R.id.tvDetails);

        // Receive data from MainActivity
        String name = getIntent().getStringExtra("NAME");
        String age = getIntent().getStringExtra("AGE");
        String email = getIntent().getStringExtra("EMAIL");
        String phone = getIntent().getStringExtra("PHONE");

        // Display data
        tvDetails.setText(
                "Name: " + name + "\n\n" +
                        "Age: " + age + "\n\n" +
                        "Email: " + email + "\n\n" +
                        "Phone: " + phone
        );
    }
}