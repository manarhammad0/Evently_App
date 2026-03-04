package com.example.evently;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class chatActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.chat);
        View btnBack = findViewById(R.id.btnback);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }
        View btnComplete = findViewById(R.id.btnComplete);
        btnComplete.setOnClickListener(v -> {
            Intent intent = new Intent(chatActivity.this, message1.class);
            startActivity(intent);
        });
        View btnOrder = findViewById(R.id.btnOrder);
        if (btnOrder != null) {
            btnOrder.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(chatActivity.this, message.class);
                    startActivity(intent);
                }
            });
            View btnCancel = findViewById(R.id.btnCancel);
            if (btnCancel != null) {
                btnCancel.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(chatActivity.this, cancel_service.class);
                        startActivity(intent);
                    }
                });
            }
        }
    }
}
