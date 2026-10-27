package com.rbys.roomzy.data;

import com.rbys.roomzy.model.*;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class DichVuDataSource {

    Context context;
    DBHelper dbHelper;
    SQLiteDatabase database;

    public DichVuDataSource(Context context) {
        this.context = context;
        this.dbHelper = DBHelper.getInstance(context);
    }

    public DichVuDataSource open() throws SQLException {
        database = dbHelper.getWritableDatabase();
        database.execSQL("PRAGMA foreign_keys=ON;");
        return this;
    }

    public void close() {
        dbHelper.close();
    }

    private SQLiteDatabase getDb() {
        if (database == null || !database.isOpen()) {
            open();
        }
        return database;
    }

    public long them(DichVu dv) {
        if (kiemTraTenDichVuTonTai(dv.getIdQuanLy(), dv.getTenDichVu(), 0)) return -1;
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_DICHVU_ID_QUAN_LY, dv.getIdQuanLy());
        values.put(DBHelper.FIELD_DICHVU_TEN_DICH_VU, dv.getTenDichVu());
        values.put(DBHelper.FIELD_DICHVU_DON_GIA, dv.getDonGia());
        values.put(DBHelper.FIELD_DICHVU_DON_VI_TINH, dv.getDonViTinh());
        values.put(DBHelper.FIELD_DICHVU_LA_DICH_VU_DONG_HO, dv.getLaDichVuDongHo());
        return db.insertWithOnConflict(DBHelper.TABLE_DICHVU, null, values, SQLiteDatabase.CONFLICT_IGNORE);
    }

    public boolean capNhat(DichVu dv) {
        if (kiemTraTenDichVuTonTai(dv.getIdQuanLy(), dv.getTenDichVu(), dv.getId())) return false;
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_DICHVU_TEN_DICH_VU, dv.getTenDichVu());
        values.put(DBHelper.FIELD_DICHVU_DON_GIA, dv.getDonGia());
        values.put(DBHelper.FIELD_DICHVU_DON_VI_TINH, dv.getDonViTinh());
        values.put(DBHelper.FIELD_DICHVU_LA_DICH_VU_DONG_HO, dv.getLaDichVuDongHo());
        return db.update(DBHelper.TABLE_DICHVU, values,
                DBHelper.FIELD_DICHVU_ID + " = ? AND " + DBHelper.FIELD_DICHVU_ID_QUAN_LY + " = ?",
                new String[]{String.valueOf(dv.getId()), String.valueOf(dv.getIdQuanLy())}) > 0;
    }

    public boolean kiemTraTenDichVuTonTai(int idQuanLy, String tenDichVu, int excludeId) {
        SQLiteDatabase db = getDb();
        Cursor cursor;
        if (excludeId > 0) {
            cursor = db.query(DBHelper.TABLE_DICHVU, new String[]{DBHelper.FIELD_DICHVU_ID},
                    DBHelper.FIELD_DICHVU_ID_QUAN_LY + " = ? AND LOWER(" + DBHelper.FIELD_DICHVU_TEN_DICH_VU + ") = LOWER(?) AND " + DBHelper.FIELD_DICHVU_ID + " != ?",
                    new String[]{String.valueOf(idQuanLy), tenDichVu.trim(), String.valueOf(excludeId)},
                    null, null, null);
        } else {
            cursor = db.query(DBHelper.TABLE_DICHVU, new String[]{DBHelper.FIELD_DICHVU_ID},
                    DBHelper.FIELD_DICHVU_ID_QUAN_LY + " = ? AND LOWER(" + DBHelper.FIELD_DICHVU_TEN_DICH_VU + ") = LOWER(?)",
                    new String[]{String.valueOf(idQuanLy), tenDichVu.trim()},
                    null, null, null);
        }
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    public boolean xoa(int id, int idQuanLy) {
        SQLiteDatabase db = getDb();
        return db.delete(DBHelper.TABLE_DICHVU,
                DBHelper.FIELD_DICHVU_ID + " = ? AND " + DBHelper.FIELD_DICHVU_ID_QUAN_LY + " = ?",
                new String[]{String.valueOf(id), String.valueOf(idQuanLy)}) > 0;
    }

    public List<DichVu> layTatCa(int idQuanLy) {
        List<DichVu> list = new ArrayList<>();
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_DICHVU, null,
                DBHelper.FIELD_DICHVU_ID_QUAN_LY + " = ?", new String[]{String.valueOf(idQuanLy)},
                null, null, DBHelper.FIELD_DICHVU_TEN_DICH_VU + " ASC");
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
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_DICHVU, null,
                DBHelper.FIELD_DICHVU_ID_QUAN_LY + " = ? AND " + DBHelper.FIELD_DICHVU_LA_DICH_VU_DONG_HO + " = 1",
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
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_DICHVU, null,
                DBHelper.FIELD_DICHVU_ID_QUAN_LY + " = ? AND " + DBHelper.FIELD_DICHVU_LA_DICH_VU_DONG_HO + " = 0",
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
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_DICHVU, new String[]{DBHelper.FIELD_DICHVU_ID},
                DBHelper.FIELD_DICHVU_ID_QUAN_LY + " = ?", new String[]{String.valueOf(idQuanLy)}, null, null, null);
        boolean hasData = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        if (hasData) return;

        DichVu dien = new DichVu(idQuanLy, "Điện sinh hoạt", 3500, "kWh", 1);
        them(dien);

        DichVu nuoc = new DichVu(idQuanLy, "Nước sinh hoạt", 15000, "Khối", 1);
        them(nuoc);

        DichVu wifi = new DichVu(idQuanLy, "Internet Wifi", 100000, "Phòng", 0);
        them(wifi);

        DichVu rac = new DichVu(idQuanLy, "Phí vệ sinh", 30000, "Phòng", 0);
        them(rac);
    }

    private DichVu cursorToDichVu(Cursor cursor) {
        DichVu dv = new DichVu();
        dv.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_DICHVU_ID)));
        dv.setIdQuanLy(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_DICHVU_ID_QUAN_LY)));
        dv.setTenDichVu(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_DICHVU_TEN_DICH_VU)));
        dv.setDonGia(cursor.getDouble(cursor.getColumnIndexOrThrow(DBHelper.FIELD_DICHVU_DON_GIA)));
        dv.setDonViTinh(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_DICHVU_DON_VI_TINH)));
        dv.setLaDichVuDongHo(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_DICHVU_LA_DICH_VU_DONG_HO)));
        return dv;
    }
}
