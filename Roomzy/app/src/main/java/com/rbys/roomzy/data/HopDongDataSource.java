package com.rbys.roomzy.data;

import com.rbys.roomzy.model.*;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class HopDongDataSource {

    Context context;
    DBHelper dbHelper;
    SQLiteDatabase database;

    public HopDongDataSource(Context context) {
        this.context = context;
        this.dbHelper = DBHelper.getInstance(context);
    }

    public HopDongDataSource open() throws SQLException {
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

    public long them(HopDong hd) {
        if (phongCoHopDongHieuLuc(hd.getIdPhong(), 0)) return -1;
        SQLiteDatabase db = getDb();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(DBHelper.FIELD_HOPDONG_ID_PHONG, hd.getIdPhong());
            values.put(DBHelper.FIELD_HOPDONG_ID_KHACH_THUE, hd.getIdKhachThue());
            values.put(DBHelper.FIELD_HOPDONG_NGAY_BAT_DAU, hd.getNgayBatDau());
            values.put(DBHelper.FIELD_HOPDONG_NGAY_KET_THUC, hd.getNgayKetThuc());
            values.put(DBHelper.FIELD_HOPDONG_TIEN_DAT_COC, hd.getTienDatCoc());
            values.put(DBHelper.FIELD_HOPDONG_KY_HAN_DONG_TIEN, hd.getKyHanDongTien());
            values.put(DBHelper.FIELD_HOPDONG_TRANG_THAI, "HIEU_LUC");
            long id = db.insertWithOnConflict(DBHelper.TABLE_HOPDONG, null, values, SQLiteDatabase.CONFLICT_IGNORE);
            if (id > 0) {
                ContentValues pVal = new ContentValues();
                pVal.put(DBHelper.FIELD_PHONGTRO_TRANG_THAI, "DANG_THUE");
                db.update(DBHelper.TABLE_PHONGTRO, pVal, DBHelper.FIELD_PHONGTRO_ID + " = ?", new String[]{String.valueOf(hd.getIdPhong())});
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
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_HOPDONG_NGAY_BAT_DAU, hd.getNgayBatDau());
        values.put(DBHelper.FIELD_HOPDONG_NGAY_KET_THUC, hd.getNgayKetThuc());
        values.put(DBHelper.FIELD_HOPDONG_TIEN_DAT_COC, hd.getTienDatCoc());
        values.put(DBHelper.FIELD_HOPDONG_KY_HAN_DONG_TIEN, hd.getKyHanDongTien());
        values.put(DBHelper.FIELD_HOPDONG_TRANG_THAI, hd.getTrangThai());
        return db.update(DBHelper.TABLE_HOPDONG, values, DBHelper.FIELD_HOPDONG_ID + " = ?",
                new String[]{String.valueOf(hd.getId())}) > 0;
    }

    public boolean thanhLy(int id) {
        SQLiteDatabase db = getDb();
        db.beginTransaction();
        try {
            int idPhong = -1;
            Cursor cursor = db.query(DBHelper.TABLE_HOPDONG, new String[]{DBHelper.FIELD_HOPDONG_ID_PHONG}, DBHelper.FIELD_HOPDONG_ID + " = ?",
                    new String[]{String.valueOf(id)}, null, null, null);
            if (cursor != null) {
                if (cursor.moveToFirst()) {
                    idPhong = cursor.getInt(0);
                }
                cursor.close();
            }

            ContentValues values = new ContentValues();
            values.put(DBHelper.FIELD_HOPDONG_TRANG_THAI, "THANH_LY");
            boolean ok = db.update(DBHelper.TABLE_HOPDONG, values, DBHelper.FIELD_HOPDONG_ID + " = ?", new String[]{String.valueOf(id)}) > 0;

            if (ok && idPhong > 0) {
                ContentValues pVal = new ContentValues();
                pVal.put(DBHelper.FIELD_PHONGTRO_TRANG_THAI, "TRONG");
                db.update(DBHelper.TABLE_PHONGTRO, pVal, DBHelper.FIELD_PHONGTRO_ID + " = ?", new String[]{String.valueOf(idPhong)});
            }
            db.setTransactionSuccessful();
            return ok;
        } finally {
            db.endTransaction();
        }
    }

    public boolean phongCoHopDongHieuLuc(int idPhong, int excludeHopDongId) {
        SQLiteDatabase db = getDb();
        Cursor cursor;
        if (excludeHopDongId > 0) {
            cursor = db.query(DBHelper.TABLE_HOPDONG, new String[]{DBHelper.FIELD_HOPDONG_ID},
                    DBHelper.FIELD_HOPDONG_ID_PHONG + " = ? AND " + DBHelper.FIELD_HOPDONG_TRANG_THAI + " = 'HIEU_LUC' AND " + DBHelper.FIELD_HOPDONG_ID + " != ?",
                    new String[]{String.valueOf(idPhong), String.valueOf(excludeHopDongId)},
                    null, null, null);
        } else {
            cursor = db.query(DBHelper.TABLE_HOPDONG, new String[]{DBHelper.FIELD_HOPDONG_ID},
                    DBHelper.FIELD_HOPDONG_ID_PHONG + " = ? AND " + DBHelper.FIELD_HOPDONG_TRANG_THAI + " = 'HIEU_LUC'",
                    new String[]{String.valueOf(idPhong)},
                    null, null, null);
        }
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    public List<HopDong> layTatCaTheoQuanLy(int idQuanLy) {
        List<HopDong> list = new ArrayList<>();
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT hd.*, p." + DBHelper.FIELD_PHONGTRO_SO_PHONG + ", k." + DBHelper.FIELD_KHACHTHUE_HO_VA_TEN + " FROM " + DBHelper.TABLE_HOPDONG + " hd " +
                        "INNER JOIN " + DBHelper.TABLE_PHONGTRO + " p ON hd." + DBHelper.FIELD_HOPDONG_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                        "INNER JOIN " + DBHelper.TABLE_KHACHTHUE + " k ON hd." + DBHelper.FIELD_HOPDONG_ID_KHACH_THUE + " = k." + DBHelper.FIELD_KHACHTHUE_ID + " " +
                        "WHERE p." + DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ? ORDER BY hd." + DBHelper.FIELD_HOPDONG_NGAY_BAT_DAU + " DESC",
                new String[]{String.valueOf(idQuanLy)});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                HopDong hd = cursorToHopDong(cursor);
                hd.setTenPhong(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_SO_PHONG)));
                hd.setTenKhachThue(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_KHACHTHUE_HO_VA_TEN)));
                list.add(hd);
            }
            cursor.close();
        }
        return list;
    }

    public HopDong layTheoId(int id) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT hd.*, p." + DBHelper.FIELD_PHONGTRO_SO_PHONG + ", k." + DBHelper.FIELD_KHACHTHUE_HO_VA_TEN + " FROM " + DBHelper.TABLE_HOPDONG + " hd " +
                        "INNER JOIN " + DBHelper.TABLE_PHONGTRO + " p ON hd." + DBHelper.FIELD_HOPDONG_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                        "INNER JOIN " + DBHelper.TABLE_KHACHTHUE + " k ON hd." + DBHelper.FIELD_HOPDONG_ID_KHACH_THUE + " = k." + DBHelper.FIELD_KHACHTHUE_ID + " " +
                        "WHERE hd." + DBHelper.FIELD_HOPDONG_ID + " = ?",
                new String[]{String.valueOf(id)});
        HopDong hd = null;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                hd = cursorToHopDong(cursor);
                hd.setTenPhong(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_SO_PHONG)));
                hd.setTenKhachThue(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_KHACHTHUE_HO_VA_TEN)));
            }
            cursor.close();
        }
        return hd;
    }

    public HopDong layHopDongHieuLucTheoPhong(int idPhong) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT hd.*, p." + DBHelper.FIELD_PHONGTRO_SO_PHONG + ", k." + DBHelper.FIELD_KHACHTHUE_HO_VA_TEN + " FROM " + DBHelper.TABLE_HOPDONG + " hd " +
                        "INNER JOIN " + DBHelper.TABLE_PHONGTRO + " p ON hd." + DBHelper.FIELD_HOPDONG_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                        "INNER JOIN " + DBHelper.TABLE_KHACHTHUE + " k ON hd." + DBHelper.FIELD_HOPDONG_ID_KHACH_THUE + " = k." + DBHelper.FIELD_KHACHTHUE_ID + " " +
                        "WHERE hd." + DBHelper.FIELD_HOPDONG_ID_PHONG + " = ? AND hd." + DBHelper.FIELD_HOPDONG_TRANG_THAI + " = 'HIEU_LUC'",
                new String[]{String.valueOf(idPhong)});
        HopDong hd = null;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                hd = cursorToHopDong(cursor);
                hd.setTenPhong(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_SO_PHONG)));
                hd.setTenKhachThue(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_KHACHTHUE_HO_VA_TEN)));
            }
            cursor.close();
        }
        return hd;
    }

    public HopDong layHopDongTheoKhachThue(int idKhachThue) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT hd.*, p." + DBHelper.FIELD_PHONGTRO_SO_PHONG + ", k." + DBHelper.FIELD_KHACHTHUE_HO_VA_TEN + " FROM " + DBHelper.TABLE_HOPDONG + " hd " +
                        "INNER JOIN " + DBHelper.TABLE_PHONGTRO + " p ON hd." + DBHelper.FIELD_HOPDONG_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                        "INNER JOIN " + DBHelper.TABLE_KHACHTHUE + " k ON hd." + DBHelper.FIELD_HOPDONG_ID_KHACH_THUE + " = k." + DBHelper.FIELD_KHACHTHUE_ID + " " +
                        "WHERE hd." + DBHelper.FIELD_HOPDONG_ID_KHACH_THUE + " = ? AND hd." + DBHelper.FIELD_HOPDONG_TRANG_THAI + " = 'HIEU_LUC'",
                new String[]{String.valueOf(idKhachThue)});
        HopDong hd = null;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                hd = cursorToHopDong(cursor);
                hd.setTenPhong(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_SO_PHONG)));
                hd.setTenKhachThue(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_KHACHTHUE_HO_VA_TEN)));
            }
            cursor.close();
        }
        return hd;
    }

    public HopDong layTheoKhachThue(int idKhachThue) {
        return layHopDongTheoKhachThue(idKhachThue);
    }

    public HopDong layHopDongGanNhatTheoKhachThue(int idKhachThue) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT hd.*, p." + DBHelper.FIELD_PHONGTRO_SO_PHONG + ", k." + DBHelper.FIELD_KHACHTHUE_HO_VA_TEN + " FROM " + DBHelper.TABLE_HOPDONG + " hd " +
                        "LEFT JOIN " + DBHelper.TABLE_PHONGTRO + " p ON hd." + DBHelper.FIELD_HOPDONG_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                        "LEFT JOIN " + DBHelper.TABLE_KHACHTHUE + " k ON hd." + DBHelper.FIELD_HOPDONG_ID_KHACH_THUE + " = k." + DBHelper.FIELD_KHACHTHUE_ID + " " +
                        "WHERE hd." + DBHelper.FIELD_HOPDONG_ID_KHACH_THUE + " = ? ORDER BY hd." + DBHelper.FIELD_HOPDONG_ID + " DESC LIMIT 1",
                new String[]{String.valueOf(idKhachThue)});
        HopDong hd = null;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                hd = cursorToHopDong(cursor);
                int idxRoom = cursor.getColumnIndex(DBHelper.FIELD_PHONGTRO_SO_PHONG);
                if (idxRoom != -1 && !cursor.isNull(idxRoom)) {
                    hd.setTenPhong(cursor.getString(idxRoom));
                }
                int idxTenant = cursor.getColumnIndex(DBHelper.FIELD_KHACHTHUE_HO_VA_TEN);
                if (idxTenant != -1 && !cursor.isNull(idxTenant)) {
                    hd.setTenKhachThue(cursor.getString(idxTenant));
                }
            }
            cursor.close();
        }
        return hd;
    }

    public List<HopDong> layHopDongSapHetHan(int idQuanLy, int soNgay) {
        List<HopDong> list = new ArrayList<>();
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT hd.*, p." + DBHelper.FIELD_PHONGTRO_SO_PHONG + ", k." + DBHelper.FIELD_KHACHTHUE_HO_VA_TEN + " FROM " + DBHelper.TABLE_HOPDONG + " hd " +
                        "INNER JOIN " + DBHelper.TABLE_PHONGTRO + " p ON hd." + DBHelper.FIELD_HOPDONG_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                        "INNER JOIN " + DBHelper.TABLE_KHACHTHUE + " k ON hd." + DBHelper.FIELD_HOPDONG_ID_KHACH_THUE + " = k." + DBHelper.FIELD_KHACHTHUE_ID + " " +
                        "WHERE p." + DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ? AND hd." + DBHelper.FIELD_HOPDONG_TRANG_THAI + " = 'HIEU_LUC' " +
                        "AND date(hd." + DBHelper.FIELD_HOPDONG_NGAY_KET_THUC + ") <= date('now', '+' || ? || ' days') " +
                        "ORDER BY hd." + DBHelper.FIELD_HOPDONG_NGAY_KET_THUC + " ASC",
                new String[]{String.valueOf(idQuanLy), String.valueOf(soNgay)});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                HopDong hd = cursorToHopDong(cursor);
                hd.setTenPhong(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_SO_PHONG)));
                hd.setTenKhachThue(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_KHACHTHUE_HO_VA_TEN)));
                list.add(hd);
            }
            cursor.close();
        }
        return list;
    }

    public int demHopDongSapHetHan(int idQuanLy, int soNgay) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " + DBHelper.TABLE_HOPDONG + " hd " +
                        "INNER JOIN " + DBHelper.TABLE_PHONGTRO + " p ON hd." + DBHelper.FIELD_HOPDONG_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                        "WHERE p." + DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ? AND hd." + DBHelper.FIELD_HOPDONG_TRANG_THAI + " = 'HIEU_LUC' " +
                        "AND date(hd." + DBHelper.FIELD_HOPDONG_NGAY_KET_THUC + ") <= date('now', '+' || ? || ' days')",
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
        hd.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_HOPDONG_ID)));
        hd.setIdPhong(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_HOPDONG_ID_PHONG)));
        hd.setIdKhachThue(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_HOPDONG_ID_KHACH_THUE)));
        hd.setNgayBatDau(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_HOPDONG_NGAY_BAT_DAU)));
        hd.setNgayKetThuc(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_HOPDONG_NGAY_KET_THUC)));
        hd.setTienDatCoc(cursor.getDouble(cursor.getColumnIndexOrThrow(DBHelper.FIELD_HOPDONG_TIEN_DAT_COC)));
        hd.setKyHanDongTien(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_HOPDONG_KY_HAN_DONG_TIEN)));
        hd.setTrangThai(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_HOPDONG_TRANG_THAI)));
        return hd;
    }
}
