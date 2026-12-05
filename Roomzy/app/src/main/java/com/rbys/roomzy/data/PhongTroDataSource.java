package com.rbys.roomzy.data;

import com.rbys.roomzy.model.*;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class PhongTroDataSource {

    Context context;
    DBHelper dbHelper;
    SQLiteDatabase database;

    public PhongTroDataSource(Context context) {
        this.context = context;
        this.dbHelper = DBHelper.getInstance(context);
    }

    public PhongTroDataSource open() throws SQLException {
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

    public long them(PhongTro pt) {
        if (kiemTraSoPhongTonTai(pt.getIdQuanLy(), pt.getSoPhong(), 0)) return -1;
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_PHONGTRO_ID_QUAN_LY, pt.getIdQuanLy());
        values.put(DBHelper.FIELD_PHONGTRO_SO_PHONG, pt.getSoPhong());
        values.put(DBHelper.FIELD_PHONGTRO_GIA_THUE_GOC, pt.getGiaThueGoc());
        values.put(DBHelper.FIELD_PHONGTRO_DIEN_TICH, pt.getDienTich());
        values.put(DBHelper.FIELD_PHONGTRO_SUC_CHUA_TOI_DA, pt.getSucChuaToiDa());
        values.put(DBHelper.FIELD_PHONGTRO_TRANG_THAI, pt.getTrangThai() != null ? pt.getTrangThai() : "TRONG");
        values.put(DBHelper.FIELD_PHONGTRO_GHI_CHU, pt.getGhiChu());
        return db.insertWithOnConflict(DBHelper.TABLE_PHONGTRO, null, values, SQLiteDatabase.CONFLICT_IGNORE);
    }

    public boolean capNhat(PhongTro pt) {
        if (kiemTraSoPhongTonTai(pt.getIdQuanLy(), pt.getSoPhong(), pt.getId())) return false;
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_PHONGTRO_SO_PHONG, pt.getSoPhong());
        values.put(DBHelper.FIELD_PHONGTRO_GIA_THUE_GOC, pt.getGiaThueGoc());
        values.put(DBHelper.FIELD_PHONGTRO_DIEN_TICH, pt.getDienTich());
        values.put(DBHelper.FIELD_PHONGTRO_SUC_CHUA_TOI_DA, pt.getSucChuaToiDa());
        values.put(DBHelper.FIELD_PHONGTRO_TRANG_THAI, pt.getTrangThai());
        values.put(DBHelper.FIELD_PHONGTRO_GHI_CHU, pt.getGhiChu());
        return db.update(DBHelper.TABLE_PHONGTRO, values,
                DBHelper.FIELD_PHONGTRO_ID + " = ? AND " + DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ?",
                new String[]{String.valueOf(pt.getId()), String.valueOf(pt.getIdQuanLy())}) > 0;
    }

    public boolean xoa(int id, int idQuanLy) {
        if (coHopDongHieuLuc(id)) return false;
        SQLiteDatabase db = getDb();
        return db.delete(DBHelper.TABLE_PHONGTRO,
                DBHelper.FIELD_PHONGTRO_ID + " = ? AND " + DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ?",
                new String[]{String.valueOf(id), String.valueOf(idQuanLy)}) > 0;
    }

    public boolean kiemTraSoPhongTonTai(int idQuanLy, String soPhong, int excludeId) {
        SQLiteDatabase db = getDb();
        Cursor cursor;
        if (excludeId > 0) {
            cursor = db.query(DBHelper.TABLE_PHONGTRO, new String[]{DBHelper.FIELD_PHONGTRO_ID},
                    DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ? AND LOWER(" + DBHelper.FIELD_PHONGTRO_SO_PHONG + ") = LOWER(?) AND " + DBHelper.FIELD_PHONGTRO_ID + " != ?",
                    new String[]{String.valueOf(idQuanLy), soPhong.trim(), String.valueOf(excludeId)},
                    null, null, null);
        } else {
            cursor = db.query(DBHelper.TABLE_PHONGTRO, new String[]{DBHelper.FIELD_PHONGTRO_ID},
                    DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ? AND LOWER(" + DBHelper.FIELD_PHONGTRO_SO_PHONG + ") = LOWER(?)",
                    new String[]{String.valueOf(idQuanLy), soPhong.trim()},
                    null, null, null);
        }
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    public boolean coHopDongHieuLuc(int idPhong) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery("SELECT " + DBHelper.FIELD_HOPDONG_ID + " FROM " + DBHelper.TABLE_HOPDONG +
                        " WHERE " + DBHelper.FIELD_HOPDONG_ID_PHONG + " = ? AND " + DBHelper.FIELD_HOPDONG_TRANG_THAI + " = 'HIEU_LUC'",
                new String[]{String.valueOf(idPhong)});
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    public PhongTro layTheoId(int id) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_PHONGTRO, null,
                DBHelper.FIELD_PHONGTRO_ID + " = ?", new String[]{String.valueOf(id)}, null, null, null);
        PhongTro pt = null;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                pt = cursorToPhongTro(cursor);
            }
            cursor.close();
        }
        return pt;
    }

    public PhongTro layTheoId(int id, int idQuanLy) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_PHONGTRO, null,
                DBHelper.FIELD_PHONGTRO_ID + " = ? AND " + DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ?",
                new String[]{String.valueOf(id), String.valueOf(idQuanLy)}, null, null, null);
        PhongTro pt = null;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                pt = cursorToPhongTro(cursor);
            }
            cursor.close();
        }
        return pt;
    }

    public List<PhongTro> layTatCa(int idQuanLy) {
        List<PhongTro> list = new ArrayList<>();
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_PHONGTRO, null,
                DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ?", new String[]{String.valueOf(idQuanLy)},
                null, null, DBHelper.FIELD_PHONGTRO_SO_PHONG + " ASC");
        if (cursor != null) {
            while (cursor.moveToNext()) {
                list.add(cursorToPhongTro(cursor));
            }
            cursor.close();
        }
        return list;
    }

    public List<PhongTro> layTatCaPhong() {
        List<PhongTro> list = new ArrayList<>();
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_PHONGTRO, null,
                null, null,
                null, null, DBHelper.FIELD_PHONGTRO_SO_PHONG + " ASC");
        if (cursor != null) {
            while (cursor.moveToNext()) {
                list.add(cursorToPhongTro(cursor));
            }
            cursor.close();
        }
        return list;
    }

    public List<PhongTro> layTatCaPhongTrong() {
        List<PhongTro> list = new ArrayList<>();
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_PHONGTRO, null,
                DBHelper.FIELD_PHONGTRO_TRANG_THAI + " = ?",
                new String[]{"TRONG"},
                null, null, DBHelper.FIELD_PHONGTRO_SO_PHONG + " ASC");
        if (cursor != null) {
            while (cursor.moveToNext()) {
                list.add(cursorToPhongTro(cursor));
            }
            cursor.close();
        }
        return list;
    }

    public List<PhongTro> layTheoTrangThai(int idQuanLy, String trangThai) {
        List<PhongTro> list = new ArrayList<>();
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_PHONGTRO, null,
                DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ? AND " + DBHelper.FIELD_PHONGTRO_TRANG_THAI + " = ?",
                new String[]{String.valueOf(idQuanLy), trangThai},
                null, null, DBHelper.FIELD_PHONGTRO_SO_PHONG + " ASC");
        if (cursor != null) {
            while (cursor.moveToNext()) {
                list.add(cursorToPhongTro(cursor));
            }
            cursor.close();
        }
        return list;
    }

    public int demTheoTrangThai(int idQuanLy, String trangThai) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " + DBHelper.TABLE_PHONGTRO + " WHERE " + DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ? AND " + DBHelper.FIELD_PHONGTRO_TRANG_THAI + " = ?",
                new String[]{String.valueOf(idQuanLy), trangThai});
        int count = 0;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
            cursor.close();
        }
        return count;
    }

    public int demTatCa(int idQuanLy) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " + DBHelper.TABLE_PHONGTRO + " WHERE " + DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ?",
                new String[]{String.valueOf(idQuanLy)});
        int count = 0;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
            cursor.close();
        }
        return count;
    }

    public int demTongPhong(int idQuanLy) {
        return demTatCa(idQuanLy);
    }

    public int demPhongTheoTrangThai(int idQuanLy, String trangThai) {
        return demTheoTrangThai(idQuanLy, trangThai);
    }

    public boolean capNhatTrangThai(int idPhong, String trangThai) {
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_PHONGTRO_TRANG_THAI, trangThai);
        return db.update(DBHelper.TABLE_PHONGTRO, values, DBHelper.FIELD_PHONGTRO_ID + " = ?",
                new String[]{String.valueOf(idPhong)}) > 0;
    }

    private PhongTro cursorToPhongTro(Cursor cursor) {
        PhongTro pt = new PhongTro();
        pt.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_ID)));
        pt.setIdQuanLy(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_ID_QUAN_LY)));
        pt.setSoPhong(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_SO_PHONG)));
        pt.setGiaThueGoc(cursor.getDouble(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_GIA_THUE_GOC)));
        pt.setDienTich(cursor.getDouble(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_DIEN_TICH)));
        pt.setSucChuaToiDa(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_SUC_CHUA_TOI_DA)));
        pt.setTrangThai(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_TRANG_THAI)));
        pt.setGhiChu(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_GHI_CHU)));
        return pt;
    }
}
