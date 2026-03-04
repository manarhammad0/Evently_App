package com.example.evently;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class weddingfilter extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.weding_filter);
        View btnBack = findViewById(R.id.btnback);
        if (btnBack != null) btnBack.setOnClickListener(v -> finish());
        View btnFilter = findViewById(R.id.btnfilter);
        if (btnFilter != null) btnFilter.setOnClickListener(v -> showFilterDialog());
        View btnMore = findViewById(R.id.btnviewmore);
        if (btnMore != null) {
            btnMore.setOnClickListener(v -> {
                Intent intent = new Intent(weddingfilter.this, viewmoreActivity.class);
                startActivity(intent);
            });
        }
        BottomNavigationView bottomNav = findViewById(R.id.bottomnavigation);
        bottomNav.setOnItemSelectedListener(item ->
        {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_chat) {
                Intent intent = new Intent(weddingfilter.this, chatActivity.class);
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_home) {
                Intent intent = new Intent(weddingfilter.this, fragmenthome.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                return true;
            }
            else if (itemId == R.id.nav_person) {
                Intent intent = new Intent(weddingfilter.this, setting.class);
                startActivity(intent);
                return true;
            }
            return false;
        });
    }
    private void showFilterDialog() {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_filter);
        if (dialog.getWindow() != null)
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.findViewById(R.id.btnapplyfilter).setOnClickListener(v -> dialog.dismiss());
        dialog.show();
    }
}
