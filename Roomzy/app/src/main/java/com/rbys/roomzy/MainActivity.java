package com.rbys.roomzy;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.rbys.roomzy.activity.DangNhapActivity;
import com.rbys.roomzy.activity.GiaoDienChuTro.ManagerDashboardActivity;
import com.rbys.roomzy.activity.GiaoDienNguoiThue.NguoiThueTrangChuActivity;
import com.rbys.roomzy.database.DatabaseSeeder;
import com.rbys.roomzy.utils.SessionManager;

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