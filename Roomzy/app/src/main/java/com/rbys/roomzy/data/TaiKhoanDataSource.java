package com.rbys.roomzy.data;

import com.rbys.roomzy.model.*;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class TaiKhoanDataSource {

    Context context;
    DBHelper dbHelper;
    SQLiteDatabase database;

    public TaiKhoanDataSource(Context context) {
        this.context = context;
        this.dbHelper = DBHelper.getInstance(context);
    }

    public TaiKhoanDataSource open() throws SQLException {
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

    public long dangKy(TaiKhoan tk) {
        SQLiteDatabase db = getDb();
        if (kiemTraTonTai(tk.getTenDangNhap())) return -1;
        if (kiemTraSoDienThoaiTonTai(tk.getSoDienThoai())) return -2;

        String hashedPassword = BCrypt.withDefaults().hashToString(12, tk.getMatKhau().toCharArray());
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_TAIKHOAN_TEN_DANG_NHAP, tk.getTenDangNhap());
        values.put(DBHelper.FIELD_TAIKHOAN_MAT_KHAU, hashedPassword);
        values.put(DBHelper.FIELD_TAIKHOAN_HO_TEN, tk.getHoTen());
        values.put(DBHelper.FIELD_TAIKHOAN_SO_DIEN_THOAI, tk.getSoDienThoai());
        if (tk.getEmail() != null) values.put(DBHelper.FIELD_TAIKHOAN_EMAIL, tk.getEmail());
        values.put(DBHelper.FIELD_TAIKHOAN_VAI_TRO, tk.getVaiTro());
        values.put(DBHelper.FIELD_TAIKHOAN_TRANG_THAI, "HOAT_DONG");
        return db.insertWithOnConflict(DBHelper.TABLE_TAIKHOAN, null, values, SQLiteDatabase.CONFLICT_IGNORE);
    }

    public boolean kiemTraSoDienThoaiTonTai(String sdt) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_TAIKHOAN, new String[]{DBHelper.FIELD_TAIKHOAN_ID},
                DBHelper.FIELD_TAIKHOAN_SO_DIEN_THOAI + " = ?", new String[]{sdt}, null, null, null);
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    public TaiKhoan dangNhap(String tenDangNhap, String matKhau) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_TAIKHOAN, null,
                DBHelper.FIELD_TAIKHOAN_TEN_DANG_NHAP + " = ? AND " + DBHelper.FIELD_TAIKHOAN_TRANG_THAI + " = ?",
                new String[]{tenDangNhap, "HOAT_DONG"}, null, null, null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                String hashedPassword = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_TAIKHOAN_MAT_KHAU));
                BCrypt.Result result = BCrypt.verifyer().verify(matKhau.toCharArray(), hashedPassword);
                if (result.verified) {
                    TaiKhoan tk = cursorToTaiKhoan(cursor);
                    cursor.close();
                    return tk;
                }
            }
            cursor.close();
        }
        return null;
    }

    public boolean kiemTraTonTai(String tenDangNhap) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_TAIKHOAN, new String[]{DBHelper.FIELD_TAIKHOAN_ID},
                DBHelper.FIELD_TAIKHOAN_TEN_DANG_NHAP + " = ?", new String[]{tenDangNhap}, null, null, null);
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    public TaiKhoan layTheoId(int id) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_TAIKHOAN, null,
                DBHelper.FIELD_TAIKHOAN_ID + " = ?", new String[]{String.valueOf(id)}, null, null, null);
        TaiKhoan tk = null;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                tk = cursorToTaiKhoan(cursor);
            }
            cursor.close();
        }
        return tk;
    }

    public TaiKhoan layTheoSoDienThoai(String soDienThoai) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_TAIKHOAN, null,
                DBHelper.FIELD_TAIKHOAN_SO_DIEN_THOAI + " = ?", new String[]{soDienThoai}, null, null, null);
        TaiKhoan tk = null;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                tk = cursorToTaiKhoan(cursor);
            }
            cursor.close();
        }
        return tk;
    }

    public TaiKhoan layTheoEmailHoacSoDienThoai(String input) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_TAIKHOAN, null,
                DBHelper.FIELD_TAIKHOAN_EMAIL + " = ? OR " + DBHelper.FIELD_TAIKHOAN_SO_DIEN_THOAI + " = ? OR " + DBHelper.FIELD_TAIKHOAN_TEN_DANG_NHAP + " = ?",
                new String[]{input, input, input}, null, null, null);
        TaiKhoan tk = null;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                tk = cursorToTaiKhoan(cursor);
            }
            cursor.close();
        }
        return tk;
    }

    public boolean capNhatOtp(int id, String maOtp, String thoiGianOtp) {
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_TAIKHOAN_MA_OTP, maOtp);
        values.put(DBHelper.FIELD_TAIKHOAN_THOI_GIAN_OTP, thoiGianOtp);
        return db.update(DBHelper.TABLE_TAIKHOAN, values, DBHelper.FIELD_TAIKHOAN_ID + " = ?", new String[]{String.valueOf(id)}) > 0;
    }

    public boolean xacThucOtp(int id, String otp) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_TAIKHOAN, new String[]{DBHelper.FIELD_TAIKHOAN_MA_OTP, DBHelper.FIELD_TAIKHOAN_THOI_GIAN_OTP},
                DBHelper.FIELD_TAIKHOAN_ID + " = ?", new String[]{String.valueOf(id)}, null, null, null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                String maOtp = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_TAIKHOAN_MA_OTP));
                String thoiGian = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_TAIKHOAN_THOI_GIAN_OTP));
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
                return false;
            }
            cursor.close();
        }
        return false;
    }

    public boolean doiMatKhau(int id, String matKhauCu, String matKhauMoi) {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_TAIKHOAN, new String[]{DBHelper.FIELD_TAIKHOAN_MAT_KHAU},
                DBHelper.FIELD_TAIKHOAN_ID + " = ?", new String[]{String.valueOf(id)}, null, null, null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                String hashedPassword = cursor.getString(0);
                cursor.close();
                BCrypt.Result result = BCrypt.verifyer().verify(matKhauCu.toCharArray(), hashedPassword);
                if (result.verified) {
                    return datLaiMatKhau(id, matKhauMoi);
                }
                return false;
            }
            cursor.close();
        }
        return false;
    }

    public boolean datLaiMatKhau(int id, String matKhauMoi) {
        SQLiteDatabase db = getDb();
        String hashedPassword = BCrypt.withDefaults().hashToString(12, matKhauMoi.toCharArray());
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_TAIKHOAN_MAT_KHAU, hashedPassword);
        values.putNull(DBHelper.FIELD_TAIKHOAN_MA_OTP);
        values.putNull(DBHelper.FIELD_TAIKHOAN_THOI_GIAN_OTP);
        return db.update(DBHelper.TABLE_TAIKHOAN, values, DBHelper.FIELD_TAIKHOAN_ID + " = ?", new String[]{String.valueOf(id)}) > 0;
    }

    public boolean capNhatThongTin(int id, String hoTen, String soDienThoai) {
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_TAIKHOAN_HO_TEN, hoTen);
        values.put(DBHelper.FIELD_TAIKHOAN_SO_DIEN_THOAI, soDienThoai);
        return db.update(DBHelper.TABLE_TAIKHOAN, values, DBHelper.FIELD_TAIKHOAN_ID + " = ?", new String[]{String.valueOf(id)}) > 0;
    }


    public int demTongTaiKhoan() {
        SQLiteDatabase db = getDb();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + DBHelper.TABLE_TAIKHOAN, null);
        int count = 0;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
            cursor.close();
        }
        return count;
    }

    public java.util.List<TaiKhoan> layTatCaNguoiThue() {
        java.util.List<TaiKhoan> list = new java.util.ArrayList<>();
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_TAIKHOAN, null,
                DBHelper.FIELD_TAIKHOAN_VAI_TRO + " = ?", new String[]{"NGUOITHUE"},
                null, null, DBHelper.FIELD_TAIKHOAN_HO_TEN + " ASC");
        if (cursor != null) {
            while (cursor.moveToNext()) {
                list.add(cursorToTaiKhoan(cursor));
            }
            cursor.close();
        }
        return list;
    }

    public boolean capNhatTrangThai(int id, String trangThai) {
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_TAIKHOAN_TRANG_THAI, trangThai);
        return db.update(DBHelper.TABLE_TAIKHOAN, values, DBHelper.FIELD_TAIKHOAN_ID + " = ?",
                new String[]{String.valueOf(id)}) > 0;
    }

    public long dangKyNguoiThue(TaiKhoan tk) {
        SQLiteDatabase db = getDb();
        if (kiemTraTonTai(tk.getTenDangNhap())) return -1;
        if (kiemTraSoDienThoaiTonTai(tk.getSoDienThoai())) return -2;
        String hashedPassword = BCrypt.withDefaults().hashToString(12, tk.getMatKhau().toCharArray());
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_TAIKHOAN_TEN_DANG_NHAP, tk.getTenDangNhap());
        values.put(DBHelper.FIELD_TAIKHOAN_MAT_KHAU, hashedPassword);
        values.put(DBHelper.FIELD_TAIKHOAN_HO_TEN, tk.getHoTen());
        values.put(DBHelper.FIELD_TAIKHOAN_SO_DIEN_THOAI, tk.getSoDienThoai());
        if (tk.getEmail() != null) values.put(DBHelper.FIELD_TAIKHOAN_EMAIL, tk.getEmail());
        values.put(DBHelper.FIELD_TAIKHOAN_VAI_TRO, "NGUOITHUE");
        values.put(DBHelper.FIELD_TAIKHOAN_TRANG_THAI, "HOAT_DONG");
        return db.insertWithOnConflict(DBHelper.TABLE_TAIKHOAN, null, values, SQLiteDatabase.CONFLICT_IGNORE);
    }
    private TaiKhoan cursorToTaiKhoan(Cursor cursor) {
        TaiKhoan tk = new TaiKhoan();
        tk.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_TAIKHOAN_ID)));
        tk.setTenDangNhap(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_TAIKHOAN_TEN_DANG_NHAP)));
        tk.setMatKhau(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_TAIKHOAN_MAT_KHAU)));
        tk.setHoTen(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_TAIKHOAN_HO_TEN)));
        tk.setSoDienThoai(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_TAIKHOAN_SO_DIEN_THOAI)));
        int emailIdx = cursor.getColumnIndex(DBHelper.FIELD_TAIKHOAN_EMAIL);
        if (emailIdx != -1 && !cursor.isNull(emailIdx)) tk.setEmail(cursor.getString(emailIdx));
        tk.setVaiTro(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_TAIKHOAN_VAI_TRO)));
        tk.setTrangThai(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_TAIKHOAN_TRANG_THAI)));
        int otpIdx = cursor.getColumnIndexOrThrow(DBHelper.FIELD_TAIKHOAN_MA_OTP);
        if (!cursor.isNull(otpIdx)) tk.setMaOtp(cursor.getString(otpIdx));
        int timeIdx = cursor.getColumnIndexOrThrow(DBHelper.FIELD_TAIKHOAN_THOI_GIAN_OTP);
        if (!cursor.isNull(timeIdx)) tk.setThoiGianOtp(cursor.getString(timeIdx));
        return tk;
    }
}
