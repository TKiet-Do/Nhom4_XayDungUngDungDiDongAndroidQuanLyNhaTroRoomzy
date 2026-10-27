package com.rbys.roomzy;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        DatabaseSeeder.seedIfEmpty(this);

        SessionManager sessionManager = new SessionManager(this);
        Intent intent;
        if (sessionManager.daDangNhap()) {
            if (sessionManager.laQuanLy()) {
                intent = new Intent(this, ManagerDashboardActivity.class);
            } else {
                intent = new Intent(this, NguoiThueTrangChuActivity.class);
            }
        } else {
            intent = new Intent(this, DangNhapActivity.class);
        }
        startActivity(intent);
        finish();
    }
}