package com.rbys.roomzy.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.rbys.roomzy.database.DatabaseHelper;
import com.rbys.roomzy.model.PhongTro;

import java.util.ArrayList;
import java.util.List;

public class PhongTroDAO {

    private final DatabaseHelper dbHelper;

    public PhongTroDAO(Context context) {
        dbHelper = DatabaseHelper.getInstance(context);
    }

    public long them(PhongTro pt) {
        if (kiemTraSoPhongTonTai(pt.getIdQuanLy(), pt.getSoPhong(), 0)) return -1;
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("id_quan_ly", pt.getIdQuanLy());
        values.put("so_phong", pt.getSoPhong());
        values.put("gia_thue_goc", pt.getGiaThueGoc());
        values.put("dien_tich", pt.getDienTich());
        values.put("suc_chua_toi_da", pt.getSucChuaToiDa());
        values.put("trang_thai", pt.getTrangThai() != null ? pt.getTrangThai() : "TRONG");
        values.put("ghi_chu", pt.getGhiChu());
        return db.insertWithOnConflict("phongtro", null, values, SQLiteDatabase.CONFLICT_IGNORE);
    }

    public boolean capNhat(PhongTro pt) {
        if (kiemTraSoPhongTonTai(pt.getIdQuanLy(), pt.getSoPhong(), pt.getId())) return false;
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("so_phong", pt.getSoPhong());
        values.put("gia_thue_goc", pt.getGiaThueGoc());
        values.put("dien_tich", pt.getDienTich());
        values.put("suc_chua_toi_da", pt.getSucChuaToiDa());
        values.put("trang_thai", pt.getTrangThai());
        values.put("ghi_chu", pt.getGhiChu());
        return db.update("phongtro", values, "id = ? AND id_quan_ly = ?",
                new String[]{String.valueOf(pt.getId()), String.valueOf(pt.getIdQuanLy())}) > 0;
    }

    public boolean xoa(int id, int idQuanLy) {
        if (coHopDongHieuLuc(id)) return false;
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        return db.delete("phongtro", "id = ? AND id_quan_ly = ?",
                new String[]{String.valueOf(id), String.valueOf(idQuanLy)}) > 0;
    }

    public boolean kiemTraSoPhongTonTai(int idQuanLy, String soPhong, int excludeId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor;
        if (excludeId > 0) {
            cursor = db.query("phongtro", new String[]{"id"},
                    "id_quan_ly = ? AND LOWER(so_phong) = LOWER(?) AND id != ?",
                    new String[]{String.valueOf(idQuanLy), soPhong.trim(), String.valueOf(excludeId)},
                    null, null, null);
        } else {
            cursor = db.query("phongtro", new String[]{"id"},
                    "id_quan_ly = ? AND LOWER(so_phong) = LOWER(?)",
                    new String[]{String.valueOf(idQuanLy), soPhong.trim()},
                    null, null, null);
        }
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    public boolean coHopDongHieuLuc(int idPhong) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT id FROM hopdong WHERE id_phong = ? AND trang_thai = 'HIEU_LUC'",
                new String[]{String.valueOf(idPhong)});
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    public PhongTro layTheoId(int id, int idQuanLy) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("phongtro", null,
                "id = ? AND id_quan_ly = ?",
                new String[]{String.valueOf(id), String.valueOf(idQuanLy)}, null, null, null);
        PhongTro pt = null;
        if (cursor != null && cursor.moveToFirst()) {
            pt = cursorToPhongTro(cursor);
            cursor.close();
        }
        return pt;
    }

    public List<PhongTro> layTatCa(int idQuanLy) {
        List<PhongTro> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("phongtro", null,
                "id_quan_ly = ?", new String[]{String.valueOf(idQuanLy)},
                null, null, "so_phong ASC");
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
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("phongtro", null,
                "id_quan_ly = ? AND trang_thai = ?",
                new String[]{String.valueOf(idQuanLy), trangThai},
                null, null, "so_phong ASC");
        if (cursor != null) {
            while (cursor.moveToNext()) {
                list.add(cursorToPhongTro(cursor));
            }
            cursor.close();
        }
        return list;
    }

    public int demTheoTrangThai(int idQuanLy, String trangThai) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM phongtro WHERE id_quan_ly = ? AND trang_thai = ?",
                new String[]{String.valueOf(idQuanLy), trangThai});
        int count = 0;
        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0);
            cursor.close();
        }
        return count;
    }

    public int demTatCa(int idQuanLy) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM phongtro WHERE id_quan_ly = ?",
                new String[]{String.valueOf(idQuanLy)});
        int count = 0;
        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0);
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
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("trang_thai", trangThai);
        return db.update("phongtro", values, "id = ?",
                new String[]{String.valueOf(idPhong)}) > 0;
    }

    private PhongTro cursorToPhongTro(Cursor cursor) {
        PhongTro pt = new PhongTro();
        pt.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
        pt.setIdQuanLy(cursor.getInt(cursor.getColumnIndexOrThrow("id_quan_ly")));
        pt.setSoPhong(cursor.getString(cursor.getColumnIndexOrThrow("so_phong")));
        pt.setGiaThueGoc(cursor.getDouble(cursor.getColumnIndexOrThrow("gia_thue_goc")));
        pt.setDienTich(cursor.getDouble(cursor.getColumnIndexOrThrow("dien_tich")));
        pt.setSucChuaToiDa(cursor.getInt(cursor.getColumnIndexOrThrow("suc_chua_toi_da")));
        pt.setTrangThai(cursor.getString(cursor.getColumnIndexOrThrow("trang_thai")));
        pt.setGhiChu(cursor.getString(cursor.getColumnIndexOrThrow("ghi_chu")));
        return pt;
    }
}
