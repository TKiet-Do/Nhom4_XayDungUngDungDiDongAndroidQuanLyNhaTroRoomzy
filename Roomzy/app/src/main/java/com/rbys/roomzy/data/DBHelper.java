package com.rbys.roomzy.data;

import com.rbys.roomzy.model.*;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "roomzy.db";
    public static final int DATABASE_VERSION = 8;
    private static DBHelper instance;

    public static final String TABLE_TAIKHOAN = "taikhoan";
    public static final String TABLE_PHONGTRO = "phongtro";
    public static final String TABLE_KHACHTHUE = "khachthue";
    public static final String TABLE_HOPDONG = "hopdong";
    public static final String TABLE_DICHVU = "dichvu";
    public static final String TABLE_PHONGTRO_DICHVU = "phongtro_dichvu";
    public static final String TABLE_HOADON = "hoadon";
    public static final String TABLE_CHITIETHOADON = "chitiethoadon";
    public static final String TABLE_PHANHOI = "phanhoi";
    public static final String TABLE_YEU_CAU_THUE = "yeu_cau_thue";

    public static final String FIELD_TAIKHOAN_ID = "id";
    public static final String FIELD_TAIKHOAN_TEN_DANG_NHAP = "ten_dang_nhap";
    public static final String FIELD_TAIKHOAN_MAT_KHAU = "mat_khau";
    public static final String FIELD_TAIKHOAN_HO_TEN = "ho_ten";
    public static final String FIELD_TAIKHOAN_SO_DIEN_THOAI = "so_dien_thoai";
    public static final String FIELD_TAIKHOAN_EMAIL = "email";
    public static final String FIELD_TAIKHOAN_VAI_TRO = "vai_tro";
    public static final String FIELD_TAIKHOAN_TRANG_THAI = "trang_thai";
    public static final String FIELD_TAIKHOAN_MA_OTP = "ma_otp";
    public static final String FIELD_TAIKHOAN_THOI_GIAN_OTP = "thoi_gian_otp";

    public static final String FIELD_PHONGTRO_ID = "id";
    public static final String FIELD_PHONGTRO_ID_QUAN_LY = "id_quan_ly";
    public static final String FIELD_PHONGTRO_SO_PHONG = "so_phong";
    public static final String FIELD_PHONGTRO_GIA_THUE_GOC = "gia_thue_goc";
    public static final String FIELD_PHONGTRO_DIEN_TICH = "dien_tich";
    public static final String FIELD_PHONGTRO_SUC_CHUA_TOI_DA = "suc_chua_toi_da";
    public static final String FIELD_PHONGTRO_TRANG_THAI = "trang_thai";
    public static final String FIELD_PHONGTRO_GHI_CHU = "ghi_chu";

    public static final String FIELD_KHACHTHUE_ID = "id";
    public static final String FIELD_KHACHTHUE_ID_TAI_KHOAN = "id_tai_khoan";
    public static final String FIELD_KHACHTHUE_HO_VA_TEN = "ho_va_ten";
    public static final String FIELD_KHACHTHUE_SO_DIEN_THOAI = "so_dien_thoai";
    public static final String FIELD_KHACHTHUE_SO_CCCD = "so_cccd";
    public static final String FIELD_KHACHTHUE_QUE_QUAN = "que_quan";
    public static final String FIELD_KHACHTHUE_NGAY_SINH = "ngay_sinh";

    public static final String FIELD_HOPDONG_ID = "id";
    public static final String FIELD_HOPDONG_ID_PHONG = "id_phong";
    public static final String FIELD_HOPDONG_ID_KHACH_THUE = "id_khach_thue";
    public static final String FIELD_HOPDONG_NGAY_BAT_DAU = "ngay_bat_dau";
    public static final String FIELD_HOPDONG_NGAY_KET_THUC = "ngay_ket_thuc";
    public static final String FIELD_HOPDONG_TIEN_DAT_COC = "tien_dat_coc";
    public static final String FIELD_HOPDONG_KY_HAN_DONG_TIEN = "ky_han_dong_tien";
    public static final String FIELD_HOPDONG_TRANG_THAI = "trang_thai";

    public static final String FIELD_DICHVU_ID = "id";
    public static final String FIELD_DICHVU_ID_QUAN_LY = "id_quan_ly";
    public static final String FIELD_DICHVU_TEN_DICH_VU = "ten_dich_vu";
    public static final String FIELD_DICHVU_DON_GIA = "don_gia";
    public static final String FIELD_DICHVU_DON_VI_TINH = "don_vi_tinh";
    public static final String FIELD_DICHVU_LA_DICH_VU_DONG_HO = "la_dich_vu_dong_ho";

    public static final String FIELD_PHONGTRO_DICHVU_ID = "id";
    public static final String FIELD_PHONGTRO_DICHVU_ID_PHONG = "id_phong";
    public static final String FIELD_PHONGTRO_DICHVU_ID_DICH_VU = "id_dich_vu";
    public static final String FIELD_PHONGTRO_DICHVU_SO_LUONG = "so_luong";
    public static final String FIELD_PHONGTRO_DICHVU_GHI_CHU = "ghi_chu";

    public static final String FIELD_HOADON_ID = "id";
    public static final String FIELD_HOADON_ID_HOP_DONG = "id_hop_dong";
    public static final String FIELD_HOADON_THANG_NAM = "thang_nam";
    public static final String FIELD_HOADON_TONG_TIEN = "tong_tien";
    public static final String FIELD_HOADON_TRANG_THAI_THANH_TOAN = "trang_thai_thanh_toan";
    public static final String FIELD_HOADON_NGAY_THANH_TOAN = "ngay_thanh_toan";


    public static final String FIELD_CHITIETHOADON_ID = "id";
    public static final String FIELD_CHITIETHOADON_ID_HOA_DON = "id_hoa_don";
    public static final String FIELD_CHITIETHOADON_ID_DICH_VU = "id_dich_vu";
    public static final String FIELD_CHITIETHOADON_SO_LUONG = "so_luong";
    public static final String FIELD_CHITIETHOADON_THANH_TIEN = "thanh_tien";
    public static final String FIELD_CHITIETHOADON_CHI_SO_CU = "chi_so_cu";
    public static final String FIELD_CHITIETHOADON_CHI_SO_MOI = "chi_so_moi";
    public static final String FIELD_CHITIETHOADON_DON_GIA = "don_gia";

    public static final String FIELD_PHANHOI_ID = "id";
    public static final String FIELD_PHANHOI_ID_PHONG = "id_phong";
    public static final String FIELD_PHANHOI_ID_KHACH_THUE = "id_khach_thue";
    public static final String FIELD_PHANHOI_TIEU_DE = "tieu_de";
    public static final String FIELD_PHANHOI_NOI_DUNG = "noi_dung";
    public static final String FIELD_PHANHOI_HINH_ANH = "hinh_anh";
    public static final String FIELD_PHANHOI_NGAY_GUI = "ngay_gui";
    public static final String FIELD_PHANHOI_TRANG_THAI_XU_LY = "trang_thai_xu_ly";

    public static final String FIELD_YCT_ID = "id";
    public static final String FIELD_YCT_ID_PHONG = "id_phong";
    public static final String FIELD_YCT_ID_KHACH_THUE = "id_khach_thue";
    public static final String FIELD_YCT_NGAY_GUI = "ngay_gui";
    public static final String FIELD_YCT_GHI_CHU = "ghi_chu";
    public static final String FIELD_YCT_TRANG_THAI = "trang_thai";

    public static synchronized DBHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DBHelper(context.getApplicationContext());
        }
        return instance;
    }

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        ArrayList<String> queryList = new ArrayList<>();

        queryList.add("CREATE TABLE IF NOT EXISTS " + TABLE_TAIKHOAN + " (" +
                FIELD_TAIKHOAN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                FIELD_TAIKHOAN_TEN_DANG_NHAP + " TEXT NOT NULL UNIQUE, " +
                FIELD_TAIKHOAN_MAT_KHAU + " TEXT NOT NULL, " +
                FIELD_TAIKHOAN_HO_TEN + " TEXT NOT NULL, " +
                FIELD_TAIKHOAN_SO_DIEN_THOAI + " TEXT NOT NULL UNIQUE, " +
                FIELD_TAIKHOAN_EMAIL + " TEXT, " +
                FIELD_TAIKHOAN_VAI_TRO + " TEXT NOT NULL, " +
                FIELD_TAIKHOAN_TRANG_THAI + " TEXT NOT NULL DEFAULT 'HOAT_DONG', " +
                FIELD_TAIKHOAN_MA_OTP + " TEXT, " +
                FIELD_TAIKHOAN_THOI_GIAN_OTP + " TEXT)");

        queryList.add("CREATE TABLE IF NOT EXISTS " + TABLE_PHONGTRO + " (" +
                FIELD_PHONGTRO_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                FIELD_PHONGTRO_ID_QUAN_LY + " INTEGER NOT NULL, " +
                FIELD_PHONGTRO_SO_PHONG + " TEXT NOT NULL, " +
                FIELD_PHONGTRO_GIA_THUE_GOC + " REAL NOT NULL, " +
                FIELD_PHONGTRO_DIEN_TICH + " REAL, " +
                FIELD_PHONGTRO_SUC_CHUA_TOI_DA + " INTEGER NOT NULL DEFAULT 2, " +
                FIELD_PHONGTRO_TRANG_THAI + " TEXT NOT NULL DEFAULT 'TRONG', " +
                FIELD_PHONGTRO_GHI_CHU + " TEXT, " +
                "FOREIGN KEY(" + FIELD_PHONGTRO_ID_QUAN_LY + ") REFERENCES " + TABLE_TAIKHOAN + "(" + FIELD_TAIKHOAN_ID + ") ON DELETE CASCADE, " +
                "UNIQUE(" + FIELD_PHONGTRO_ID_QUAN_LY + ", " + FIELD_PHONGTRO_SO_PHONG + "))");

        queryList.add("CREATE TABLE IF NOT EXISTS " + TABLE_KHACHTHUE + " (" +
                FIELD_KHACHTHUE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                FIELD_KHACHTHUE_ID_TAI_KHOAN + " INTEGER UNIQUE, " +
                FIELD_KHACHTHUE_HO_VA_TEN + " TEXT NOT NULL, " +
                FIELD_KHACHTHUE_SO_DIEN_THOAI + " TEXT NOT NULL, " +
                FIELD_KHACHTHUE_SO_CCCD + " TEXT NOT NULL UNIQUE, " +
                FIELD_KHACHTHUE_QUE_QUAN + " TEXT, " +
                FIELD_KHACHTHUE_NGAY_SINH + " TEXT, " +
                "FOREIGN KEY(" + FIELD_KHACHTHUE_ID_TAI_KHOAN + ") REFERENCES " + TABLE_TAIKHOAN + "(" + FIELD_TAIKHOAN_ID + ") ON DELETE SET NULL)");

        queryList.add("CREATE TABLE IF NOT EXISTS " + TABLE_HOPDONG + " (" +
                FIELD_HOPDONG_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                FIELD_HOPDONG_ID_PHONG + " INTEGER NOT NULL, " +
                FIELD_HOPDONG_ID_KHACH_THUE + " INTEGER NOT NULL, " +
                FIELD_HOPDONG_NGAY_BAT_DAU + " TEXT NOT NULL, " +
                FIELD_HOPDONG_NGAY_KET_THUC + " TEXT NOT NULL, " +
                FIELD_HOPDONG_TIEN_DAT_COC + " REAL NOT NULL DEFAULT 0, " +
                FIELD_HOPDONG_KY_HAN_DONG_TIEN + " INTEGER NOT NULL DEFAULT 1, " +
                FIELD_HOPDONG_TRANG_THAI + " TEXT NOT NULL DEFAULT 'HIEU_LUC', " +
                "FOREIGN KEY(" + FIELD_HOPDONG_ID_PHONG + ") REFERENCES " + TABLE_PHONGTRO + "(" + FIELD_PHONGTRO_ID + ") ON DELETE CASCADE, " +
                "FOREIGN KEY(" + FIELD_HOPDONG_ID_KHACH_THUE + ") REFERENCES " + TABLE_KHACHTHUE + "(" + FIELD_KHACHTHUE_ID + ") ON DELETE CASCADE)");

        queryList.add("CREATE TABLE IF NOT EXISTS " + TABLE_DICHVU + " (" +
                FIELD_DICHVU_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                FIELD_DICHVU_ID_QUAN_LY + " INTEGER NOT NULL, " +
                FIELD_DICHVU_TEN_DICH_VU + " TEXT NOT NULL, " +
                FIELD_DICHVU_DON_GIA + " REAL NOT NULL, " +
                FIELD_DICHVU_DON_VI_TINH + " TEXT NOT NULL, " +
                FIELD_DICHVU_LA_DICH_VU_DONG_HO + " INTEGER NOT NULL DEFAULT 0, " +
                "FOREIGN KEY(" + FIELD_DICHVU_ID_QUAN_LY + ") REFERENCES " + TABLE_TAIKHOAN + "(" + FIELD_TAIKHOAN_ID + ") ON DELETE CASCADE, " +
                "UNIQUE(" + FIELD_DICHVU_ID_QUAN_LY + ", " + FIELD_DICHVU_TEN_DICH_VU + "))");

        queryList.add("CREATE TABLE IF NOT EXISTS " + TABLE_PHONGTRO_DICHVU + " (" +
                FIELD_PHONGTRO_DICHVU_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                FIELD_PHONGTRO_DICHVU_ID_PHONG + " INTEGER NOT NULL, " +
                FIELD_PHONGTRO_DICHVU_ID_DICH_VU + " INTEGER NOT NULL, " +
                FIELD_PHONGTRO_DICHVU_SO_LUONG + " REAL NOT NULL DEFAULT 1, " +
                FIELD_PHONGTRO_DICHVU_GHI_CHU + " TEXT, " +
                "FOREIGN KEY(" + FIELD_PHONGTRO_DICHVU_ID_PHONG + ") REFERENCES " + TABLE_PHONGTRO + "(" + FIELD_PHONGTRO_ID + ") ON DELETE CASCADE, " +
                "FOREIGN KEY(" + FIELD_PHONGTRO_DICHVU_ID_DICH_VU + ") REFERENCES " + TABLE_DICHVU + "(" + FIELD_DICHVU_ID + ") ON DELETE CASCADE, " +
                "UNIQUE(" + FIELD_PHONGTRO_DICHVU_ID_PHONG + ", " + FIELD_PHONGTRO_DICHVU_ID_DICH_VU + "))");

        queryList.add("CREATE TABLE IF NOT EXISTS " + TABLE_HOADON + " (" +
                FIELD_HOADON_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                FIELD_HOADON_ID_HOP_DONG + " INTEGER NOT NULL, " +
                FIELD_HOADON_THANG_NAM + " TEXT NOT NULL, " +
                FIELD_HOADON_TONG_TIEN + " REAL NOT NULL DEFAULT 0, " +
                FIELD_HOADON_TRANG_THAI_THANH_TOAN + " TEXT NOT NULL DEFAULT 'CHUA_THU', " +
                FIELD_HOADON_NGAY_THANH_TOAN + " TEXT, " +
                "FOREIGN KEY(" + FIELD_HOADON_ID_HOP_DONG + ") REFERENCES " + TABLE_HOPDONG + "(" + FIELD_HOPDONG_ID + ") ON DELETE CASCADE, " +
                "UNIQUE(" + FIELD_HOADON_ID_HOP_DONG + ", " + FIELD_HOADON_THANG_NAM + "))");

        queryList.add("CREATE TABLE IF NOT EXISTS " + TABLE_CHITIETHOADON + " (" +
                FIELD_CHITIETHOADON_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                FIELD_CHITIETHOADON_ID_HOA_DON + " INTEGER NOT NULL, " +
                FIELD_CHITIETHOADON_ID_DICH_VU + " INTEGER NOT NULL, " +
                FIELD_CHITIETHOADON_SO_LUONG + " REAL NOT NULL DEFAULT 1, " +
                FIELD_CHITIETHOADON_THANH_TIEN + " REAL NOT NULL, " +
                FIELD_CHITIETHOADON_DON_GIA + " REAL NOT NULL DEFAULT 0, " +
                FIELD_CHITIETHOADON_CHI_SO_CU + " REAL DEFAULT 0, " +
                FIELD_CHITIETHOADON_CHI_SO_MOI + " REAL DEFAULT 0, " +
                "FOREIGN KEY(" + FIELD_CHITIETHOADON_ID_HOA_DON + ") REFERENCES " + TABLE_HOADON + "(" + FIELD_HOADON_ID + ") ON DELETE CASCADE, " +
                "FOREIGN KEY(" + FIELD_CHITIETHOADON_ID_DICH_VU + ") REFERENCES " + TABLE_DICHVU + "(" + FIELD_DICHVU_ID + ") ON DELETE CASCADE, " +
                "UNIQUE(" + FIELD_CHITIETHOADON_ID_HOA_DON + ", " + FIELD_CHITIETHOADON_ID_DICH_VU + "))");

        queryList.add("CREATE TABLE IF NOT EXISTS " + TABLE_PHANHOI + " (" +
                FIELD_PHANHOI_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                FIELD_PHANHOI_ID_PHONG + " INTEGER NOT NULL, " +
                FIELD_PHANHOI_ID_KHACH_THUE + " INTEGER NOT NULL, " +
                FIELD_PHANHOI_TIEU_DE + " TEXT NOT NULL, " +
                FIELD_PHANHOI_NOI_DUNG + " TEXT NOT NULL, " +
                FIELD_PHANHOI_HINH_ANH + " TEXT, " +
                FIELD_PHANHOI_NGAY_GUI + " TEXT NOT NULL, " +
                FIELD_PHANHOI_TRANG_THAI_XU_LY + " TEXT NOT NULL DEFAULT 'CHO_XU_LY', " +
                "FOREIGN KEY(" + FIELD_PHANHOI_ID_PHONG + ") REFERENCES " + TABLE_PHONGTRO + "(" + FIELD_PHONGTRO_ID + ") ON DELETE CASCADE, " +
                "FOREIGN KEY(" + FIELD_PHANHOI_ID_KHACH_THUE + ") REFERENCES " + TABLE_KHACHTHUE + "(" + FIELD_KHACHTHUE_ID + ") ON DELETE CASCADE)");

        queryList.add("CREATE TABLE IF NOT EXISTS " + TABLE_YEU_CAU_THUE + " (" +
                FIELD_YCT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                FIELD_YCT_ID_PHONG + " INTEGER NOT NULL, " +
                FIELD_YCT_ID_KHACH_THUE + " INTEGER NOT NULL, " +
                FIELD_YCT_NGAY_GUI + " TEXT NOT NULL, " +
                FIELD_YCT_GHI_CHU + " TEXT, " +
                FIELD_YCT_TRANG_THAI + " TEXT NOT NULL DEFAULT 'CHO_DUYET', " +
                "FOREIGN KEY(" + FIELD_YCT_ID_PHONG + ") REFERENCES " + TABLE_PHONGTRO + "(" + FIELD_PHONGTRO_ID + ") ON DELETE CASCADE, " +
                "FOREIGN KEY(" + FIELD_YCT_ID_KHACH_THUE + ") REFERENCES " + TABLE_KHACHTHUE + "(" + FIELD_KHACHTHUE_ID + ") ON DELETE CASCADE)");

        for (String sql : queryList) {
            db.execSQL(sql);
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_YEU_CAU_THUE);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CHITIETHOADON);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HOADON);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PHANHOI);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HOPDONG);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PHONGTRO_DICHVU);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DICHVU);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_KHACHTHUE);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PHONGTRO);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TAIKHOAN);
        onCreate(db);
    }

    @Override
    public void onOpen(SQLiteDatabase db) {
        super.onOpen(db);
        db.execSQL("PRAGMA foreign_keys=ON;");
    }
}
