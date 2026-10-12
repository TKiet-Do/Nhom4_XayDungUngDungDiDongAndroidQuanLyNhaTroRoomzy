package com.rbys.roomzy.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.rbys.roomzy.database.DatabaseHelper;
import com.rbys.roomzy.model.PhanHoi;

import java.util.ArrayList;
import java.util.List;

public class PhanHoiDAO {

    private final DatabaseHelper dbHelper;

    public PhanHoiDAO(Context context) {
        dbHelper = DatabaseHelper.getInstance(context);
    }

    public long them(PhanHoi ph) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("id_phong", ph.getIdPhong());
        values.put("id_khach_thue", ph.getIdKhachThue());
        values.put("tieu_de", ph.getTieuDe());
        values.put("noi_dung", ph.getNoiDung());
        values.put("hinh_anh", ph.getHinhAnh());
        values.put("ngay_gui", ph.getNgayGui());
        values.put("trang_thai_xu_ly", "CHO_XU_LY");
        return db.insert("phanhoi", null, values);
    }

    public boolean capNhatTrangThai(int id, String trangThai) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("trang_thai_xu_ly", trangThai);
        return db.update("phanhoi", values, "id = ?",
                new String[]{String.valueOf(id)}) > 0;
    }

    public List<PhanHoi> layTatCaTheoQuanLy(int idQuanLy) {
        List<PhanHoi> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT ph.*, p.so_phong, k.ho_va_ten FROM phanhoi ph " +
                        "INNER JOIN phongtro p ON ph.id_phong = p.id " +
                        "INNER JOIN khachthue k ON ph.id_khach_thue = k.id " +
                        "WHERE p.id_quan_ly = ? ORDER BY ph.ngay_gui DESC",
                new String[]{String.valueOf(idQuanLy)});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                PhanHoi ph = cursorToPhanHoi(cursor);
                ph.setTenPhong(cursor.getString(cursor.getColumnIndexOrThrow("so_phong")));
                ph.setTenKhachThue(cursor.getString(cursor.getColumnIndexOrThrow("ho_va_ten")));
                list.add(ph);
            }
            cursor.close();
        }
        return list;
    }

    public List<PhanHoi> layTheoKhachThue(int idKhachThue) {
        List<PhanHoi> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT ph.*, p.so_phong, k.ho_va_ten FROM phanhoi ph " +
                        "INNER JOIN phongtro p ON ph.id_phong = p.id " +
                        "INNER JOIN khachthue k ON ph.id_khach_thue = k.id " +
                        "WHERE ph.id_khach_thue = ? ORDER BY ph.ngay_gui DESC",
                new String[]{String.valueOf(idKhachThue)});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                PhanHoi ph = cursorToPhanHoi(cursor);
                ph.setTenPhong(cursor.getString(cursor.getColumnIndexOrThrow("so_phong")));
                ph.setTenKhachThue(cursor.getString(cursor.getColumnIndexOrThrow("ho_va_ten")));
                list.add(ph);
            }
            cursor.close();
        }
        return list;
    }

    public int demChuaXuLy(int idQuanLy) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM phanhoi ph " +
                        "INNER JOIN phongtro p ON ph.id_phong = p.id " +
                        "WHERE p.id_quan_ly = ? AND ph.trang_thai_xu_ly = 'CHO_XU_LY'",
                new String[]{String.valueOf(idQuanLy)});
        int count = 0;
        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0);
            cursor.close();
        }
        return count;
    }

    public int demChoXuLy(int idQuanLy) {
        return demChuaXuLy(idQuanLy);
    }

    private PhanHoi cursorToPhanHoi(Cursor cursor) {
        PhanHoi ph = new PhanHoi();
        ph.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
        ph.setIdPhong(cursor.getInt(cursor.getColumnIndexOrThrow("id_phong")));
        ph.setIdKhachThue(cursor.getInt(cursor.getColumnIndexOrThrow("id_khach_thue")));
        ph.setTieuDe(cursor.getString(cursor.getColumnIndexOrThrow("tieu_de")));
        ph.setNoiDung(cursor.getString(cursor.getColumnIndexOrThrow("noi_dung")));
        int imgIdx = cursor.getColumnIndexOrThrow("hinh_anh");
        if (!cursor.isNull(imgIdx)) ph.setHinhAnh(cursor.getString(imgIdx));
        ph.setNgayGui(cursor.getString(cursor.getColumnIndexOrThrow("ngay_gui")));
        ph.setTrangThaiXuLy(cursor.getString(cursor.getColumnIndexOrThrow("trang_thai_xu_ly")));
        return ph;
    }
}
