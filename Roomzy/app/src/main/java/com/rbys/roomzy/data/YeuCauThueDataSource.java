package com.rbys.roomzy.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.rbys.roomzy.model.YeuCauThue;

import java.util.ArrayList;
import java.util.List;

public class YeuCauThueDataSource {

    Context context;
    DBHelper dbHelper;
    SQLiteDatabase database;

    public YeuCauThueDataSource(Context context) {
        this.context = context;
        this.dbHelper = DBHelper.getInstance(context);
    }

    public YeuCauThueDataSource open() throws SQLException {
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

    public long gui(YeuCauThue yct) {
        if (coYeuCauChoDuyet(yct.getIdPhong(), yct.getIdKhachThue())) {
            return -1;
        }
        if (!phongDangTrong(yct.getIdPhong())) {
            return -2;
        }
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_YCT_ID_PHONG, yct.getIdPhong());
        values.put(DBHelper.FIELD_YCT_ID_KHACH_THUE, yct.getIdKhachThue());
        values.put(DBHelper.FIELD_YCT_NGAY_GUI, yct.getNgayGui());
        values.put(DBHelper.FIELD_YCT_GHI_CHU, yct.getGhiChu());
        values.put(DBHelper.FIELD_YCT_TRANG_THAI, "CHO_DUYET");
        return db.insert(DBHelper.TABLE_YEU_CAU_THUE, null, values);
    }

    public boolean phongDangTrong(int idPhong) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT " + DBHelper.FIELD_PHONGTRO_ID + " FROM " + DBHelper.TABLE_PHONGTRO +
                        " WHERE " + DBHelper.FIELD_PHONGTRO_ID + " = ? AND " + DBHelper.FIELD_PHONGTRO_TRANG_THAI + " = 'TRONG'",
                new String[]{String.valueOf(idPhong)});
        boolean available = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return available;
    }

    public boolean coYeuCauChoDuyet(int idPhong, int idKhachThue) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT " + DBHelper.FIELD_YCT_ID + " FROM " + DBHelper.TABLE_YEU_CAU_THUE +
                        " WHERE " + DBHelper.FIELD_YCT_ID_PHONG + " = ? AND " + DBHelper.FIELD_YCT_ID_KHACH_THUE + " = ? AND " +
                        DBHelper.FIELD_YCT_TRANG_THAI + " = 'CHO_DUYET'",
                new String[]{String.valueOf(idPhong), String.valueOf(idKhachThue)});
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    public List<YeuCauThue> layDanhSachChoQuanLy(int idQuanLy) {
        List<YeuCauThue> list = new ArrayList<>();
        SQLiteDatabase db = getDb();
        String sql = "SELECT y.*, p." + DBHelper.FIELD_PHONGTRO_SO_PHONG + ", p." + DBHelper.FIELD_PHONGTRO_GIA_THUE_GOC + ", p." + DBHelper.FIELD_PHONGTRO_DIEN_TICH + ", " +
                "k." + DBHelper.FIELD_KHACHTHUE_HO_VA_TEN + ", k." + DBHelper.FIELD_KHACHTHUE_SO_DIEN_THOAI + " " +
                "FROM " + DBHelper.TABLE_YEU_CAU_THUE + " y " +
                "INNER JOIN " + DBHelper.TABLE_PHONGTRO + " p ON y." + DBHelper.FIELD_YCT_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                "INNER JOIN " + DBHelper.TABLE_KHACHTHUE + " k ON y." + DBHelper.FIELD_YCT_ID_KHACH_THUE + " = k." + DBHelper.FIELD_KHACHTHUE_ID + " " +
                "WHERE p." + DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ? " +
                "ORDER BY CASE WHEN y." + DBHelper.FIELD_YCT_TRANG_THAI + " = 'CHO_DUYET' THEN 0 ELSE 1 END, y." + DBHelper.FIELD_YCT_ID + " DESC";
        Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(idQuanLy)});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                list.add(cursorToYeuCauThue(cursor));
            }
            cursor.close();
        }
        return list;
    }

    public List<YeuCauThue> layDanhSachCuaKhach(int idKhachThue) {
        List<YeuCauThue> list = new ArrayList<>();
        SQLiteDatabase db = getDb();
        String sql = "SELECT y.*, p." + DBHelper.FIELD_PHONGTRO_SO_PHONG + ", p." + DBHelper.FIELD_PHONGTRO_GIA_THUE_GOC + ", p." + DBHelper.FIELD_PHONGTRO_DIEN_TICH + ", " +
                "k." + DBHelper.FIELD_KHACHTHUE_HO_VA_TEN + ", k." + DBHelper.FIELD_KHACHTHUE_SO_DIEN_THOAI + " " +
                "FROM " + DBHelper.TABLE_YEU_CAU_THUE + " y " +
                "INNER JOIN " + DBHelper.TABLE_PHONGTRO + " p ON y." + DBHelper.FIELD_YCT_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                "INNER JOIN " + DBHelper.TABLE_KHACHTHUE + " k ON y." + DBHelper.FIELD_YCT_ID_KHACH_THUE + " = k." + DBHelper.FIELD_KHACHTHUE_ID + " " +
                "WHERE y." + DBHelper.FIELD_YCT_ID_KHACH_THUE + " = ? " +
                "ORDER BY y." + DBHelper.FIELD_YCT_ID + " DESC";
        Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(idKhachThue)});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                list.add(cursorToYeuCauThue(cursor));
            }
            cursor.close();
        }
        return list;
    }

    public int demChoDuyet(int idQuanLy) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " + DBHelper.TABLE_YEU_CAU_THUE + " y " +
                        "INNER JOIN " + DBHelper.TABLE_PHONGTRO + " p ON y." + DBHelper.FIELD_YCT_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                        "WHERE p." + DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ? AND y." + DBHelper.FIELD_YCT_TRANG_THAI + " = 'CHO_DUYET'",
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

    public boolean capNhatTrangThai(int id, String trangThai) {
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_YCT_TRANG_THAI, trangThai);
        return db.update(DBHelper.TABLE_YEU_CAU_THUE, values, DBHelper.FIELD_YCT_ID + " = ?",
                new String[]{String.valueOf(id)}) > 0;
    }

    public boolean chapNhanYeuCau(int idYeuCau, int idPhong) {
        SQLiteDatabase db = getDb();
        db.beginTransaction();
        try {
            ContentValues acceptValues = new ContentValues();
            acceptValues.put(DBHelper.FIELD_YCT_TRANG_THAI, "DA_CHAP_NHAN");
            int updated = db.update(DBHelper.TABLE_YEU_CAU_THUE, acceptValues,
                    DBHelper.FIELD_YCT_ID + " = ? AND " + DBHelper.FIELD_YCT_TRANG_THAI + " = 'CHO_DUYET'",
                    new String[]{String.valueOf(idYeuCau)});
            if (updated <= 0) {
                return false;
            }
            ContentValues rejectValues = new ContentValues();
            rejectValues.put(DBHelper.FIELD_YCT_TRANG_THAI, "TU_CHOI");
            db.update(DBHelper.TABLE_YEU_CAU_THUE, rejectValues,
                    DBHelper.FIELD_YCT_ID_PHONG + " = ? AND " + DBHelper.FIELD_YCT_ID + " != ? AND " + DBHelper.FIELD_YCT_TRANG_THAI + " = 'CHO_DUYET'",
                    new String[]{String.valueOf(idPhong), String.valueOf(idYeuCau)});
            db.setTransactionSuccessful();
            return true;
        } finally {
            db.endTransaction();
        }
    }

    public boolean huyYeuCau(int idYeuCau, int idKhachThue) {
        SQLiteDatabase db = getDb();
        return db.delete(DBHelper.TABLE_YEU_CAU_THUE,
                DBHelper.FIELD_YCT_ID + " = ? AND " + DBHelper.FIELD_YCT_ID_KHACH_THUE + " = ? AND " + DBHelper.FIELD_YCT_TRANG_THAI + " = 'CHO_DUYET'",
                new String[]{String.valueOf(idYeuCau), String.valueOf(idKhachThue)}) > 0;
    }

    private YeuCauThue cursorToYeuCauThue(Cursor cursor) {
        YeuCauThue yct = new YeuCauThue();
        yct.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_YCT_ID)));
        yct.setIdPhong(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_YCT_ID_PHONG)));
        yct.setIdKhachThue(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_YCT_ID_KHACH_THUE)));
        yct.setNgayGui(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_YCT_NGAY_GUI)));
        yct.setGhiChu(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_YCT_GHI_CHU)));
        yct.setTrangThai(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_YCT_TRANG_THAI)));
        int phongIdx = cursor.getColumnIndex(DBHelper.FIELD_PHONGTRO_SO_PHONG);
        if (phongIdx != -1) yct.setTenPhong(cursor.getString(phongIdx));
        int giaIdx = cursor.getColumnIndex(DBHelper.FIELD_PHONGTRO_GIA_THUE_GOC);
        if (giaIdx != -1) yct.setGiaThuePhong(cursor.getDouble(giaIdx));
        int dtIdx = cursor.getColumnIndex(DBHelper.FIELD_PHONGTRO_DIEN_TICH);
        if (dtIdx != -1) yct.setDienTich(cursor.getDouble(dtIdx));
        int ktIdx = cursor.getColumnIndex(DBHelper.FIELD_KHACHTHUE_HO_VA_TEN);
        if (ktIdx != -1) yct.setTenKhachThue(cursor.getString(ktIdx));
        int sdtIdx = cursor.getColumnIndex(DBHelper.FIELD_KHACHTHUE_SO_DIEN_THOAI);
        if (sdtIdx != -1) yct.setSdtKhachThue(cursor.getString(sdtIdx));
        return yct;
    }
}
