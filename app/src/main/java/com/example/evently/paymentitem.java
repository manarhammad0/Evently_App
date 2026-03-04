package com.example.evently;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class paymentitem extends AppCompatActivity{
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.payment_item);
        View btnBack = findViewById(R.id.btnback);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }
        findViewById(R.id.btnContinuePayment).setOnClickListener(v -> {
            Intent intent = new Intent(paymentitem.this, cardinfoActivity.class);
            startActivity(intent);
        });

    }
}
