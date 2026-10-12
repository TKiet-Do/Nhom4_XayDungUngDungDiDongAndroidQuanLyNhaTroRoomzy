package com.rbys.roomzy.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class DatabaseSeeder {

    public static void seedIfEmpty(Context context) {
        DatabaseHelper helper = DatabaseHelper.getInstance(context);
        SQLiteDatabase db = helper.getWritableDatabase();

        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM taikhoan", null);
        boolean isEmpty = true;
        if (cursor != null) {
            if (cursor.moveToFirst() && cursor.getInt(0) > 0) {
                isEmpty = false;
            }
            cursor.close();
        }

        if (!isEmpty) return;

        db.beginTransaction();
        try {
            String passHashAdmin = BCrypt.withDefaults().hashToString(12, "Password123@".toCharArray());
            ContentValues adminValues = new ContentValues();
            adminValues.put("ten_dang_nhap", "chutro1");
            adminValues.put("mat_khau", passHashAdmin);
            adminValues.put("ho_ten", "Nguyễn Văn Quản Lý");
            adminValues.put("so_dien_thoai", "0901234567");
            adminValues.put("vai_tro", "QUANLY");
            adminValues.put("trang_thai", "HOAT_DONG");
            long adminId = db.insertWithOnConflict("taikhoan", null, adminValues, SQLiteDatabase.CONFLICT_IGNORE);

            String passHashTenant = BCrypt.withDefaults().hashToString(12, "Password123@".toCharArray());
            ContentValues tenantAccountValues = new ContentValues();
            tenantAccountValues.put("ten_dang_nhap", "khach1");
            tenantAccountValues.put("mat_khau", passHashTenant);
            tenantAccountValues.put("ho_ten", "Trần Thị Thuê Phòng");
            tenantAccountValues.put("so_dien_thoai", "0987654321");
            tenantAccountValues.put("vai_tro", "NGUOITHUE");
            tenantAccountValues.put("trang_thai", "HOAT_DONG");
            long tenantAccId = db.insertWithOnConflict("taikhoan", null, tenantAccountValues, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues tenantValues = new ContentValues();
            tenantValues.put("id_tai_khoan", tenantAccId);
            tenantValues.put("ho_va_ten", "Trần Thị Thuê Phòng");
            tenantValues.put("so_dien_thoai", "0987654321");
            tenantValues.put("so_cccd", "079201001234");
            tenantValues.put("que_quan", "Bình Dương");
            tenantValues.put("ngay_sinh", "2001-05-15");
            long tenantId = db.insertWithOnConflict("khachthue", null, tenantValues, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues dvDien = new ContentValues();
            dvDien.put("id_quan_ly", adminId);
            dvDien.put("ten_dich_vu", "Điện sinh hoạt");
            dvDien.put("don_gia", 3500);
            dvDien.put("don_vi_tinh", "kWh");
            dvDien.put("la_dich_vu_dong_ho", 1);
            long dvDienId = db.insertWithOnConflict("dichvu", null, dvDien, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues dvNuoc = new ContentValues();
            dvNuoc.put("id_quan_ly", adminId);
            dvNuoc.put("ten_dich_vu", "Nước máy");
            dvNuoc.put("don_gia", 15000);
            dvNuoc.put("don_vi_tinh", "Khối");
            dvNuoc.put("la_dich_vu_dong_ho", 1);
            long dvNuocId = db.insertWithOnConflict("dichvu", null, dvNuoc, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues dvWifi = new ContentValues();
            dvWifi.put("id_quan_ly", adminId);
            dvWifi.put("ten_dich_vu", "Wifi cáp quang");
            dvWifi.put("don_gia", 50000);
            dvWifi.put("don_vi_tinh", "Phòng");
            dvWifi.put("la_dich_vu_dong_ho", 0);
            long dvWifiId = db.insertWithOnConflict("dichvu", null, dvWifi, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues dvRac = new ContentValues();
            dvRac.put("id_quan_ly", adminId);
            dvRac.put("ten_dich_vu", "Vệ sinh - Rác");
            dvRac.put("don_gia", 30000);
            dvRac.put("don_vi_tinh", "Phòng");
            dvRac.put("la_dich_vu_dong_ho", 0);
            long dvRacId = db.insertWithOnConflict("dichvu", null, dvRac, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues p101 = new ContentValues();
            p101.put("id_quan_ly", adminId);
            p101.put("so_phong", "P.101");
            p101.put("gia_thue_goc", 2500000);
            p101.put("dien_tich", 20.0);
            p101.put("suc_chua_toi_da", 2);
            p101.put("trang_thai", "DANG_THUE");
            p101.put("ghi_chu", "Có gác lửng, máy lạnh, kệ bếp");
            long p101Id = db.insertWithOnConflict("phongtro", null, p101, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues p102 = new ContentValues();
            p102.put("id_quan_ly", adminId);
            p102.put("so_phong", "P.102");
            p102.put("gia_thue_goc", 2200000);
            p102.put("dien_tich", 18.0);
            p102.put("suc_chua_toi_da", 2);
            p102.put("trang_thai", "TRONG");
            p102.put("ghi_chu", "Quạt trần, ban công thoáng");
            db.insertWithOnConflict("phongtro", null, p102, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues p201 = new ContentValues();
            p201.put("id_quan_ly", adminId);
            p201.put("so_phong", "P.201");
            p201.put("gia_thue_goc", 2800000);
            p201.put("dien_tich", 25.0);
            p201.put("suc_chua_toi_da", 3);
            p201.put("trang_thai", "TRONG");
            p201.put("ghi_chu", "Phòng tầng 2, máy lạnh, tủ lạnh");
            db.insertWithOnConflict("phongtro", null, p201, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues hd = new ContentValues();
            hd.put("id_phong", p101Id);
            hd.put("id_khach_thue", tenantId);
            hd.put("ngay_bat_dau", "2026-01-01");
            hd.put("ngay_ket_thuc", "2026-12-31");
            hd.put("tien_dat_coc", 2500000);
            hd.put("ky_han_dong_tien", 1);
            hd.put("trang_thai", "HIEU_LUC");
            long hdId = db.insertWithOnConflict("hopdong", null, hd, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues hoadon = new ContentValues();
            hoadon.put("id_hop_dong", hdId);
            hoadon.put("thang_nam", "2026-10");
            hoadon.put("tong_tien", 2880000);
            hoadon.put("trang_thai_thanh_toan", "CHUA_THU");
            hoadon.put("chi_so_dien_cu", 120);
            hoadon.put("chi_so_dien_moi", 180);
            hoadon.put("chi_so_nuoc_cu", 30);
            hoadon.put("chi_so_nuoc_moi", 36);
            long hdT10Id = db.insertWithOnConflict("hoadon", null, hoadon, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues ct1 = new ContentValues();
            ct1.put("id_hoa_don", hdT10Id);
            ct1.put("id_dich_vu", dvDienId);
            ct1.put("so_luong", 60);
            ct1.put("thanh_tien", 210000);
            db.insertWithOnConflict("chitiethoadon", null, ct1, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues ct2 = new ContentValues();
            ct2.put("id_hoa_don", hdT10Id);
            ct2.put("id_dich_vu", dvNuocId);
            ct2.put("so_luong", 6);
            ct2.put("thanh_tien", 90000);
            db.insertWithOnConflict("chitiethoadon", null, ct2, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues ct3 = new ContentValues();
            ct3.put("id_hoa_don", hdT10Id);
            ct3.put("id_dich_vu", dvWifiId);
            ct3.put("so_luong", 1);
            ct3.put("thanh_tien", 50000);
            db.insertWithOnConflict("chitiethoadon", null, ct3, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues ct4 = new ContentValues();
            ct4.put("id_hoa_don", hdT10Id);
            ct4.put("id_dich_vu", dvRacId);
            ct4.put("so_luong", 1);
            ct4.put("thanh_tien", 30000);
            db.insertWithOnConflict("chitiethoadon", null, ct4, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues ph = new ContentValues();
            ph.put("id_phong", p101Id);
            ph.put("id_khach_thue", tenantId);
            ph.put("tieu_de", "Vòi nước bồn rửa chén rò rỉ");
            ph.put("noi_dung", "Vòi nước bồn rửa chén bị rỉ nước liên tục, nhờ ban quản lý kiểm tra hỗ trợ thay gioăng cao su.");
            ph.put("ngay_gui", "2026-10-10 14:30:00");
            ph.put("trang_thai_xu_ly", "CHO_XU_LY");
            db.insertWithOnConflict("phanhoi", null, ph, SQLiteDatabase.CONFLICT_IGNORE);

            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }
}
