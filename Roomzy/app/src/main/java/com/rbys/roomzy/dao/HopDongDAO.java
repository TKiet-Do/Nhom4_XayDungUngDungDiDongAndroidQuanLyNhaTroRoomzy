package com.rbys.roomzy.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.rbys.roomzy.database.DatabaseHelper;
import com.rbys.roomzy.model.HopDong;

import java.util.ArrayList;
import java.util.List;

public class HopDongDAO {

    private final DatabaseHelper dbHelper;

    public HopDongDAO(Context context) {
        dbHelper = DatabaseHelper.getInstance(context);
    }

    public long them(HopDong hd) {
        if (phongCoHopDongHieuLuc(hd.getIdPhong(), 0)) return -1;
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put("id_phong", hd.getIdPhong());
            values.put("id_khach_thue", hd.getIdKhachThue());
            values.put("ngay_bat_dau", hd.getNgayBatDau());
            values.put("ngay_ket_thuc", hd.getNgayKetThuc());
            values.put("tien_dat_coc", hd.getTienDatCoc());
            values.put("ky_han_dong_tien", hd.getKyHanDongTien());
            values.put("trang_thai", "HIEU_LUC");
            long id = db.insertWithOnConflict("hopdong", null, values, SQLiteDatabase.CONFLICT_IGNORE);
            if (id > 0) {
                ContentValues pVal = new ContentValues();
                pVal.put("trang_thai", "DANG_THUE");
                db.update("phongtro", pVal, "id = ?", new String[]{String.valueOf(hd.getIdPhong())});
            }
            db.setTransactionSuccessful();
            return id;
        } finally {
            db.endTransaction();
        }
    }

    public boolean capNhat(HopDong hd) {
        if ("HIEU_LUC".equals(hd.getTrangThai()) && phongCoHopDongHieuLuc(hd.getIdPhong(), hd.getId())) {
            return false;
        }
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("ngay_bat_dau", hd.getNgayBatDau());
        values.put("ngay_ket_thuc", hd.getNgayKetThuc());
        values.put("tien_dat_coc", hd.getTienDatCoc());
        values.put("ky_han_dong_tien", hd.getKyHanDongTien());
        values.put("trang_thai", hd.getTrangThai());
        return db.update("hopdong", values, "id = ?",
                new String[]{String.valueOf(hd.getId())}) > 0;
    }

    public boolean thanhLy(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.beginTransaction();
        try {
            int idPhong = -1;
            Cursor cursor = db.query("hopdong", new String[]{"id_phong"}, "id = ?",
                    new String[]{String.valueOf(id)}, null, null, null);
            if (cursor != null && cursor.moveToFirst()) {
                idPhong = cursor.getInt(0);
                cursor.close();
            }

            ContentValues values = new ContentValues();
            values.put("trang_thai", "THANH_LY");
            boolean ok = db.update("hopdong", values, "id = ?", new String[]{String.valueOf(id)}) > 0;

            if (ok && idPhong > 0) {
                ContentValues pVal = new ContentValues();
                pVal.put("trang_thai", "TRONG");
                db.update("phongtro", pVal, "id = ?", new String[]{String.valueOf(idPhong)});
            }
            db.setTransactionSuccessful();
            return ok;
        } finally {
            db.endTransaction();
        }
    }

    public boolean phongCoHopDongHieuLuc(int idPhong, int excludeHopDongId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor;
        if (excludeHopDongId > 0) {
            cursor = db.query("hopdong", new String[]{"id"},
                    "id_phong = ? AND trang_thai = 'HIEU_LUC' AND id != ?",
                    new String[]{String.valueOf(idPhong), String.valueOf(excludeHopDongId)},
                    null, null, null);
        } else {
            cursor = db.query("hopdong", new String[]{"id"},
                    "id_phong = ? AND trang_thai = 'HIEU_LUC'",
                    new String[]{String.valueOf(idPhong)},
                    null, null, null);
        }
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    public List<HopDong> layTatCaTheoQuanLy(int idQuanLy) {
        List<HopDong> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT hd.*, p.so_phong, k.ho_va_ten FROM hopdong hd " +
                        "INNER JOIN phongtro p ON hd.id_phong = p.id " +
                        "INNER JOIN khachthue k ON hd.id_khach_thue = k.id " +
                        "WHERE p.id_quan_ly = ? ORDER BY hd.ngay_bat_dau DESC",
                new String[]{String.valueOf(idQuanLy)});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                HopDong hd = cursorToHopDong(cursor);
                hd.setTenPhong(cursor.getString(cursor.getColumnIndexOrThrow("so_phong")));
                hd.setTenKhachThue(cursor.getString(cursor.getColumnIndexOrThrow("ho_va_ten")));
                list.add(hd);
            }
            cursor.close();
        }
        return list;
    }

    public HopDong layTheoId(int id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT hd.*, p.so_phong, k.ho_va_ten FROM hopdong hd " +
                        "INNER JOIN phongtro p ON hd.id_phong = p.id " +
                        "INNER JOIN khachthue k ON hd.id_khach_thue = k.id " +
                        "WHERE hd.id = ?",
                new String[]{String.valueOf(id)});
        HopDong hd = null;
        if (cursor != null && cursor.moveToFirst()) {
            hd = cursorToHopDong(cursor);
            hd.setTenPhong(cursor.getString(cursor.getColumnIndexOrThrow("so_phong")));
            hd.setTenKhachThue(cursor.getString(cursor.getColumnIndexOrThrow("ho_va_ten")));
            cursor.close();
        }
        return hd;
    }

    public HopDong layHopDongHieuLucTheoPhong(int idPhong) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT hd.*, p.so_phong, k.ho_va_ten FROM hopdong hd " +
                        "INNER JOIN phongtro p ON hd.id_phong = p.id " +
                        "INNER JOIN khachthue k ON hd.id_khach_thue = k.id " +
                        "WHERE hd.id_phong = ? AND hd.trang_thai = 'HIEU_LUC'",
                new String[]{String.valueOf(idPhong)});
        HopDong hd = null;
        if (cursor != null && cursor.moveToFirst()) {
            hd = cursorToHopDong(cursor);
            hd.setTenPhong(cursor.getString(cursor.getColumnIndexOrThrow("so_phong")));
            hd.setTenKhachThue(cursor.getString(cursor.getColumnIndexOrThrow("ho_va_ten")));
            cursor.close();
        }
        return hd;
    }

    public HopDong layHopDongTheoKhachThue(int idKhachThue) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT hd.*, p.so_phong, k.ho_va_ten FROM hopdong hd " +
                        "INNER JOIN phongtro p ON hd.id_phong = p.id " +
                        "INNER JOIN khachthue k ON hd.id_khach_thue = k.id " +
                        "WHERE hd.id_khach_thue = ? AND hd.trang_thai = 'HIEU_LUC'",
                new String[]{String.valueOf(idKhachThue)});
        HopDong hd = null;
        if (cursor != null && cursor.moveToFirst()) {
            hd = cursorToHopDong(cursor);
            hd.setTenPhong(cursor.getString(cursor.getColumnIndexOrThrow("so_phong")));
            hd.setTenKhachThue(cursor.getString(cursor.getColumnIndexOrThrow("ho_va_ten")));
            cursor.close();
        }
        return hd;
    }

    public HopDong layTheoKhachThue(int idKhachThue) {
        return layHopDongTheoKhachThue(idKhachThue);
    }

    public List<HopDong> layHopDongSapHetHan(int idQuanLy, int soNgay) {
        List<HopDong> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT hd.*, p.so_phong, k.ho_va_ten FROM hopdong hd " +
                        "INNER JOIN phongtro p ON hd.id_phong = p.id " +
                        "INNER JOIN khachthue k ON hd.id_khach_thue = k.id " +
                        "WHERE p.id_quan_ly = ? AND hd.trang_thai = 'HIEU_LUC' " +
                        "AND date(hd.ngay_ket_thuc) <= date('now', '+' || ? || ' days') " +
                        "ORDER BY hd.ngay_ket_thuc ASC",
                new String[]{String.valueOf(idQuanLy), String.valueOf(soNgay)});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                HopDong hd = cursorToHopDong(cursor);
                hd.setTenPhong(cursor.getString(cursor.getColumnIndexOrThrow("so_phong")));
                hd.setTenKhachThue(cursor.getString(cursor.getColumnIndexOrThrow("ho_va_ten")));
                list.add(hd);
            }
            cursor.close();
        }
        return list;
    }

    public int demHopDongSapHetHan(int idQuanLy, int soNgay) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM hopdong hd " +
                        "INNER JOIN phongtro p ON hd.id_phong = p.id " +
                        "WHERE p.id_quan_ly = ? AND hd.trang_thai = 'HIEU_LUC' " +
                        "AND date(hd.ngay_ket_thuc) <= date('now', '+' || ? || ' days')",
                new String[]{String.valueOf(idQuanLy), String.valueOf(soNgay)});
        int count = 0;
        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0);
            cursor.close();
        }
        return count;
    }

    private HopDong cursorToHopDong(Cursor cursor) {
        HopDong hd = new HopDong();
        hd.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
        hd.setIdPhong(cursor.getInt(cursor.getColumnIndexOrThrow("id_phong")));
        hd.setIdKhachThue(cursor.getInt(cursor.getColumnIndexOrThrow("id_khach_thue")));
        hd.setNgayBatDau(cursor.getString(cursor.getColumnIndexOrThrow("ngay_bat_dau")));
        hd.setNgayKetThuc(cursor.getString(cursor.getColumnIndexOrThrow("ngay_ket_thuc")));
        hd.setTienDatCoc(cursor.getDouble(cursor.getColumnIndexOrThrow("tien_dat_coc")));
        hd.setKyHanDongTien(cursor.getInt(cursor.getColumnIndexOrThrow("ky_han_dong_tien")));
        hd.setTrangThai(cursor.getString(cursor.getColumnIndexOrThrow("trang_thai")));
        return hd;
    }
}
