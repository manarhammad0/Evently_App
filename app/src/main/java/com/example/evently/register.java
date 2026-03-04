package com.example.evently;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class register extends AppCompatActivity {
    private EditText etName, etEmail, etPhone, etPassword, etConfirmPassword;
    private Button btnRegister;
    private LinearLayout btnGoogle, btnApple;
    private TextView tvLoginLink;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register);
        initViews();
        setupListeners();
    }
    private void initViews() {
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnRegister = findViewById(R.id.btnRegister);
        btnGoogle = findViewById(R.id.btnGoogle);
        btnApple = findViewById(R.id.btnApple);
        tvLoginLink = findViewById(R.id.tvLoginLink);
    }
    private void setupListeners() {
        btnRegister.setOnClickListener(v -> {
            Toast.makeText(this, "تم إنشاء الحساب بنجاح", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(register.this, fragmenthome.class);
            startActivity(intent);
            finish();
        });
        tvLoginLink.setOnClickListener(v -> {
            Intent intent = new Intent(register.this, loginActivity.class);
            startActivity(intent);
            finish();
        });
        btnGoogle.setOnClickListener(v -> Toast.makeText(this,
                "جوجل غير متاح حالياً", Toast.LENGTH_SHORT).show());
        btnApple.setOnClickListener(v -> Toast.makeText(this,
                "أبل غير متاح حالياً", Toast.LENGTH_SHORT).show());
    }
}