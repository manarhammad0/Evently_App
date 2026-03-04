package com.example.evently;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class rating extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.rating);
        View btnBack = findViewById(R.id.btnback);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }
        View btnSubmitRating = findViewById(R.id.btnComplete);
        if (btnSubmitRating != null) {
            btnSubmitRating.setOnClickListener(v -> {
                Intent intent = new Intent(rating.this, paymentsuccessActivity.class);
                startActivity(intent);
                finish();
            });
        }
    }
}
