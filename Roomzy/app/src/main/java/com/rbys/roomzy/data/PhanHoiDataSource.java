package com.rbys.roomzy.data;

import com.rbys.roomzy.model.*;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class PhanHoiDataSource {

    Context context;
    DBHelper dbHelper;
    SQLiteDatabase database;

    public PhanHoiDataSource(Context context) {
        this.context = context;
        this.dbHelper = DBHelper.getInstance(context);
    }

    public PhanHoiDataSource open() throws SQLException {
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

    public long them(PhanHoi ph) {
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_PHANHOI_ID_PHONG, ph.getIdPhong());
        values.put(DBHelper.FIELD_PHANHOI_ID_KHACH_THUE, ph.getIdKhachThue());
        values.put(DBHelper.FIELD_PHANHOI_TIEU_DE, ph.getTieuDe());
        values.put(DBHelper.FIELD_PHANHOI_NOI_DUNG, ph.getNoiDung());
        values.put(DBHelper.FIELD_PHANHOI_HINH_ANH, ph.getHinhAnh());
        values.put(DBHelper.FIELD_PHANHOI_NGAY_GUI, ph.getNgayGui());
        values.put(DBHelper.FIELD_PHANHOI_TRANG_THAI_XU_LY, "CHO_XU_LY");
        return db.insert(DBHelper.TABLE_PHANHOI, null, values);
    }

    public boolean capNhatTrangThai(int id, String trangThai) {
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_PHANHOI_TRANG_THAI_XU_LY, trangThai);
        return db.update(DBHelper.TABLE_PHANHOI, values, DBHelper.FIELD_PHANHOI_ID + " = ?",
                new String[]{String.valueOf(id)}) > 0;
    }

    public List<PhanHoi> layTatCaTheoQuanLy(int idQuanLy) {
        List<PhanHoi> list = new ArrayList<>();
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT ph.*, p." + DBHelper.FIELD_PHONGTRO_SO_PHONG + ", k." + DBHelper.FIELD_KHACHTHUE_HO_VA_TEN + " FROM " + DBHelper.TABLE_PHANHOI + " ph " +
                        "LEFT JOIN " + DBHelper.TABLE_PHONGTRO + " p ON ph." + DBHelper.FIELD_PHANHOI_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                        "LEFT JOIN " + DBHelper.TABLE_KHACHTHUE + " k ON ph." + DBHelper.FIELD_PHANHOI_ID_KHACH_THUE + " = k." + DBHelper.FIELD_KHACHTHUE_ID + " " +
                        "WHERE p." + DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ? ORDER BY ph." + DBHelper.FIELD_PHANHOI_NGAY_GUI + " DESC",
                new String[]{String.valueOf(idQuanLy)});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                PhanHoi ph = cursorToPhanHoi(cursor);
                int idxRoom = cursor.getColumnIndex(DBHelper.FIELD_PHONGTRO_SO_PHONG);
                if (idxRoom != -1 && !cursor.isNull(idxRoom)) {
                    ph.setTenPhong(cursor.getString(idxRoom));
                }
                int idxTenant = cursor.getColumnIndex(DBHelper.FIELD_KHACHTHUE_HO_VA_TEN);
                if (idxTenant != -1 && !cursor.isNull(idxTenant)) {
                    ph.setTenKhachThue(cursor.getString(idxTenant));
                }
                list.add(ph);
            }
            cursor.close();
        }
        return list;
    }

    public List<PhanHoi> layTheoKhachThue(int idKhachThue) {
        List<PhanHoi> list = new ArrayList<>();
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT ph.*, p." + DBHelper.FIELD_PHONGTRO_SO_PHONG + ", k." + DBHelper.FIELD_KHACHTHUE_HO_VA_TEN + " FROM " + DBHelper.TABLE_PHANHOI + " ph " +
                        "LEFT JOIN " + DBHelper.TABLE_PHONGTRO + " p ON ph." + DBHelper.FIELD_PHANHOI_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                        "LEFT JOIN " + DBHelper.TABLE_KHACHTHUE + " k ON ph." + DBHelper.FIELD_PHANHOI_ID_KHACH_THUE + " = k." + DBHelper.FIELD_KHACHTHUE_ID + " " +
                        "WHERE ph." + DBHelper.FIELD_PHANHOI_ID_KHACH_THUE + " = ? ORDER BY ph." + DBHelper.FIELD_PHANHOI_NGAY_GUI + " DESC",
                new String[]{String.valueOf(idKhachThue)});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                PhanHoi ph = cursorToPhanHoi(cursor);
                int idxRoom = cursor.getColumnIndex(DBHelper.FIELD_PHONGTRO_SO_PHONG);
                if (idxRoom != -1 && !cursor.isNull(idxRoom)) {
                    ph.setTenPhong(cursor.getString(idxRoom));
                }
                int idxTenant = cursor.getColumnIndex(DBHelper.FIELD_KHACHTHUE_HO_VA_TEN);
                if (idxTenant != -1 && !cursor.isNull(idxTenant)) {
                    ph.setTenKhachThue(cursor.getString(idxTenant));
                }
                list.add(ph);
            }
            cursor.close();
        }
        return list;
    }

    public int demChuaXuLy(int idQuanLy) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " + DBHelper.TABLE_PHANHOI + " ph " +
                        "INNER JOIN " + DBHelper.TABLE_PHONGTRO + " p ON ph." + DBHelper.FIELD_PHANHOI_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                        "WHERE p." + DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ? AND ph." + DBHelper.FIELD_PHANHOI_TRANG_THAI_XU_LY + " = 'CHO_XU_LY'",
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

    public int demChoXuLy(int idQuanLy) {
        return demChuaXuLy(idQuanLy);
    }

    private PhanHoi cursorToPhanHoi(Cursor cursor) {
        PhanHoi ph = new PhanHoi();
        ph.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHANHOI_ID)));
        ph.setIdPhong(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHANHOI_ID_PHONG)));
        ph.setIdKhachThue(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHANHOI_ID_KHACH_THUE)));
        ph.setTieuDe(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHANHOI_TIEU_DE)));
        ph.setNoiDung(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHANHOI_NOI_DUNG)));
        int imgIdx = cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHANHOI_HINH_ANH);
        if (!cursor.isNull(imgIdx)) ph.setHinhAnh(cursor.getString(imgIdx));
        ph.setNgayGui(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHANHOI_NGAY_GUI)));
        ph.setTrangThaiXuLy(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHANHOI_TRANG_THAI_XU_LY)));
        return ph;
    }
}
