package com.example.evently;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class cancel_service extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.cancel_service);
        View btnBack = findViewById(R.id.btnback);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }
        View btnSubmitCancel = findViewById(R.id.btnConfirmOrder);
        if (btnSubmitCancel != null) {
            btnSubmitCancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(cancel_service.this, "تم إلغاء الخدمة بنجاح", Toast.LENGTH_SHORT).show();
                    finish();
                }
            });
        }
    }
}

