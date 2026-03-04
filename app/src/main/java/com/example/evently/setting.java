package com.example.evently;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class setting extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.setting);
        BottomNavigationView bottomNav = findViewById(R.id.bottomnavigation);
        bottomNav.setSelectedItemId(R.id.nav_person);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                Intent intent = new Intent(setting.this, fragmenthome.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                return true;
            } else if (id == R.id.nav_chat) {
                startActivity(new Intent(setting.this, chatActivity.class));
                return true;
            }
            return true;
        });
        View btnLogout = findViewById(R.id.btn_logout);
        View btnDeleteAccount = findViewById(R.id.delete_account);
        if (btnLogout != null) {
            btnLogout.setOnClickListener(v -> {
                Toast.makeText(setting.this, "تم تسجيل الخروج بنجاح", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(setting.this, loginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            });
        }
        if (btnDeleteAccount != null) {
            btnDeleteAccount.setOnClickListener(v -> {
                androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(setting.this);
                builder.setTitle("تحذير !");
                builder.setMessage("هل أنت متأكد من حذف الحساب نهائياً؟ لا يمكنك التراجع عن هذا الإجراء لاحقاً.");
                builder.setPositiveButton("نعم، حذف", (dialog, which) -> {
                    Toast.makeText(setting.this, "تم حذف الحساب بنجاح", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(setting.this, loginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                });
                builder.setNegativeButton("إلغاء", (dialog, which) -> {
                    dialog.dismiss();
                });
                androidx.appcompat.app.AlertDialog alertDialog = builder.create();
                alertDialog.show();
                alertDialog.getButton(androidx.appcompat.app.AlertDialog.BUTTON_POSITIVE).setTextColor(getResources().getColor(R.color.purple_header));
                alertDialog.getButton(androidx.appcompat.app.AlertDialog.BUTTON_NEGATIVE).setTextColor(android.graphics.Color.GRAY);
            });
        }
    }
}


