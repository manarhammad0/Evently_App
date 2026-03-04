package com.example.evently;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class paymentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.payment_methods);
        View btnBack = findViewById(R.id.btnback);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }
        View btnMore = findViewById(R.id.btnviewmore);
        if (btnMore != null) {
            btnMore.setOnClickListener(v -> {
                Intent intent = new Intent(paymentActivity.this, viewmoreActivity.class);
                startActivity(intent);
            });
        }
        BottomNavigationView bottomNav = findViewById(R.id.bottomnavigation);
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_chat) {
                Intent intent = new Intent(paymentActivity.this, chatActivity.class);
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_home) {
                return true;
            }
            else if (itemId == R.id.nav_person) {
                Intent intent = new Intent(paymentActivity.this, setting.class);
                startActivity(intent);
                return true;
            }
            return false;

        });
    }
}