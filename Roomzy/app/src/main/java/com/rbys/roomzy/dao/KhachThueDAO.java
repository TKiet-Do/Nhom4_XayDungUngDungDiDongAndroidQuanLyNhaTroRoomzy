package com.rbys.roomzy.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.rbys.roomzy.database.DatabaseHelper;
import com.rbys.roomzy.model.KhachThue;

import java.util.ArrayList;
import java.util.List;

public class KhachThueDAO {

    private final DatabaseHelper dbHelper;

    public KhachThueDAO(Context context) {
        dbHelper = DatabaseHelper.getInstance(context);
    }

    public long them(KhachThue kt) {
        if (kiemTraCccdTonTai(kt.getSoCccd(), 0)) return -1;
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        if (kt.getIdTaiKhoan() > 0) values.put("id_tai_khoan", kt.getIdTaiKhoan());
        values.put("ho_va_ten", kt.getHoVaTen());
        values.put("so_dien_thoai", kt.getSoDienThoai());
        values.put("so_cccd", kt.getSoCccd());
        values.put("que_quan", kt.getQueQuan());
        values.put("ngay_sinh", kt.getNgaySinh());
        return db.insertWithOnConflict("khachthue", null, values, SQLiteDatabase.CONFLICT_IGNORE);
    }

    public boolean capNhat(KhachThue kt) {
        if (kiemTraCccdTonTai(kt.getSoCccd(), kt.getId())) return false;
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("ho_va_ten", kt.getHoVaTen());
        values.put("so_dien_thoai", kt.getSoDienThoai());
        values.put("so_cccd", kt.getSoCccd());
        values.put("que_quan", kt.getQueQuan());
        values.put("ngay_sinh", kt.getNgaySinh());
        if (kt.getIdTaiKhoan() > 0) values.put("id_tai_khoan", kt.getIdTaiKhoan());
        return db.update("khachthue", values, "id = ?",
                new String[]{String.valueOf(kt.getId())}) > 0;
    }

    public boolean xoa(int id) {
        if (coHopDongHieuLuc(id)) return false;
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        return db.delete("khachthue", "id = ?", new String[]{String.valueOf(id)}) > 0;
    }

    public boolean kiemTraCccdTonTai(String cccd, int excludeId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor;
        if (excludeId > 0) {
            cursor = db.query("khachthue", new String[]{"id"},
                    "so_cccd = ? AND id != ?",
                    new String[]{cccd.trim(), String.valueOf(excludeId)},
                    null, null, null);
        } else {
            cursor = db.query("khachthue", new String[]{"id"},
                    "so_cccd = ?",
                    new String[]{cccd.trim()},
                    null, null, null);
        }
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    public boolean coHopDongHieuLuc(int idKhachThue) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT id FROM hopdong WHERE id_khach_thue = ? AND trang_thai = 'HIEU_LUC'",
                new String[]{String.valueOf(idKhachThue)});
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    public KhachThue layTheoId(int id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("khachthue", null,
                "id = ?", new String[]{String.valueOf(id)}, null, null, null);
        KhachThue kt = null;
        if (cursor != null && cursor.moveToFirst()) {
            kt = cursorToKhachThue(cursor);
            cursor.close();
        }
        return kt;
    }

    public KhachThue layTheoTaiKhoan(int idTaiKhoan) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("khachthue", null,
                "id_tai_khoan = ?", new String[]{String.valueOf(idTaiKhoan)}, null, null, null);
        KhachThue kt = null;
        if (cursor != null && cursor.moveToFirst()) {
            kt = cursorToKhachThue(cursor);
            cursor.close();
        }
        return kt;
    }

    public KhachThue layTheoIdTaiKhoan(int idTaiKhoan) {
        return layTheoTaiKhoan(idTaiKhoan);
    }

    public List<KhachThue> layTatCaTheoQuanLy(int idQuanLy) {
        List<KhachThue> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT k.*, p.so_phong FROM khachthue k " +
                        "LEFT JOIN hopdong h ON k.id = h.id_khach_thue AND h.trang_thai = 'HIEU_LUC' " +
                        "LEFT JOIN phongtro p ON h.id_phong = p.id " +
                        "ORDER BY k.ho_va_ten ASC", null);
        if (cursor != null) {
            while (cursor.moveToNext()) {
                KhachThue kt = cursorToKhachThue(cursor);
                int roomIdx = cursor.getColumnIndex("so_phong");
                if (roomIdx != -1 && !cursor.isNull(roomIdx)) {
                    kt.setTenPhong(cursor.getString(roomIdx));
                }
                list.add(kt);
            }
            cursor.close();
        }
        return list;
    }

    public List<KhachThue> timKiem(int idQuanLy, String keyword) {
        List<KhachThue> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String like = "%" + keyword + "%";
        Cursor cursor = db.rawQuery(
                "SELECT DISTINCT k.* FROM khachthue k " +
                        "INNER JOIN hopdong h ON k.id = h.id_khach_thue " +
                        "INNER JOIN phongtro p ON h.id_phong = p.id " +
                        "WHERE p.id_quan_ly = ? AND (k.ho_va_ten LIKE ? OR k.so_cccd LIKE ? OR k.so_dien_thoai LIKE ?) " +
                        "ORDER BY k.ho_va_ten ASC",
                new String[]{String.valueOf(idQuanLy), like, like, like});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                list.add(cursorToKhachThue(cursor));
            }
            cursor.close();
        }
        return list;
    }


    private KhachThue cursorToKhachThue(Cursor cursor) {
        KhachThue kt = new KhachThue();
        kt.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
        int taiKhoanIdx = cursor.getColumnIndexOrThrow("id_tai_khoan");
        if (!cursor.isNull(taiKhoanIdx)) kt.setIdTaiKhoan(cursor.getInt(taiKhoanIdx));
        kt.setHoVaTen(cursor.getString(cursor.getColumnIndexOrThrow("ho_va_ten")));
        kt.setSoDienThoai(cursor.getString(cursor.getColumnIndexOrThrow("so_dien_thoai")));
        kt.setSoCccd(cursor.getString(cursor.getColumnIndexOrThrow("so_cccd")));
        kt.setQueQuan(cursor.getString(cursor.getColumnIndexOrThrow("que_quan")));
        kt.setNgaySinh(cursor.getString(cursor.getColumnIndexOrThrow("ngay_sinh")));
        return kt;
    }
}
