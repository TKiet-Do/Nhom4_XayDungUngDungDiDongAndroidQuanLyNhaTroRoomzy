package com.rbys.roomzy.data;

import com.rbys.roomzy.model.*;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class HoaDonDataSource {

    Context context;
    DBHelper dbHelper;
    SQLiteDatabase database;

    public HoaDonDataSource(Context context) {
        this.context = context;
        this.dbHelper = DBHelper.getInstance(context);
    }

    public HoaDonDataSource open() throws SQLException {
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

    public long them(HoaDon hd) {
        if (kiemTraHoaDonTonTai(hd.getIdHopDong(), hd.getThangNam(), 0)) return -1;
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_HOADON_ID_HOP_DONG, hd.getIdHopDong());
        values.put(DBHelper.FIELD_HOADON_THANG_NAM, hd.getThangNam());
        values.put(DBHelper.FIELD_HOADON_TONG_TIEN, hd.getTongTien());
        values.put(DBHelper.FIELD_HOADON_TRANG_THAI_THANH_TOAN, "CHUA_THU");
        return db.insertWithOnConflict(DBHelper.TABLE_HOADON, null, values, SQLiteDatabase.CONFLICT_IGNORE);
    }

    public long themChiTiet(ChiTietHoaDon ct) {
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_CHITIETHOADON_ID_HOA_DON, ct.getIdHoaDon());
        values.put(DBHelper.FIELD_CHITIETHOADON_ID_DICH_VU, ct.getIdDichVu());
        values.put(DBHelper.FIELD_CHITIETHOADON_SO_LUONG, ct.getSoLuong());
        values.put(DBHelper.FIELD_CHITIETHOADON_THANH_TIEN, ct.getThanhTien());
        values.put(DBHelper.FIELD_CHITIETHOADON_DON_GIA, ct.getDonGia());
        values.put(DBHelper.FIELD_CHITIETHOADON_CHI_SO_CU, ct.getChiSoCu());
        values.put(DBHelper.FIELD_CHITIETHOADON_CHI_SO_MOI, ct.getChiSoMoi());
        return db.insertWithOnConflict(DBHelper.TABLE_CHITIETHOADON, null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public boolean kiemTraHoaDonTonTai(int idHopDong, String thangNam, int excludeId) {
        SQLiteDatabase db = getDb();
        Cursor cursor;
        if (excludeId > 0) {
            cursor = db.query(DBHelper.TABLE_HOADON, new String[]{DBHelper.FIELD_HOADON_ID},
                    DBHelper.FIELD_HOADON_ID_HOP_DONG + " = ? AND " + DBHelper.FIELD_HOADON_THANG_NAM + " = ? AND " + DBHelper.FIELD_HOADON_ID + " != ?",
                    new String[]{String.valueOf(idHopDong), thangNam.trim(), String.valueOf(excludeId)},
                    null, null, null);
        } else {
            cursor = db.query(DBHelper.TABLE_HOADON, new String[]{DBHelper.FIELD_HOADON_ID},
                    DBHelper.FIELD_HOADON_ID_HOP_DONG + " = ? AND " + DBHelper.FIELD_HOADON_THANG_NAM + " = ?",
                    new String[]{String.valueOf(idHopDong), thangNam.trim()},
                    null, null, null);
        }
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    public boolean capNhatTongTien(int idHoaDon, double tongTien) {
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_HOADON_TONG_TIEN, tongTien);
        return db.update(DBHelper.TABLE_HOADON, values, DBHelper.FIELD_HOADON_ID + " = ?",
                new String[]{String.valueOf(idHoaDon)}) > 0;
    }

    public boolean xacNhanThanhToan(int idHoaDon) {
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_HOADON_TRANG_THAI_THANH_TOAN, "DA_THU");
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault());
        values.put(DBHelper.FIELD_HOADON_NGAY_THANH_TOAN, sdf.format(new java.util.Date()));
        return db.update(DBHelper.TABLE_HOADON, values, DBHelper.FIELD_HOADON_ID + " = ?",
                new String[]{String.valueOf(idHoaDon)}) > 0;
    }

    public List<HoaDon> layTatCaTheoQuanLy(int idQuanLy) {
        List<HoaDon> list = new ArrayList<>();
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT hd.*, p." + DBHelper.FIELD_PHONGTRO_SO_PHONG + ", k." + DBHelper.FIELD_KHACHTHUE_HO_VA_TEN + " FROM " + DBHelper.TABLE_HOADON + " hd " +
                        "INNER JOIN " + DBHelper.TABLE_HOPDONG + " hdong ON hd." + DBHelper.FIELD_HOADON_ID_HOP_DONG + " = hdong." + DBHelper.FIELD_HOPDONG_ID + " " +
                        "INNER JOIN " + DBHelper.TABLE_PHONGTRO + " p ON hdong." + DBHelper.FIELD_HOPDONG_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                        "INNER JOIN " + DBHelper.TABLE_KHACHTHUE + " k ON hdong." + DBHelper.FIELD_HOPDONG_ID_KHACH_THUE + " = k." + DBHelper.FIELD_KHACHTHUE_ID + " " +
                        "WHERE p." + DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ? ORDER BY hd." + DBHelper.FIELD_HOADON_THANG_NAM + " DESC, p." + DBHelper.FIELD_PHONGTRO_SO_PHONG + " ASC",
                new String[]{String.valueOf(idQuanLy)});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                HoaDon hd = cursorToHoaDon(cursor);
                hd.setTenPhong(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_SO_PHONG)));
                hd.setTenKhachThue(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_KHACHTHUE_HO_VA_TEN)));
                list.add(hd);
            }
            cursor.close();
        }
        return list;
    }

    public List<HoaDon> layTheoHopDong(int idHopDong) {
        List<HoaDon> list = new ArrayList<>();
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT hd.*, p." + DBHelper.FIELD_PHONGTRO_SO_PHONG + ", k." + DBHelper.FIELD_KHACHTHUE_HO_VA_TEN + " FROM " + DBHelper.TABLE_HOADON + " hd " +
                        "INNER JOIN " + DBHelper.TABLE_HOPDONG + " hdong ON hd." + DBHelper.FIELD_HOADON_ID_HOP_DONG + " = hdong." + DBHelper.FIELD_HOPDONG_ID + " " +
                        "INNER JOIN " + DBHelper.TABLE_PHONGTRO + " p ON hdong." + DBHelper.FIELD_HOPDONG_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                        "INNER JOIN " + DBHelper.TABLE_KHACHTHUE + " k ON hdong." + DBHelper.FIELD_HOPDONG_ID_KHACH_THUE + " = k." + DBHelper.FIELD_KHACHTHUE_ID + " " +
                        "WHERE hd." + DBHelper.FIELD_HOADON_ID_HOP_DONG + " = ? ORDER BY hd." + DBHelper.FIELD_HOADON_THANG_NAM + " DESC",
                new String[]{String.valueOf(idHopDong)});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                HoaDon hd = cursorToHoaDon(cursor);
                hd.setTenPhong(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_SO_PHONG)));
                hd.setTenKhachThue(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_KHACHTHUE_HO_VA_TEN)));
                list.add(hd);
            }
            cursor.close();
        }
        return list;
    }

    public HoaDon layTheoId(int id) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT hd.*, p." + DBHelper.FIELD_PHONGTRO_SO_PHONG + ", k." + DBHelper.FIELD_KHACHTHUE_HO_VA_TEN + " FROM " + DBHelper.TABLE_HOADON + " hd " +
                        "INNER JOIN " + DBHelper.TABLE_HOPDONG + " hdong ON hd." + DBHelper.FIELD_HOADON_ID_HOP_DONG + " = hdong." + DBHelper.FIELD_HOPDONG_ID + " " +
                        "INNER JOIN " + DBHelper.TABLE_PHONGTRO + " p ON hdong." + DBHelper.FIELD_HOPDONG_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                        "INNER JOIN " + DBHelper.TABLE_KHACHTHUE + " k ON hdong." + DBHelper.FIELD_HOPDONG_ID_KHACH_THUE + " = k." + DBHelper.FIELD_KHACHTHUE_ID + " " +
                        "WHERE hd." + DBHelper.FIELD_HOADON_ID + " = ?",
                new String[]{String.valueOf(id)});
        HoaDon hd = null;
        if (cursor != null && cursor.moveToFirst()) {
            hd = cursorToHoaDon(cursor);
            hd.setTenPhong(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_SO_PHONG)));
            hd.setTenKhachThue(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_KHACHTHUE_HO_VA_TEN)));
            cursor.close();
        }
        return hd;
    }

    public List<ChiTietHoaDon> layChiTiet(int idHoaDon) {
        List<ChiTietHoaDon> list = new ArrayList<>();
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT ct.*, dv." + DBHelper.FIELD_DICHVU_TEN_DICH_VU + ", dv." + DBHelper.FIELD_DICHVU_DON_VI_TINH +
                        " FROM " + DBHelper.TABLE_CHITIETHOADON + " ct " +
                        "INNER JOIN " + DBHelper.TABLE_DICHVU + " dv ON ct." + DBHelper.FIELD_CHITIETHOADON_ID_DICH_VU + " = dv." + DBHelper.FIELD_DICHVU_ID + " " +
                        "WHERE ct." + DBHelper.FIELD_CHITIETHOADON_ID_HOA_DON + " = ?",
                new String[]{String.valueOf(idHoaDon)});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                ChiTietHoaDon ct = new ChiTietHoaDon();
                ct.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_CHITIETHOADON_ID)));
                ct.setIdHoaDon(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_CHITIETHOADON_ID_HOA_DON)));
                ct.setIdDichVu(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_CHITIETHOADON_ID_DICH_VU)));
                ct.setSoLuong(cursor.getDouble(cursor.getColumnIndexOrThrow(DBHelper.FIELD_CHITIETHOADON_SO_LUONG)));
                ct.setThanhTien(cursor.getDouble(cursor.getColumnIndexOrThrow(DBHelper.FIELD_CHITIETHOADON_THANH_TIEN)));
                ct.setDonGia(cursor.getDouble(cursor.getColumnIndexOrThrow(DBHelper.FIELD_CHITIETHOADON_DON_GIA)));

                int idxCu = cursor.getColumnIndex(DBHelper.FIELD_CHITIETHOADON_CHI_SO_CU);
                if (idxCu != -1 && !cursor.isNull(idxCu)) ct.setChiSoCu(cursor.getDouble(idxCu));

                int idxMoi = cursor.getColumnIndex(DBHelper.FIELD_CHITIETHOADON_CHI_SO_MOI);
                if (idxMoi != -1 && !cursor.isNull(idxMoi)) ct.setChiSoMoi(cursor.getDouble(idxMoi));

                ct.setTenDichVu(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_DICHVU_TEN_DICH_VU)));
                ct.setDonViTinh(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_DICHVU_DON_VI_TINH)));
                list.add(ct);
            }
            cursor.close();
        }
        return list;
    }

    public int demChuaThu(int idQuanLy) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " + DBHelper.TABLE_HOADON + " hd " +
                        "INNER JOIN " + DBHelper.TABLE_HOPDONG + " hdong ON hd." + DBHelper.FIELD_HOADON_ID_HOP_DONG + " = hdong." + DBHelper.FIELD_HOPDONG_ID + " " +
                        "INNER JOIN " + DBHelper.TABLE_PHONGTRO + " p ON hdong." + DBHelper.FIELD_HOPDONG_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                        "WHERE p." + DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ? AND hd." + DBHelper.FIELD_HOADON_TRANG_THAI_THANH_TOAN + " = 'CHUA_THU'",
                new String[]{String.valueOf(idQuanLy)});
        int count = 0;
        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0);
            cursor.close();
        }
        return count;
    }

    public double tongDoanhThu(int idQuanLy, String thangNam) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT COALESCE(SUM(hd." + DBHelper.FIELD_HOADON_TONG_TIEN + "), 0) FROM " + DBHelper.TABLE_HOADON + " hd " +
                        "INNER JOIN " + DBHelper.TABLE_HOPDONG + " hdong ON hd." + DBHelper.FIELD_HOADON_ID_HOP_DONG + " = hdong." + DBHelper.FIELD_HOPDONG_ID + " " +
                        "INNER JOIN " + DBHelper.TABLE_PHONGTRO + " p ON hdong." + DBHelper.FIELD_HOPDONG_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                        "WHERE p." + DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ? AND hd." + DBHelper.FIELD_HOADON_TRANG_THAI_THANH_TOAN + " = 'DA_THU' " +
                        "AND hd." + DBHelper.FIELD_HOADON_THANG_NAM + " = ?",
                new String[]{String.valueOf(idQuanLy), thangNam});
        double total = 0;
        if (cursor != null && cursor.moveToFirst()) {
            total = cursor.getDouble(0);
            cursor.close();
        }
        return total;
    }

    public double tongDoanhThuTatCa(int idQuanLy) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery(
                "SELECT COALESCE(SUM(hd." + DBHelper.FIELD_HOADON_TONG_TIEN + "), 0) FROM " + DBHelper.TABLE_HOADON + " hd " +
                        "INNER JOIN " + DBHelper.TABLE_HOPDONG + " hdong ON hd." + DBHelper.FIELD_HOADON_ID_HOP_DONG + " = hdong." + DBHelper.FIELD_HOPDONG_ID + " " +
                        "INNER JOIN " + DBHelper.TABLE_PHONGTRO + " p ON hdong." + DBHelper.FIELD_HOPDONG_ID_PHONG + " = p." + DBHelper.FIELD_PHONGTRO_ID + " " +
                        "WHERE p." + DBHelper.FIELD_PHONGTRO_ID_QUAN_LY + " = ? AND hd." + DBHelper.FIELD_HOADON_TRANG_THAI_THANH_TOAN + " = 'DA_THU'",
                new String[]{String.valueOf(idQuanLy)});
        double total = 0;
        if (cursor != null && cursor.moveToFirst()) {
            total = cursor.getDouble(0);
            cursor.close();
        }
        return total;
    }

    public int demHoaDonChuaThu(int idQuanLy) {
        return demChuaThu(idQuanLy);
    }

    /**
     * Lấy chỉ số điện nước cuối kỳ gần nhất của phòng thông qua bảng chitiethoadon (3NF).
     * Trả về mảng [chiSoDienMoi, chiSoNuocMoi], hoặc [0, 0] nếu chưa có hóa đơn nào.
     */
    public double[] layChiSoCuoiCungTheoPhong(int idPhong) {
        SQLiteDatabase db = getDb();
        double[] result = new double[]{0, 0};

        // Tìm hóa đơn mới nhất của phòng
        Cursor cursor = db.rawQuery(
                "SELECT hd." + DBHelper.FIELD_HOADON_ID + " FROM " + DBHelper.TABLE_HOADON + " hd " +
                        "INNER JOIN " + DBHelper.TABLE_HOPDONG + " hdong ON hd." + DBHelper.FIELD_HOADON_ID_HOP_DONG + " = hdong." + DBHelper.FIELD_HOPDONG_ID + " " +
                        "WHERE hdong." + DBHelper.FIELD_HOPDONG_ID_PHONG + " = ? ORDER BY hd." + DBHelper.FIELD_HOADON_THANG_NAM + " DESC LIMIT 1",
                new String[]{String.valueOf(idPhong)});

        if (cursor != null && cursor.moveToFirst()) {
            int lastInvoiceId = cursor.getInt(0);
            cursor.close();

            // Lấy chi tiết hóa đơn cuối cùng để trích chỉ số mới nhất
            List<ChiTietHoaDon> details = layChiTiet(lastInvoiceId);
            for (ChiTietHoaDon ct : details) {
                if (ct.getDonViTinh() != null && ct.getDonViTinh().equalsIgnoreCase("kWh")) {
                    result[0] = ct.getChiSoMoi();
                } else if (ct.getDonViTinh() != null && ct.getDonViTinh().toLowerCase().contains("khối")) {
                    result[1] = ct.getChiSoMoi();
                }
            }
        } else {
            if (cursor != null) cursor.close();
        }
        return result;
    }

    private HoaDon cursorToHoaDon(Cursor cursor) {
        HoaDon hd = new HoaDon();
        hd.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_HOADON_ID)));
        hd.setIdHopDong(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_HOADON_ID_HOP_DONG)));
        hd.setThangNam(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_HOADON_THANG_NAM)));
        hd.setTongTien(cursor.getDouble(cursor.getColumnIndexOrThrow(DBHelper.FIELD_HOADON_TONG_TIEN)));
        hd.setTrangThaiThanhToan(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_HOADON_TRANG_THAI_THANH_TOAN)));
        int ngayIdx = cursor.getColumnIndexOrThrow(DBHelper.FIELD_HOADON_NGAY_THANH_TOAN);
        if (!cursor.isNull(ngayIdx)) hd.setNgayThanhToan(cursor.getString(ngayIdx));
        return hd;
    }
}
