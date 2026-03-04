package com.example.evently;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class otp extends AppCompatActivity {
    EditText etOtp;
    Button btnVerify;
    @SuppressLint({"WrongViewCast", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.otp);
        View btnVerify = findViewById(R.id.btnVerify);
        if (btnVerify != null) {
            btnVerify.setOnClickListener(v -> {
                Intent intent = new Intent(otp.this, resetpassword.class);
                startActivity(intent);
            });
    }
} }
