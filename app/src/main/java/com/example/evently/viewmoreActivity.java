package com.example.evently;
import android.os.Bundle;
import android.view.View;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

public class viewmoreActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.view_more);
        View btnBack = findViewById(R.id.btnback);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }
        View btnOrder = findViewById(R.id.btnOrderService);
        if (btnOrder != null) {
            btnOrder.setOnClickListener(v -> {
                Intent intent = new Intent(viewmoreActivity.this, message.class);
                startActivity(intent);
            });
        }

    }
}
