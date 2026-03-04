package com.example.evently;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.view.View;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class fragmenthome extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.fragment_home);
        View btnWeddings = findViewById(R.id.btnweddings);
        btnWeddings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(fragmenthome.this, weddingfilter.class);
                startActivity(intent);
            }
        });
        View tvViewAll = findViewById(R.id.tvviewall);
        if (tvViewAll != null) {
            tvViewAll.setOnClickListener(v -> {
                Intent intent = new Intent(fragmenthome.this, paymentActivity.class);
                startActivity(intent);
            });
        }
        View btnMore = findViewById(R.id.btnviewmore1);
        if (btnMore != null) {
            btnMore.setOnClickListener(v -> {
                Intent intent = new Intent(fragmenthome.this, viewmoreActivity.class);
                startActivity(intent);
            });
        }
        BottomNavigationView bottomNav = findViewById(R.id.bottomnavigation);
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_chat) {
                Intent intent = new Intent(fragmenthome.this, chatActivity.class);
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_home) {
                return true;
            }
            else if (itemId == R.id.nav_person) {
                Intent intent = new Intent(fragmenthome.this, setting.class);
                startActivity(intent);
                return true;
            }
            return false;

        });
    }
}