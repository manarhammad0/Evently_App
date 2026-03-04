package com.example.evently;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class cardinfoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_card_info);
        View btnBack = findViewById(R.id.btnback);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }
        View btnPay = findViewById(R.id.btnPayNow);
        btnPay.setOnClickListener(v -> {
            Intent intent = new Intent(cardinfoActivity.this, paymentsuccessActivity.class);
            startActivity(intent);
        });
    }
}
