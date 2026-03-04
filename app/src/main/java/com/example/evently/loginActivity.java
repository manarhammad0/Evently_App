package com.example.evently;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class loginActivity extends AppCompatActivity {
    private EditText etPhone, etPassword;
    private Button btnLogin;
    private LinearLayout btnGoogle, btnApple;
    private TextView tvForgot, tvRegister;
    private CheckBox cbRemember;
    private boolean isPasswordVisible = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);
        initViews();
        setupListeners();
    }
    private void initViews() {
        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnGoogle = findViewById(R.id.btnGoogle);
        btnApple = findViewById(R.id.btnApple);
        tvForgot = findViewById(R.id.tvForgot);
        tvRegister = findViewById(R.id.tvRegister);
        cbRemember = findViewById(R.id.cbRemember);
    }
    @SuppressLint("ClickableViewAccessibility")
    private void setupListeners() {
        btnLogin.setOnClickListener(v -> {
            String phone = etPhone.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            if (phone.isEmpty()) {
                etPhone.setError("رقم الهاتف مطلوب");
            } else if (password.isEmpty()) {
                etPassword.setError("كلمة المرور مطلوبة");
            } else {
                Toast.makeText(this, "تم تسجيل الدخول بنجاح", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(loginActivity.this, fragmenthome.class);
                startActivity(intent);
                finish();
            }
        });
        if (tvForgot != null) {
            tvForgot.setOnClickListener(v -> {
                Intent intent = new Intent(loginActivity.this, forgotpassword.class);
                startActivity(intent);
            });
        }
        if (tvRegister != null) {
            tvRegister.setOnClickListener(v -> {
                Intent intent = new Intent(loginActivity.this, register.class);
                startActivity(intent);
            });
        }
        etPassword.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_UP) {
                if (etPassword.getCompoundDrawables()[2] != null) {
                    if (event.getRawX() >= (etPassword.getRight() -
                            etPassword.getCompoundDrawables()[2].getBounds().width())) {
                        togglePasswordVisibility();
                        return true;
                    }
                }
            }
            return false;
        });
        btnGoogle.setOnClickListener(v -> Toast.makeText(this,
                "جوجل غير متاح حالياً", Toast.LENGTH_SHORT).show());
        btnApple.setOnClickListener(v -> Toast.makeText(this,
                "أبل غير متاح حالياً", Toast.LENGTH_SHORT).show());
    }
    private void togglePasswordVisibility() {
        if (isPasswordVisible) {
            etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        } else {
            etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
        }
        etPassword.setSelection(etPassword.length());
        isPasswordVisible = !isPasswordVisible;
    }
}

