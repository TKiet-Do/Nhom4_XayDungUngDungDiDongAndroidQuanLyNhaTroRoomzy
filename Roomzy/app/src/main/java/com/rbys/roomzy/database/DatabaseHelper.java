package com.rbys.roomzy.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "roomzy.db";
    private static final int DATABASE_VERSION = 2;
    private static DatabaseHelper instance;

    public static synchronized DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    private DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS taikhoan (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "ten_dang_nhap TEXT NOT NULL UNIQUE, " +
                "mat_khau TEXT NOT NULL, " +
                "ho_ten TEXT NOT NULL, " +
                "so_dien_thoai TEXT NOT NULL UNIQUE, " +
                "vai_tro TEXT NOT NULL, " +
                "trang_thai TEXT NOT NULL DEFAULT 'HOAT_DONG', " +
                "ma_otp TEXT, " +
                "thoi_gian_otp TEXT)");

        db.execSQL("CREATE TABLE IF NOT EXISTS phongtro (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_quan_ly INTEGER NOT NULL, " +
                "so_phong TEXT NOT NULL, " +
                "gia_thue_goc REAL NOT NULL, " +
                "dien_tich REAL, " +
                "suc_chua_toi_da INTEGER NOT NULL DEFAULT 2, " +
                "trang_thai TEXT NOT NULL DEFAULT 'TRONG', " +
                "ghi_chu TEXT, " +
                "FOREIGN KEY(id_quan_ly) REFERENCES taikhoan(id) ON DELETE CASCADE, " +
                "UNIQUE(id_quan_ly, so_phong))");

        db.execSQL("CREATE TABLE IF NOT EXISTS khachthue (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_tai_khoan INTEGER UNIQUE, " +
                "ho_va_ten TEXT NOT NULL, " +
                "so_dien_thoai TEXT NOT NULL, " +
                "so_cccd TEXT NOT NULL UNIQUE, " +
                "que_quan TEXT, " +
                "ngay_sinh TEXT, " +
                "FOREIGN KEY(id_tai_khoan) REFERENCES taikhoan(id) ON DELETE SET NULL)");

        db.execSQL("CREATE TABLE IF NOT EXISTS hopdong (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_phong INTEGER NOT NULL, " +
                "id_khach_thue INTEGER NOT NULL, " +
                "ngay_bat_dau TEXT NOT NULL, " +
                "ngay_ket_thuc TEXT NOT NULL, " +
                "tien_dat_coc REAL NOT NULL DEFAULT 0, " +
                "ky_han_dong_tien INTEGER NOT NULL DEFAULT 1, " +
                "trang_thai TEXT NOT NULL DEFAULT 'HIEU_LUC', " +
                "FOREIGN KEY(id_phong) REFERENCES phongtro(id) ON DELETE CASCADE, " +
                "FOREIGN KEY(id_khach_thue) REFERENCES khachthue(id) ON DELETE CASCADE)");

        db.execSQL("CREATE TABLE IF NOT EXISTS dichvu (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_quan_ly INTEGER NOT NULL, " +
                "ten_dich_vu TEXT NOT NULL, " +
                "don_gia REAL NOT NULL, " +
                "don_vi_tinh TEXT NOT NULL, " +
                "la_dich_vu_dong_ho INTEGER NOT NULL DEFAULT 0, " +
                "FOREIGN KEY(id_quan_ly) REFERENCES taikhoan(id) ON DELETE CASCADE, " +
                "UNIQUE(id_quan_ly, ten_dich_vu))");

        db.execSQL("CREATE TABLE IF NOT EXISTS hoadon (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_hop_dong INTEGER NOT NULL, " +
                "thang_nam TEXT NOT NULL, " +
                "tong_tien REAL NOT NULL DEFAULT 0, " +
                "trang_thai_thanh_toan TEXT NOT NULL DEFAULT 'CHUA_THU', " +
                "ngay_thanh_toan TEXT, " +
                "chi_so_dien_cu REAL NOT NULL DEFAULT 0, " +
                "chi_so_dien_moi REAL NOT NULL DEFAULT 0, " +
                "chi_so_nuoc_cu REAL NOT NULL DEFAULT 0, " +
                "chi_so_nuoc_moi REAL NOT NULL DEFAULT 0, " +
                "FOREIGN KEY(id_hop_dong) REFERENCES hopdong(id) ON DELETE CASCADE, " +
                "UNIQUE(id_hop_dong, thang_nam))");

        db.execSQL("CREATE TABLE IF NOT EXISTS chitiethoadon (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_hoa_don INTEGER NOT NULL, " +
                "id_dich_vu INTEGER NOT NULL, " +
                "so_luong REAL NOT NULL DEFAULT 1, " +
                "thanh_tien REAL NOT NULL, " +
                "FOREIGN KEY(id_hoa_don) REFERENCES hoadon(id) ON DELETE CASCADE, " +
                "FOREIGN KEY(id_dich_vu) REFERENCES dichvu(id) ON DELETE CASCADE, " +
                "UNIQUE(id_hoa_don, id_dich_vu))");

        db.execSQL("CREATE TABLE IF NOT EXISTS phanhoi (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_phong INTEGER NOT NULL, " +
                "id_khach_thue INTEGER NOT NULL, " +
                "tieu_de TEXT NOT NULL, " +
                "noi_dung TEXT NOT NULL, " +
                "hinh_anh TEXT, " +
                "ngay_gui TEXT NOT NULL, " +
                "trang_thai_xu_ly TEXT NOT NULL DEFAULT 'CHO_XU_LY', " +
                "FOREIGN KEY(id_phong) REFERENCES phongtro(id) ON DELETE CASCADE, " +
                "FOREIGN KEY(id_khach_thue) REFERENCES khachthue(id) ON DELETE CASCADE)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS chitiethoadon");
        db.execSQL("DROP TABLE IF EXISTS hoadon");
        db.execSQL("DROP TABLE IF EXISTS phanhoi");
        db.execSQL("DROP TABLE IF EXISTS hopdong");
        db.execSQL("DROP TABLE IF EXISTS dichvu");
        db.execSQL("DROP TABLE IF EXISTS khachthue");
        db.execSQL("DROP TABLE IF EXISTS phongtro");
        db.execSQL("DROP TABLE IF EXISTS taikhoan");
        onCreate(db);
    }

    @Override
    public void onOpen(SQLiteDatabase db) {
        super.onOpen(db);
        db.execSQL("PRAGMA foreign_keys=ON");
    }
}
