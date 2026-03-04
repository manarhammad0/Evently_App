package com.example.evently;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class resetpassword extends AppCompatActivity {
    private EditText etNewPassword, etConfirmPassword;
    private Button btnResetPassword;
    private boolean isPasswordVisible = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.reset_password);

        initViews();
        setupListeners();
    }
    private void initViews() {
        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnResetPassword = findViewById(R.id.btnResetPassword);
    }
    @SuppressLint("ClickableViewAccessibility")
    private void setupListeners() {
        btnResetPassword.setOnClickListener(v -> {
            String newPassword = etNewPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();
            if (newPassword.isEmpty()) {
                etNewPassword.setError("كلمة المرور مطلوبة");
                return;
            }
            if (confirmPassword.isEmpty()) {
                etConfirmPassword.setError("تأكيد كلمة المرور مطلوب");
                return;
            }
            if (!newPassword.equals(confirmPassword)) {
                etConfirmPassword.setError("كلمتا المرور غير متطابقتين");
                return;
            }
            Toast.makeText(this, "تم تغيير كلمة المرور بنجاح", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, loginActivity.class));
            finish();
        });
        etNewPassword.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_UP) {
                if (etNewPassword.getCompoundDrawables()[2] != null) {
                    if (event.getRawX() >=
                            (etNewPassword.getRight()
                                    - etNewPassword.getCompoundDrawables()[2].getBounds().width())) {
                        togglePasswordVisibility(etNewPassword);
                        return true;
                    }
                }
            }
            return false;
        });
        etConfirmPassword.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_UP) {
                if (etConfirmPassword.getCompoundDrawables()[2] != null) {
                    if (event.getRawX() >=
                            (etConfirmPassword.getRight()
                                    - etConfirmPassword.getCompoundDrawables()[2].getBounds().width())) {
                        togglePasswordVisibility(etConfirmPassword);
                        return true;
                    }
                }
            }
            return false;
        });
    }
    private void togglePasswordVisibility(EditText editText) {
        if (isPasswordVisible) {
            editText.setInputType(
                    InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        } else {
            editText.setInputType(
                    InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
        }
        editText.setSelection(editText.length());
        isPasswordVisible = !isPasswordVisible;
    }
}

