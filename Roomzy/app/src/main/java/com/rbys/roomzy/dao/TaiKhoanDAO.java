package com.rbys.roomzy.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.rbys.roomzy.database.DatabaseHelper;
import com.rbys.roomzy.model.TaiKhoan;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class TaiKhoanDAO {

    private final DatabaseHelper dbHelper;

    public TaiKhoanDAO(Context context) {
        dbHelper = DatabaseHelper.getInstance(context);
    }

    public long dangKy(TaiKhoan tk) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        if (kiemTraTonTai(tk.getTenDangNhap())) return -1;
        if (kiemTraSoDienThoaiTonTai(tk.getSoDienThoai())) return -2;
        String hashedPassword = BCrypt.withDefaults().hashToString(12, tk.getMatKhau().toCharArray());
        ContentValues values = new ContentValues();
        values.put("ten_dang_nhap", tk.getTenDangNhap());
        values.put("mat_khau", hashedPassword);
        values.put("ho_ten", tk.getHoTen());
        values.put("so_dien_thoai", tk.getSoDienThoai());
        values.put("vai_tro", tk.getVaiTro());
        values.put("trang_thai", "HOAT_DONG");
        return db.insertWithOnConflict("taikhoan", null, values, SQLiteDatabase.CONFLICT_IGNORE);
    }

    public boolean kiemTraSoDienThoaiTonTai(String sdt) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("taikhoan", new String[]{"id"},
                "so_dien_thoai = ?", new String[]{sdt}, null, null, null);
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    public TaiKhoan dangNhap(String tenDangNhap, String matKhau) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("taikhoan", null,
                "ten_dang_nhap = ? AND trang_thai = ?",
                new String[]{tenDangNhap, "HOAT_DONG"}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            String hashedPassword = cursor.getString(cursor.getColumnIndexOrThrow("mat_khau"));
            BCrypt.Result result = BCrypt.verifyer().verify(matKhau.toCharArray(), hashedPassword);
            if (result.verified) {
                TaiKhoan tk = cursorToTaiKhoan(cursor);
                cursor.close();
                return tk;
            }
            cursor.close();
        }
        return null;
    }

    public boolean kiemTraTonTai(String tenDangNhap) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("taikhoan", new String[]{"id"},
                "ten_dang_nhap = ?", new String[]{tenDangNhap}, null, null, null);
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    public TaiKhoan layTheoId(int id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("taikhoan", null,
                "id = ?", new String[]{String.valueOf(id)}, null, null, null);
        TaiKhoan tk = null;
        if (cursor != null && cursor.moveToFirst()) {
            tk = cursorToTaiKhoan(cursor);
            cursor.close();
        }
        return tk;
    }

    public TaiKhoan layTheoSoDienThoai(String soDienThoai) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("taikhoan", null,
                "so_dien_thoai = ?", new String[]{soDienThoai}, null, null, null);
        TaiKhoan tk = null;
        if (cursor != null && cursor.moveToFirst()) {
            tk = cursorToTaiKhoan(cursor);
            cursor.close();
        }
        return tk;
    }

    public boolean capNhatOtp(int id, String maOtp, String thoiGianOtp) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("ma_otp", maOtp);
        values.put("thoi_gian_otp", thoiGianOtp);
        return db.update("taikhoan", values, "id = ?", new String[]{String.valueOf(id)}) > 0;
    }

    public boolean xacThucOtp(int id, String otp) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("taikhoan", new String[]{"ma_otp", "thoi_gian_otp"},
                "id = ?", new String[]{String.valueOf(id)}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            String maOtp = cursor.getString(cursor.getColumnIndexOrThrow("ma_otp"));
            String thoiGian = cursor.getString(cursor.getColumnIndexOrThrow("thoi_gian_otp"));
            cursor.close();
            if (maOtp != null && maOtp.equals(otp)) {
                long otpTime = 0;
                try {
                    otpTime = java.text.SimpleDateFormat.getDateTimeInstance().parse(thoiGian).getTime();
                } catch (Exception e) {
                    try {
                        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault());
                        otpTime = sdf.parse(thoiGian).getTime();
                    } catch (Exception ex) {
                        return false;
                    }
                }
                long now = System.currentTimeMillis();
                return (now - otpTime) <= 5 * 60 * 1000;
            }
        }
        return false;
    }

    public boolean doiMatKhau(int id, String matKhauCu, String matKhauMoi) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("taikhoan", new String[]{"mat_khau"},
                "id = ?", new String[]{String.valueOf(id)}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            String hashedPassword = cursor.getString(0);
            cursor.close();
            BCrypt.Result result = BCrypt.verifyer().verify(matKhauCu.toCharArray(), hashedPassword);
            if (result.verified) {
                return datLaiMatKhau(id, matKhauMoi);
            }
        }
        return false;
    }

    public boolean datLaiMatKhau(int id, String matKhauMoi) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        String hashedPassword = BCrypt.withDefaults().hashToString(12, matKhauMoi.toCharArray());
        ContentValues values = new ContentValues();
        values.put("mat_khau", hashedPassword);
        values.putNull("ma_otp");
        values.putNull("thoi_gian_otp");
        return db.update("taikhoan", values, "id = ?", new String[]{String.valueOf(id)}) > 0;
    }

    public boolean capNhatThongTin(int id, String hoTen, String soDienThoai) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("ho_ten", hoTen);
        values.put("so_dien_thoai", soDienThoai);
        return db.update("taikhoan", values, "id = ?", new String[]{String.valueOf(id)}) > 0;
    }

    private TaiKhoan cursorToTaiKhoan(Cursor cursor) {
        TaiKhoan tk = new TaiKhoan();
        tk.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
        tk.setTenDangNhap(cursor.getString(cursor.getColumnIndexOrThrow("ten_dang_nhap")));
        tk.setMatKhau(cursor.getString(cursor.getColumnIndexOrThrow("mat_khau")));
        tk.setHoTen(cursor.getString(cursor.getColumnIndexOrThrow("ho_ten")));
        tk.setSoDienThoai(cursor.getString(cursor.getColumnIndexOrThrow("so_dien_thoai")));
        tk.setVaiTro(cursor.getString(cursor.getColumnIndexOrThrow("vai_tro")));
        tk.setTrangThai(cursor.getString(cursor.getColumnIndexOrThrow("trang_thai")));
        int otpIdx = cursor.getColumnIndexOrThrow("ma_otp");
        if (!cursor.isNull(otpIdx)) tk.setMaOtp(cursor.getString(otpIdx));
        int timeIdx = cursor.getColumnIndexOrThrow("thoi_gian_otp");
        if (!cursor.isNull(timeIdx)) tk.setThoiGianOtp(cursor.getString(timeIdx));
        return tk;
    }
}
