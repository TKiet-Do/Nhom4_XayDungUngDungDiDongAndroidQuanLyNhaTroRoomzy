package com.rbys.roomzy.data;

import com.rbys.roomzy.model.*;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class KhachThueDataSource {

    Context context;
    DBHelper dbHelper;
    SQLiteDatabase database;

    public KhachThueDataSource(Context context) {
        this.context = context;
        this.dbHelper = DBHelper.getInstance(context);
    }

    public KhachThueDataSource open() throws SQLException {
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

    public long them(KhachThue kt) {
        if (kiemTraCccdTonTai(kt.getSoCccd(), 0)) return -1;
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        if (kt.getIdTaiKhoan() > 0) values.put(DBHelper.FIELD_KHACHTHUE_ID_TAI_KHOAN, kt.getIdTaiKhoan());
        values.put(DBHelper.FIELD_KHACHTHUE_HO_VA_TEN, kt.getHoVaTen());
        values.put(DBHelper.FIELD_KHACHTHUE_SO_DIEN_THOAI, kt.getSoDienThoai());
        values.put(DBHelper.FIELD_KHACHTHUE_SO_CCCD, kt.getSoCccd());
        values.put(DBHelper.FIELD_KHACHTHUE_QUE_QUAN, kt.getQueQuan());
        values.put(DBHelper.FIELD_KHACHTHUE_NGAY_SINH, kt.getNgaySinh());
        return db.insertWithOnConflict(DBHelper.TABLE_KHACHTHUE, null, values, SQLiteDatabase.CONFLICT_IGNORE);
    }

    public boolean capNhat(KhachThue kt) {
        if (kiemTraCccdTonTai(kt.getSoCccd(), kt.getId())) return false;
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_KHACHTHUE_HO_VA_TEN, kt.getHoVaTen());
        values.put(DBHelper.FIELD_KHACHTHUE_SO_DIEN_THOAI, kt.getSoDienThoai());
        values.put(DBHelper.FIELD_KHACHTHUE_SO_CCCD, kt.getSoCccd());
        values.put(DBHelper.FIELD_KHACHTHUE_QUE_QUAN, kt.getQueQuan());
        values.put(DBHelper.FIELD_KHACHTHUE_NGAY_SINH, kt.getNgaySinh());
        if (kt.getIdTaiKhoan() > 0) values.put(DBHelper.FIELD_KHACHTHUE_ID_TAI_KHOAN, kt.getIdTaiKhoan());
        return db.update(DBHelper.TABLE_KHACHTHUE, values, DBHelper.FIELD_KHACHTHUE_ID + " = ?",
                new String[]{String.valueOf(kt.getId())}) > 0;
    }

    public boolean xoa(int id) {
        if (coHopDongHieuLuc(id)) return false;
        SQLiteDatabase db = getDb();
        return db.delete(DBHelper.TABLE_KHACHTHUE, DBHelper.FIELD_KHACHTHUE_ID + " = ?", new String[]{String.valueOf(id)}) > 0;
    }

    public boolean kiemTraCccdTonTai(String cccd, int excludeId) {
        SQLiteDatabase db = getDb();
        Cursor cursor;
        if (excludeId > 0) {
            cursor = db.query(DBHelper.TABLE_KHACHTHUE, new String[]{DBHelper.FIELD_KHACHTHUE_ID},
                    DBHelper.FIELD_KHACHTHUE_SO_CCCD + " = ? AND " + DBHelper.FIELD_KHACHTHUE_ID + " != ?",
                    new String[]{cccd.trim(), String.valueOf(excludeId)},
                    null, null, null);
        } else {
            cursor = db.query(DBHelper.TABLE_KHACHTHUE, new String[]{DBHelper.FIELD_KHACHTHUE_ID},
                    DBHelper.FIELD_KHACHTHUE_SO_CCCD + " = ?",
                    new String[]{cccd.trim()},
                    null, null, null);
        }
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    public boolean coHopDongHieuLuc(int idKhachThue) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery("SELECT " + DBHelper.FIELD_HOPDONG_ID + " FROM " + DBHelper.TABLE_HOPDONG +
                        " WHERE " + DBHelper.FIELD_HOPDONG_ID_KHACH_THUE + " = ? AND " + DBHelper.FIELD_HOPDONG_TRANG_THAI + " = 'HIEU_LUC'",
                new String[]{String.valueOf(idKhachThue)});
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    public KhachThue layTheoId(int id) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_KHACHTHUE, null,
                DBHelper.FIELD_KHACHTHUE_ID + " = ?", new String[]{String.valueOf(id)}, null, null, null);
        KhachThue kt = null;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                kt = cursorToKhachThue(cursor);
            }
            cursor.close();
        }
        return kt;
    }

    public KhachThue layTheoTaiKhoan(int idTaiKhoan) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_KHACHTHUE, null,
                DBHelper.FIELD_KHACHTHUE_ID_TAI_KHOAN + " = ?", new String[]{String.valueOf(idTaiKhoan)}, null, null, null);
        KhachThue kt = null;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                kt = cursorToKhachThue(cursor);
            }
            cursor.close();
        }
        return kt;
    }

    public KhachThue layTheoIdTaiKhoan(int idTaiKhoan) {
        return layTheoTaiKhoan(idTaiKhoan);
    }

    public KhachThue layTheoSoDienThoai(String phone) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_KHACHTHUE, null,
                DBHelper.FIELD_KHACHTHUE_SO_DIEN_THOAI + " = ?", new String[]{phone}, null, null, null);
        KhachThue kt = null;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                kt = cursorToKhachThue(cursor);
            }
            cursor.close();
        }
        return kt;
    }

    public boolean lienKetTaiKhoan(int khachThueId, int taiKhoanId) {
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_KHACHTHUE_ID_TAI_KHOAN, taiKhoanId);
        return db.update(DBHelper.TABLE_KHACHTHUE, values,
                DBHelper.FIELD_KHACHTHUE_ID + " = ?", new String[]{String.valueOf(khachThueId)}) > 0;
    }

    public List<KhachThue> layTatCaTheoQuanLy(int idQuanLy) {
        List<KhachThue> list = new ArrayList<>();
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT k.*, p." + DBHelper.FIELD_PHONGTRO_SO_PHONG + " FROM " + DBHelper.TABLE_KHACHTHUE + " k " +
                        "LEFT JOIN " + DBHelper.TABLE_HOPDONG + " h ON k." + DBHelper.FIELD_KHACHTHUE_ID + " = h." + DBHelper.FIELD_HOPDONG_ID_KHACH_THUE + " AND h." + DBHelper.FIELD_HOPDONG_TRANG_THAI + " = 'HIEU_LUC' " +
                        "LEFT JOIN " + DBHelper.TABLE_PHONGTRO + " p ON h." + DBHelper.FIELD_HOPDONG_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                        "ORDER BY k." + DBHelper.FIELD_KHACHTHUE_HO_VA_TEN + " ASC", null);
        if (cursor != null) {
            while (cursor.moveToNext()) {
                KhachThue kt = cursorToKhachThue(cursor);
                int roomIdx = cursor.getColumnIndex(DBHelper.FIELD_PHONGTRO_SO_PHONG);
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
        SQLiteDatabase db = getDb();
        String like = "%" + keyword + "%";
        Cursor cursor = db.rawQuery(
                "SELECT DISTINCT k.* FROM " + DBHelper.TABLE_KHACHTHUE + " k " +
                        "INNER JOIN " + DBHelper.TABLE_HOPDONG + " h ON k." + DBHelper.FIELD_KHACHTHUE_ID + " = h." + DBHelper.FIELD_HOPDONG_ID_KHACH_THUE + " " +
                        "INNER JOIN " + DBHelper.TABLE_PHONGTRO + " p ON h." + DBHelper.FIELD_HOPDONG_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                        "WHERE p." + DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ? AND (k." + DBHelper.FIELD_KHACHTHUE_HO_VA_TEN + " LIKE ? OR k." + DBHelper.FIELD_KHACHTHUE_SO_CCCD + " LIKE ? OR k." + DBHelper.FIELD_KHACHTHUE_SO_DIEN_THOAI + " LIKE ?) " +
                        "ORDER BY k." + DBHelper.FIELD_KHACHTHUE_HO_VA_TEN + " ASC",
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
        kt.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_KHACHTHUE_ID)));
        int taiKhoanIdx = cursor.getColumnIndexOrThrow(DBHelper.FIELD_KHACHTHUE_ID_TAI_KHOAN);
        if (!cursor.isNull(taiKhoanIdx)) kt.setIdTaiKhoan(cursor.getInt(taiKhoanIdx));
        kt.setHoVaTen(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_KHACHTHUE_HO_VA_TEN)));
        kt.setSoDienThoai(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_KHACHTHUE_SO_DIEN_THOAI)));
        kt.setSoCccd(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_KHACHTHUE_SO_CCCD)));
        kt.setQueQuan(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_KHACHTHUE_QUE_QUAN)));
        kt.setNgaySinh(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_KHACHTHUE_NGAY_SINH)));
        return kt;
    }
}
