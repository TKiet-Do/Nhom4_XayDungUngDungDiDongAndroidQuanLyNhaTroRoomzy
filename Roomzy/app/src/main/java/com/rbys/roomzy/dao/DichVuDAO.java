package com.rbys.roomzy.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.rbys.roomzy.database.DatabaseHelper;
import com.rbys.roomzy.model.DichVu;

import java.util.ArrayList;
import java.util.List;

public class DichVuDAO {

    private final DatabaseHelper dbHelper;

    public DichVuDAO(Context context) {
        dbHelper = DatabaseHelper.getInstance(context);
    }

    public long them(DichVu dv) {
        if (kiemTraTenDichVuTonTai(dv.getIdQuanLy(), dv.getTenDichVu(), 0)) return -1;
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("id_quan_ly", dv.getIdQuanLy());
        values.put("ten_dich_vu", dv.getTenDichVu());
        values.put("don_gia", dv.getDonGia());
        values.put("don_vi_tinh", dv.getDonViTinh());
        values.put("la_dich_vu_dong_ho", dv.getLaDichVuDongHo());
        return db.insertWithOnConflict("dichvu", null, values, SQLiteDatabase.CONFLICT_IGNORE);
    }

    public boolean capNhat(DichVu dv) {
        if (kiemTraTenDichVuTonTai(dv.getIdQuanLy(), dv.getTenDichVu(), dv.getId())) return false;
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("ten_dich_vu", dv.getTenDichVu());
        values.put("don_gia", dv.getDonGia());
        values.put("don_vi_tinh", dv.getDonViTinh());
        values.put("la_dich_vu_dong_ho", dv.getLaDichVuDongHo());
        return db.update("dichvu", values, "id = ? AND id_quan_ly = ?",
                new String[]{String.valueOf(dv.getId()), String.valueOf(dv.getIdQuanLy())}) > 0;
    }

    public boolean kiemTraTenDichVuTonTai(int idQuanLy, String tenDichVu, int excludeId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor;
        if (excludeId > 0) {
            cursor = db.query("dichvu", new String[]{"id"},
                    "id_quan_ly = ? AND LOWER(ten_dich_vu) = LOWER(?) AND id != ?",
                    new String[]{String.valueOf(idQuanLy), tenDichVu.trim(), String.valueOf(excludeId)},
                    null, null, null);
        } else {
            cursor = db.query("dichvu", new String[]{"id"},
                    "id_quan_ly = ? AND LOWER(ten_dich_vu) = LOWER(?)",
                    new String[]{String.valueOf(idQuanLy), tenDichVu.trim()},
                    null, null, null);
        }
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    public boolean xoa(int id, int idQuanLy) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        return db.delete("dichvu", "id = ? AND id_quan_ly = ?",
                new String[]{String.valueOf(id), String.valueOf(idQuanLy)}) > 0;
    }

    public List<DichVu> layTatCa(int idQuanLy) {
        List<DichVu> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("dichvu", null,
                "id_quan_ly = ?", new String[]{String.valueOf(idQuanLy)},
                null, null, "ten_dich_vu ASC");
        if (cursor != null) {
            while (cursor.moveToNext()) {
                list.add(cursorToDichVu(cursor));
            }
            cursor.close();
        }
        return list;
    }

    public List<DichVu> layDichVuDongHo(int idQuanLy) {
        List<DichVu> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("dichvu", null,
                "id_quan_ly = ? AND la_dich_vu_dong_ho = 1",
                new String[]{String.valueOf(idQuanLy)}, null, null, null);
        if (cursor != null) {
            while (cursor.moveToNext()) {
                list.add(cursorToDichVu(cursor));
            }
            cursor.close();
        }
        return list;
    }

    public List<DichVu> layDichVuCoDinh(int idQuanLy) {
        List<DichVu> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("dichvu", null,
                "id_quan_ly = ? AND la_dich_vu_dong_ho = 0",
                new String[]{String.valueOf(idQuanLy)}, null, null, null);
        if (cursor != null) {
            while (cursor.moveToNext()) {
                list.add(cursorToDichVu(cursor));
            }
            cursor.close();
        }
        return list;
    }

    public void taoMacDinh(int idQuanLy) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("dichvu", new String[]{"id"},
                "id_quan_ly = ?", new String[]{String.valueOf(idQuanLy)}, null, null, null);
        boolean hasData = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        if (hasData) return;

        DichVu dien = new DichVu();
        dien.setIdQuanLy(idQuanLy);
        dien.setTenDichVu("Điện sinh hoạt");
        dien.setDonGia(3500);
        dien.setDonViTinh("kWh");
        dien.setLaDichVuDongHo(1);
        them(dien);

        DichVu nuoc = new DichVu();
        nuoc.setIdQuanLy(idQuanLy);
        nuoc.setTenDichVu("Nước sinh hoạt");
        nuoc.setDonGia(15000);
        nuoc.setDonViTinh("Khối");
        nuoc.setLaDichVuDongHo(1);
        them(nuoc);

        DichVu wifi = new DichVu();
        wifi.setIdQuanLy(idQuanLy);
        wifi.setTenDichVu("Internet Wifi");
        wifi.setDonGia(100000);
        wifi.setDonViTinh("Phòng");
        wifi.setLaDichVuDongHo(0);
        them(wifi);

        DichVu rac = new DichVu();
        rac.setIdQuanLy(idQuanLy);
        rac.setTenDichVu("Phí vệ sinh");
        rac.setDonGia(30000);
        rac.setDonViTinh("Phòng");
        rac.setLaDichVuDongHo(0);
        them(rac);
    }

    private DichVu cursorToDichVu(Cursor cursor) {
        DichVu dv = new DichVu();
        dv.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
        dv.setIdQuanLy(cursor.getInt(cursor.getColumnIndexOrThrow("id_quan_ly")));
        dv.setTenDichVu(cursor.getString(cursor.getColumnIndexOrThrow("ten_dich_vu")));
        dv.setDonGia(cursor.getDouble(cursor.getColumnIndexOrThrow("don_gia")));
        dv.setDonViTinh(cursor.getString(cursor.getColumnIndexOrThrow("don_vi_tinh")));
        dv.setLaDichVuDongHo(cursor.getInt(cursor.getColumnIndexOrThrow("la_dich_vu_dong_ho")));
        return dv;
    }
}
