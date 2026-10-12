package com.rbys.roomzy.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.rbys.roomzy.database.DatabaseHelper;
import com.rbys.roomzy.model.ChiTietHoaDon;
import com.rbys.roomzy.model.HoaDon;

import java.util.ArrayList;
import java.util.List;

public class HoaDonDAO {

    private final DatabaseHelper dbHelper;

    public HoaDonDAO(Context context) {
        dbHelper = DatabaseHelper.getInstance(context);
    }

    public long them(HoaDon hd) {
        if (kiemTraHoaDonTonTai(hd.getIdHopDong(), hd.getThangNam(), 0)) return -1;
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("id_hop_dong", hd.getIdHopDong());
        values.put("thang_nam", hd.getThangNam());
        values.put("tong_tien", hd.getTongTien());
        values.put("trang_thai_thanh_toan", "CHUA_THU");
        values.put("chi_so_dien_cu", hd.getChiSoDienCu());
        values.put("chi_so_dien_moi", hd.getChiSoDienMoi());
        values.put("chi_so_nuoc_cu", hd.getChiSoNuocCu());
        values.put("chi_so_nuoc_moi", hd.getChiSoNuocMoi());
        return db.insertWithOnConflict("hoadon", null, values, SQLiteDatabase.CONFLICT_IGNORE);
    }

    public long themChiTiet(ChiTietHoaDon ct) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("id_hoa_don", ct.getIdHoaDon());
        values.put("id_dich_vu", ct.getIdDichVu());
        values.put("so_luong", ct.getSoLuong());
        values.put("thanh_tien", ct.getThanhTien());
        return db.insertWithOnConflict("chitiethoadon", null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public boolean kiemTraHoaDonTonTai(int idHopDong, String thangNam, int excludeId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor;
        if (excludeId > 0) {
            cursor = db.query("hoadon", new String[]{"id"},
                    "id_hop_dong = ? AND thang_nam = ? AND id != ?",
                    new String[]{String.valueOf(idHopDong), thangNam.trim(), String.valueOf(excludeId)},
                    null, null, null);
        } else {
            cursor = db.query("hoadon", new String[]{"id"},
                    "id_hop_dong = ? AND thang_nam = ?",
                    new String[]{String.valueOf(idHopDong), thangNam.trim()},
                    null, null, null);
        }
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    public boolean capNhatTongTien(int idHoaDon, double tongTien) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("tong_tien", tongTien);
        return db.update("hoadon", values, "id = ?",
                new String[]{String.valueOf(idHoaDon)}) > 0;
    }

    public boolean xacNhanThanhToan(int idHoaDon) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("trang_thai_thanh_toan", "DA_THU");
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault());
        values.put("ngay_thanh_toan", sdf.format(new java.util.Date()));
        return db.update("hoadon", values, "id = ?",
                new String[]{String.valueOf(idHoaDon)}) > 0;
    }

    public List<HoaDon> layTatCaTheoQuanLy(int idQuanLy) {
        List<HoaDon> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT hd.*, p.so_phong, k.ho_va_ten FROM hoadon hd " +
                        "INNER JOIN hopdong hdong ON hd.id_hop_dong = hdong.id " +
                        "INNER JOIN phongtro p ON hdong.id_phong = p.id " +
                        "INNER JOIN khachthue k ON hdong.id_khach_thue = k.id " +
                        "WHERE p.id_quan_ly = ? ORDER BY hd.thang_nam DESC, p.so_phong ASC",
                new String[]{String.valueOf(idQuanLy)});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                HoaDon hd = cursorToHoaDon(cursor);
                hd.setTenPhong(cursor.getString(cursor.getColumnIndexOrThrow("so_phong")));
                hd.setTenKhachThue(cursor.getString(cursor.getColumnIndexOrThrow("ho_va_ten")));
                list.add(hd);
            }
            cursor.close();
        }
        return list;
    }

    public List<HoaDon> layTheoHopDong(int idHopDong) {
        List<HoaDon> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT hd.*, p.so_phong, k.ho_va_ten FROM hoadon hd " +
                        "INNER JOIN hopdong hdong ON hd.id_hop_dong = hdong.id " +
                        "INNER JOIN phongtro p ON hdong.id_phong = p.id " +
                        "INNER JOIN khachthue k ON hdong.id_khach_thue = k.id " +
                        "WHERE hd.id_hop_dong = ? ORDER BY hd.thang_nam DESC",
                new String[]{String.valueOf(idHopDong)});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                HoaDon hd = cursorToHoaDon(cursor);
                hd.setTenPhong(cursor.getString(cursor.getColumnIndexOrThrow("so_phong")));
                hd.setTenKhachThue(cursor.getString(cursor.getColumnIndexOrThrow("ho_va_ten")));
                list.add(hd);
            }
            cursor.close();
        }
        return list;
    }

    public HoaDon layTheoId(int id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT hd.*, p.so_phong, k.ho_va_ten FROM hoadon hd " +
                        "INNER JOIN hopdong hdong ON hd.id_hop_dong = hdong.id " +
                        "INNER JOIN phongtro p ON hdong.id_phong = p.id " +
                        "INNER JOIN khachthue k ON hdong.id_khach_thue = k.id " +
                        "WHERE hd.id = ?",
                new String[]{String.valueOf(id)});
        HoaDon hd = null;
        if (cursor != null && cursor.moveToFirst()) {
            hd = cursorToHoaDon(cursor);
            hd.setTenPhong(cursor.getString(cursor.getColumnIndexOrThrow("so_phong")));
            hd.setTenKhachThue(cursor.getString(cursor.getColumnIndexOrThrow("ho_va_ten")));
            cursor.close();
        }
        return hd;
    }

    public List<ChiTietHoaDon> layChiTiet(int idHoaDon) {
        List<ChiTietHoaDon> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT ct.*, dv.ten_dich_vu, dv.don_vi_tinh, dv.don_gia FROM chitiethoadon ct " +
                        "INNER JOIN dichvu dv ON ct.id_dich_vu = dv.id " +
                        "WHERE ct.id_hoa_don = ?",
                new String[]{String.valueOf(idHoaDon)});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                ChiTietHoaDon ct = new ChiTietHoaDon();
                ct.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                ct.setIdHoaDon(cursor.getInt(cursor.getColumnIndexOrThrow("id_hoa_don")));
                ct.setIdDichVu(cursor.getInt(cursor.getColumnIndexOrThrow("id_dich_vu")));
                ct.setSoLuong(cursor.getDouble(cursor.getColumnIndexOrThrow("so_luong")));
                ct.setThanhTien(cursor.getDouble(cursor.getColumnIndexOrThrow("thanh_tien")));
                ct.setTenDichVu(cursor.getString(cursor.getColumnIndexOrThrow("ten_dich_vu")));
                ct.setDonViTinh(cursor.getString(cursor.getColumnIndexOrThrow("don_vi_tinh")));
                ct.setDonGia(cursor.getDouble(cursor.getColumnIndexOrThrow("don_gia")));
                list.add(ct);
            }
            cursor.close();
        }
        return list;
    }

    public int demChuaThu(int idQuanLy) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM hoadon hd " +
                        "INNER JOIN hopdong hdong ON hd.id_hop_dong = hdong.id " +
                        "INNER JOIN phongtro p ON hdong.id_phong = p.id " +
                        "WHERE p.id_quan_ly = ? AND hd.trang_thai_thanh_toan = 'CHUA_THU'",
                new String[]{String.valueOf(idQuanLy)});
        int count = 0;
        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0);
            cursor.close();
        }
        return count;
    }

    public double tongDoanhThu(int idQuanLy, String thangNam) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT COALESCE(SUM(hd.tong_tien), 0) FROM hoadon hd " +
                        "INNER JOIN hopdong hdong ON hd.id_hop_dong = hdong.id " +
                        "INNER JOIN phongtro p ON hdong.id_phong = p.id " +
                        "WHERE p.id_quan_ly = ? AND hd.trang_thai_thanh_toan = 'DA_THU' " +
                        "AND hd.thang_nam = ?",
                new String[]{String.valueOf(idQuanLy), thangNam});
        double total = 0;
        if (cursor != null && cursor.moveToFirst()) {
            total = cursor.getDouble(0);
            cursor.close();
        }
        return total;
    }

    public double tongDoanhThuTatCa(int idQuanLy) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT COALESCE(SUM(hd.tong_tien), 0) FROM hoadon hd " +
                        "INNER JOIN hopdong hdong ON hd.id_hop_dong = hdong.id " +
                        "INNER JOIN phongtro p ON hdong.id_phong = p.id " +
                        "WHERE p.id_quan_ly = ? AND hd.trang_thai_thanh_toan = 'DA_THU'",
                new String[]{String.valueOf(idQuanLy)});
        double total = 0;
        if (cursor != null && cursor.moveToFirst()) {
            total = cursor.getDouble(0);
            cursor.close();
        }
        return total;
    }

    public int demHoaDonChuaThu(int idQuanLy) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM hoadon hd " +
                        "INNER JOIN hopdong hdong ON hd.id_hop_dong = hdong.id " +
                        "INNER JOIN phongtro p ON hdong.id_phong = p.id " +
                        "WHERE p.id_quan_ly = ? AND hd.trang_thai_thanh_toan = 'CHUA_THU'",
                new String[]{String.valueOf(idQuanLy)});
        int count = 0;
        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0);
            cursor.close();
        }
        return count;
    }

    public HoaDon layHoaDonCuoiCungTheoPhong(int idPhong) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT hd.* FROM hoadon hd " +
                        "INNER JOIN hopdong hdong ON hd.id_hop_dong = hdong.id " +
                        "WHERE hdong.id_phong = ? ORDER BY hd.thang_nam DESC LIMIT 1",
                new String[]{String.valueOf(idPhong)});
        HoaDon hd = null;
        if (cursor != null && cursor.moveToFirst()) {
            hd = cursorToHoaDon(cursor);
            cursor.close();
        }
        return hd;
    }

    private HoaDon cursorToHoaDon(Cursor cursor) {
        HoaDon hd = new HoaDon();
        hd.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
        hd.setIdHopDong(cursor.getInt(cursor.getColumnIndexOrThrow("id_hop_dong")));
        hd.setThangNam(cursor.getString(cursor.getColumnIndexOrThrow("thang_nam")));
        hd.setTongTien(cursor.getDouble(cursor.getColumnIndexOrThrow("tong_tien")));
        hd.setTrangThaiThanhToan(cursor.getString(cursor.getColumnIndexOrThrow("trang_thai_thanh_toan")));
        int ngayIdx = cursor.getColumnIndexOrThrow("ngay_thanh_toan");
        if (!cursor.isNull(ngayIdx)) hd.setNgayThanhToan(cursor.getString(ngayIdx));
        hd.setChiSoDienCu(cursor.getDouble(cursor.getColumnIndexOrThrow("chi_so_dien_cu")));
        hd.setChiSoDienMoi(cursor.getDouble(cursor.getColumnIndexOrThrow("chi_so_dien_moi")));
        hd.setChiSoNuocCu(cursor.getDouble(cursor.getColumnIndexOrThrow("chi_so_nuoc_cu")));
        hd.setChiSoNuocMoi(cursor.getDouble(cursor.getColumnIndexOrThrow("chi_so_nuoc_moi")));
        return hd;
    }
}
