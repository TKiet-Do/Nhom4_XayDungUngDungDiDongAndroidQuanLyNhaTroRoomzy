package com.rbys.roomzy;

import com.rbys.roomzy.data.DatabaseSeeder;
import com.rbys.roomzy.ui.auth.DangNhapActivity;
import com.rbys.roomzy.ui.manager.ManagerDashboardActivity;
import com.rbys.roomzy.ui.tenant.NguoiThueTrangChuActivity;
import com.rbys.roomzy.util.SessionManager;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        androidx.appcompat.app.AppCompatDelegate.setDefaultNightMode(androidx.appcompat.app.AppCompatDelegate.MODE_NIGHT_NO);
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