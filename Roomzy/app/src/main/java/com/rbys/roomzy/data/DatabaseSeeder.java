package com.rbys.roomzy.data;

import com.rbys.roomzy.model.*;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class DatabaseSeeder {

    public static void seedIfEmpty(Context context) {
        DBHelper helper = DBHelper.getInstance(context);
        SQLiteDatabase db = helper.getWritableDatabase();

        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + DBHelper.TABLE_TAIKHOAN, null);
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
            adminValues.put(DBHelper.FIELD_TAIKHOAN_TEN_DANG_NHAP, "chutro1");
            adminValues.put(DBHelper.FIELD_TAIKHOAN_MAT_KHAU, passHashAdmin);
            adminValues.put(DBHelper.FIELD_TAIKHOAN_HO_TEN, "Nguyễn Văn Quản Lý");
            adminValues.put(DBHelper.FIELD_TAIKHOAN_SO_DIEN_THOAI, "0901234567");
            adminValues.put(DBHelper.FIELD_TAIKHOAN_VAI_TRO, "QUANLY");
            adminValues.put(DBHelper.FIELD_TAIKHOAN_TRANG_THAI, "HOAT_DONG");
            long adminId = db.insertWithOnConflict(DBHelper.TABLE_TAIKHOAN, null, adminValues, SQLiteDatabase.CONFLICT_IGNORE);

            String passHashTenant = BCrypt.withDefaults().hashToString(12, "Password123@".toCharArray());
            ContentValues tenantAccountValues = new ContentValues();
            tenantAccountValues.put(DBHelper.FIELD_TAIKHOAN_TEN_DANG_NHAP, "khach1");
            tenantAccountValues.put(DBHelper.FIELD_TAIKHOAN_MAT_KHAU, passHashTenant);
            tenantAccountValues.put(DBHelper.FIELD_TAIKHOAN_HO_TEN, "Trần Thị Thuê Phòng");
            tenantAccountValues.put(DBHelper.FIELD_TAIKHOAN_SO_DIEN_THOAI, "0987654321");
            tenantAccountValues.put(DBHelper.FIELD_TAIKHOAN_VAI_TRO, "NGUOITHUE");
            tenantAccountValues.put(DBHelper.FIELD_TAIKHOAN_TRANG_THAI, "HOAT_DONG");
            long tenantAccId = db.insertWithOnConflict(DBHelper.TABLE_TAIKHOAN, null, tenantAccountValues, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues tenantValues = new ContentValues();
            tenantValues.put(DBHelper.FIELD_KHACHTHUE_ID_TAI_KHOAN, tenantAccId);
            tenantValues.put(DBHelper.FIELD_KHACHTHUE_HO_VA_TEN, "Trần Thị Thuê Phòng");
            tenantValues.put(DBHelper.FIELD_KHACHTHUE_SO_DIEN_THOAI, "0987654321");
            tenantValues.put(DBHelper.FIELD_KHACHTHUE_SO_CCCD, "079201001234");
            tenantValues.put(DBHelper.FIELD_KHACHTHUE_QUE_QUAN, "Bình Dương");
            tenantValues.put(DBHelper.FIELD_KHACHTHUE_NGAY_SINH, "2001-05-15");
            long tenantId = db.insertWithOnConflict(DBHelper.TABLE_KHACHTHUE, null, tenantValues, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues dvDien = new ContentValues();
            dvDien.put(DBHelper.FIELD_DICHVU_ID_QUAN_LY, adminId);
            dvDien.put(DBHelper.FIELD_DICHVU_TEN_DICH_VU, "Điện sinh hoạt");
            dvDien.put(DBHelper.FIELD_DICHVU_DON_GIA, 3500);
            dvDien.put(DBHelper.FIELD_DICHVU_DON_VI_TINH, "kWh");
            dvDien.put(DBHelper.FIELD_DICHVU_LA_DICH_VU_DONG_HO, 1);
            long dvDienId = db.insertWithOnConflict(DBHelper.TABLE_DICHVU, null, dvDien, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues dvNuoc = new ContentValues();
            dvNuoc.put(DBHelper.FIELD_DICHVU_ID_QUAN_LY, adminId);
            dvNuoc.put(DBHelper.FIELD_DICHVU_TEN_DICH_VU, "Nước máy");
            dvNuoc.put(DBHelper.FIELD_DICHVU_DON_GIA, 15000);
            dvNuoc.put(DBHelper.FIELD_DICHVU_DON_VI_TINH, "Khối");
            dvNuoc.put(DBHelper.FIELD_DICHVU_LA_DICH_VU_DONG_HO, 1);
            long dvNuocId = db.insertWithOnConflict(DBHelper.TABLE_DICHVU, null, dvNuoc, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues dvWifi = new ContentValues();
            dvWifi.put(DBHelper.FIELD_DICHVU_ID_QUAN_LY, adminId);
            dvWifi.put(DBHelper.FIELD_DICHVU_TEN_DICH_VU, "Wifi cáp quang");
            dvWifi.put(DBHelper.FIELD_DICHVU_DON_GIA, 50000);
            dvWifi.put(DBHelper.FIELD_DICHVU_DON_VI_TINH, "Phòng");
            dvWifi.put(DBHelper.FIELD_DICHVU_LA_DICH_VU_DONG_HO, 0);
            long dvWifiId = db.insertWithOnConflict(DBHelper.TABLE_DICHVU, null, dvWifi, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues dvRac = new ContentValues();
            dvRac.put(DBHelper.FIELD_DICHVU_ID_QUAN_LY, adminId);
            dvRac.put(DBHelper.FIELD_DICHVU_TEN_DICH_VU, "Vệ sinh - Rác");
            dvRac.put(DBHelper.FIELD_DICHVU_DON_GIA, 30000);
            dvRac.put(DBHelper.FIELD_DICHVU_DON_VI_TINH, "Phòng");
            dvRac.put(DBHelper.FIELD_DICHVU_LA_DICH_VU_DONG_HO, 0);
            long dvRacId = db.insertWithOnConflict(DBHelper.TABLE_DICHVU, null, dvRac, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues p101 = new ContentValues();
            p101.put(DBHelper.FIELD_PHONGTRO_ID_QUAN_LY, adminId);
            p101.put(DBHelper.FIELD_PHONGTRO_SO_PHONG, "P.101");
            p101.put(DBHelper.FIELD_PHONGTRO_GIA_THUE_GOC, 2500000);
            p101.put(DBHelper.FIELD_PHONGTRO_DIEN_TICH, 20.0);
            p101.put(DBHelper.FIELD_PHONGTRO_SUC_CHUA_TOI_DA, 2);
            p101.put(DBHelper.FIELD_PHONGTRO_TRANG_THAI, "DANG_THUE");
            p101.put(DBHelper.FIELD_PHONGTRO_GHI_CHU, "Có gác lửng, máy lạnh, kệ bếp");
            long p101Id = db.insertWithOnConflict(DBHelper.TABLE_PHONGTRO, null, p101, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues p102 = new ContentValues();
            p102.put(DBHelper.FIELD_PHONGTRO_ID_QUAN_LY, adminId);
            p102.put(DBHelper.FIELD_PHONGTRO_SO_PHONG, "P.102");
            p102.put(DBHelper.FIELD_PHONGTRO_GIA_THUE_GOC, 2200000);
            p102.put(DBHelper.FIELD_PHONGTRO_DIEN_TICH, 18.0);
            p102.put(DBHelper.FIELD_PHONGTRO_SUC_CHUA_TOI_DA, 2);
            p102.put(DBHelper.FIELD_PHONGTRO_TRANG_THAI, "TRONG");
            p102.put(DBHelper.FIELD_PHONGTRO_GHI_CHU, "Quạt trần, ban công thoáng");
            db.insertWithOnConflict(DBHelper.TABLE_PHONGTRO, null, p102, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues p201 = new ContentValues();
            p201.put(DBHelper.FIELD_PHONGTRO_ID_QUAN_LY, adminId);
            p201.put(DBHelper.FIELD_PHONGTRO_SO_PHONG, "P.201");
            p201.put(DBHelper.FIELD_PHONGTRO_GIA_THUE_GOC, 2800000);
            p201.put(DBHelper.FIELD_PHONGTRO_DIEN_TICH, 25.0);
            p201.put(DBHelper.FIELD_PHONGTRO_SUC_CHUA_TOI_DA, 3);
            p201.put(DBHelper.FIELD_PHONGTRO_TRANG_THAI, "TRONG");
            p201.put(DBHelper.FIELD_PHONGTRO_GHI_CHU, "Phòng tầng 2, máy lạnh, tủ lạnh");
            db.insertWithOnConflict(DBHelper.TABLE_PHONGTRO, null, p201, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues hd = new ContentValues();
            hd.put(DBHelper.FIELD_HOPDONG_ID_PHONG, p101Id);
            hd.put(DBHelper.FIELD_HOPDONG_ID_KHACH_THUE, tenantId);
            hd.put(DBHelper.FIELD_HOPDONG_NGAY_BAT_DAU, "2026-01-01");
            hd.put(DBHelper.FIELD_HOPDONG_NGAY_KET_THUC, "2026-12-31");
            hd.put(DBHelper.FIELD_HOPDONG_TIEN_DAT_COC, 2500000);
            hd.put(DBHelper.FIELD_HOPDONG_KY_HAN_DONG_TIEN, 1);
            hd.put(DBHelper.FIELD_HOPDONG_TRANG_THAI, "HIEU_LUC");
            long hdId = db.insertWithOnConflict(DBHelper.TABLE_HOPDONG, null, hd, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues hoadon = new ContentValues();
            hoadon.put(DBHelper.FIELD_HOADON_ID_HOP_DONG, hdId);
            hoadon.put(DBHelper.FIELD_HOADON_THANG_NAM, "2026-10");
            hoadon.put(DBHelper.FIELD_HOADON_TONG_TIEN, 2880000);
            hoadon.put(DBHelper.FIELD_HOADON_TRANG_THAI_THANH_TOAN, "CHUA_THU");
            hoadon.put(DBHelper.FIELD_HOADON_CHI_SO_DIEN_CU, 120);
            hoadon.put(DBHelper.FIELD_HOADON_CHI_SO_DIEN_MOI, 180);
            hoadon.put(DBHelper.FIELD_HOADON_CHI_SO_NUOC_CU, 30);
            hoadon.put(DBHelper.FIELD_HOADON_CHI_SO_NUOC_MOI, 36);
            long hdT10Id = db.insertWithOnConflict(DBHelper.TABLE_HOADON, null, hoadon, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues ct1 = new ContentValues();
            ct1.put(DBHelper.FIELD_CHITIETHOADON_ID_HOA_DON, hdT10Id);
            ct1.put(DBHelper.FIELD_CHITIETHOADON_ID_DICH_VU, dvDienId);
            ct1.put(DBHelper.FIELD_CHITIETHOADON_SO_LUONG, 60);
            ct1.put(DBHelper.FIELD_CHITIETHOADON_THANH_TIEN, 210000);
            ct1.put(DBHelper.FIELD_CHITIETHOADON_CHI_SO_CU, 120);
            ct1.put(DBHelper.FIELD_CHITIETHOADON_CHI_SO_MOI, 180);
            db.insertWithOnConflict(DBHelper.TABLE_CHITIETHOADON, null, ct1, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues ct2 = new ContentValues();
            ct2.put(DBHelper.FIELD_CHITIETHOADON_ID_HOA_DON, hdT10Id);
            ct2.put(DBHelper.FIELD_CHITIETHOADON_ID_DICH_VU, dvNuocId);
            ct2.put(DBHelper.FIELD_CHITIETHOADON_SO_LUONG, 6);
            ct2.put(DBHelper.FIELD_CHITIETHOADON_THANH_TIEN, 90000);
            ct2.put(DBHelper.FIELD_CHITIETHOADON_CHI_SO_CU, 30);
            ct2.put(DBHelper.FIELD_CHITIETHOADON_CHI_SO_MOI, 36);
            db.insertWithOnConflict(DBHelper.TABLE_CHITIETHOADON, null, ct2, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues ct3 = new ContentValues();
            ct3.put(DBHelper.FIELD_CHITIETHOADON_ID_HOA_DON, hdT10Id);
            ct3.put(DBHelper.FIELD_CHITIETHOADON_ID_DICH_VU, dvWifiId);
            ct3.put(DBHelper.FIELD_CHITIETHOADON_SO_LUONG, 1);
            ct3.put(DBHelper.FIELD_CHITIETHOADON_THANH_TIEN, 50000);
            ct3.put(DBHelper.FIELD_CHITIETHOADON_CHI_SO_CU, 0);
            ct3.put(DBHelper.FIELD_CHITIETHOADON_CHI_SO_MOI, 0);
            db.insertWithOnConflict(DBHelper.TABLE_CHITIETHOADON, null, ct3, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues ct4 = new ContentValues();
            ct4.put(DBHelper.FIELD_CHITIETHOADON_ID_HOA_DON, hdT10Id);
            ct4.put(DBHelper.FIELD_CHITIETHOADON_ID_DICH_VU, dvRacId);
            ct4.put(DBHelper.FIELD_CHITIETHOADON_SO_LUONG, 1);
            ct4.put(DBHelper.FIELD_CHITIETHOADON_THANH_TIEN, 30000);
            ct4.put(DBHelper.FIELD_CHITIETHOADON_CHI_SO_CU, 0);
            ct4.put(DBHelper.FIELD_CHITIETHOADON_CHI_SO_MOI, 0);
            db.insertWithOnConflict(DBHelper.TABLE_CHITIETHOADON, null, ct4, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues ph = new ContentValues();
            ph.put(DBHelper.FIELD_PHANHOI_ID_PHONG, p101Id);
            ph.put(DBHelper.FIELD_PHANHOI_ID_KHACH_THUE, tenantId);
            ph.put(DBHelper.FIELD_PHANHOI_TIEU_DE, "Vòi nước bồn rửa chén rò rỉ");
            ph.put(DBHelper.FIELD_PHANHOI_NOI_DUNG, "Vòi nước bồn rửa chén bị rỉ nước liên tục, nhờ ban quản lý kiểm tra hỗ trợ thay gioăng cao su.");
            ph.put(DBHelper.FIELD_PHANHOI_NGAY_GUI, "2026-10-10 14:30:00");
            ph.put(DBHelper.FIELD_PHANHOI_TRANG_THAI_XU_LY, "CHO_XU_LY");
            db.insertWithOnConflict(DBHelper.TABLE_PHANHOI, null, ph, SQLiteDatabase.CONFLICT_IGNORE);

            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }
}
