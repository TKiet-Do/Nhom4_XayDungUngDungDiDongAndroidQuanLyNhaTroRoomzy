package com.rbys.roomzy.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.rbys.roomzy.model.PhongTroDichVu;

import java.util.ArrayList;
import java.util.List;

public class PhongTroDichVuDataSource {

    private Context context;
    private DBHelper dbHelper;
    private SQLiteDatabase database;

    public PhongTroDichVuDataSource(Context context) {
        this.context = context;
        this.dbHelper = DBHelper.getInstance(context);
    }

    public PhongTroDichVuDataSource open() throws SQLException {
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

    public long them(PhongTroDichVu ptdv) {
        SQLiteDatabase db = getDb();
        ContentValues values = new ContentValues();
        values.put(DBHelper.FIELD_PHONGTRO_DICHVU_ID_PHONG, ptdv.getIdPhong());
        values.put(DBHelper.FIELD_PHONGTRO_DICHVU_ID_DICH_VU, ptdv.getIdDichVu());
        values.put(DBHelper.FIELD_PHONGTRO_DICHVU_SO_LUONG, ptdv.getSoLuong() > 0 ? ptdv.getSoLuong() : 1);
        values.put(DBHelper.FIELD_PHONGTRO_DICHVU_GHI_CHU, ptdv.getGhiChu());
        return db.insertWithOnConflict(DBHelper.TABLE_PHONGTRO_DICHVU, null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public boolean xoa(int idPhong, int idDichVu) {
        SQLiteDatabase db = getDb();
        return db.delete(DBHelper.TABLE_PHONGTRO_DICHVU,
                DBHelper.FIELD_PHONGTRO_DICHVU_ID_PHONG + " = ? AND " + DBHelper.FIELD_PHONGTRO_DICHVU_ID_DICH_VU + " = ?",
                new String[]{String.valueOf(idPhong), String.valueOf(idDichVu)}) > 0;
    }

    public boolean xoaTheoPhong(int idPhong) {
        SQLiteDatabase db = getDb();
        return db.delete(DBHelper.TABLE_PHONGTRO_DICHVU,
                DBHelper.FIELD_PHONGTRO_DICHVU_ID_PHONG + " = ?",
                new String[]{String.valueOf(idPhong)}) > 0;
    }

    public boolean xoaTheoDichVu(int idDichVu) {
        SQLiteDatabase db = getDb();
        return db.delete(DBHelper.TABLE_PHONGTRO_DICHVU,
                DBHelper.FIELD_PHONGTRO_DICHVU_ID_DICH_VU + " = ?",
                new String[]{String.valueOf(idDichVu)}) > 0;
    }

    public List<PhongTroDichVu> layTheoPhong(int idPhong) {
        List<PhongTroDichVu> list = new ArrayList<>();
        SQLiteDatabase db = getDb();
        String sql = "SELECT ptdv.*, dv." + DBHelper.FIELD_DICHVU_TEN_DICH_VU + ", dv." + DBHelper.FIELD_DICHVU_DON_GIA +
                ", dv." + DBHelper.FIELD_DICHVU_DON_VI_TINH + ", dv." + DBHelper.FIELD_DICHVU_LA_DICH_VU_DONG_HO +
                " FROM " + DBHelper.TABLE_PHONGTRO_DICHVU + " ptdv " +
                " INNER JOIN " + DBHelper.TABLE_DICHVU + " dv ON ptdv." + DBHelper.FIELD_PHONGTRO_DICHVU_ID_DICH_VU + " = dv." + DBHelper.FIELD_DICHVU_ID +
                " WHERE ptdv." + DBHelper.FIELD_PHONGTRO_DICHVU_ID_PHONG + " = ?" +
                " ORDER BY dv." + DBHelper.FIELD_DICHVU_LA_DICH_VU_DONG_HO + " DESC, dv." + DBHelper.FIELD_DICHVU_TEN_DICH_VU + " ASC";
        Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(idPhong)});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                PhongTroDichVu ptdv = new PhongTroDichVu();
                ptdv.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_DICHVU_ID)));
                ptdv.setIdPhong(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_DICHVU_ID_PHONG)));
                ptdv.setIdDichVu(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_DICHVU_ID_DICH_VU)));
                ptdv.setSoLuong(cursor.getDouble(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_DICHVU_SO_LUONG)));
                ptdv.setGhiChu(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_DICHVU_GHI_CHU)));

                ptdv.setTenDichVu(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_DICHVU_TEN_DICH_VU)));
                ptdv.setDonGia(cursor.getDouble(cursor.getColumnIndexOrThrow(DBHelper.FIELD_DICHVU_DON_GIA)));
                ptdv.setDonViTinh(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_DICHVU_DON_VI_TINH)));
                ptdv.setLaDichVuDongHo(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_DICHVU_LA_DICH_VU_DONG_HO)));

                list.add(ptdv);
            }
            cursor.close();
        }
        return list;
    }

    public List<PhongTroDichVu> layTheoDichVu(int idDichVu) {
        List<PhongTroDichVu> list = new ArrayList<>();
        SQLiteDatabase db = getDb();
        String sql = "SELECT ptdv.*, pt." + DBHelper.FIELD_PHONGTRO_SO_PHONG +
                " FROM " + DBHelper.TABLE_PHONGTRO_DICHVU + " ptdv " +
                " INNER JOIN " + DBHelper.TABLE_PHONGTRO + " pt ON ptdv." + DBHelper.FIELD_PHONGTRO_DICHVU_ID_PHONG + " = pt." + DBHelper.FIELD_PHONGTRO_ID +
                " WHERE ptdv." + DBHelper.FIELD_PHONGTRO_DICHVU_ID_DICH_VU + " = ?" +
                " ORDER BY pt." + DBHelper.FIELD_PHONGTRO_SO_PHONG + " ASC";
        Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(idDichVu)});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                PhongTroDichVu ptdv = new PhongTroDichVu();
                ptdv.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_DICHVU_ID)));
                ptdv.setIdPhong(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_DICHVU_ID_PHONG)));
                ptdv.setIdDichVu(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_DICHVU_ID_DICH_VU)));
                ptdv.setSoLuong(cursor.getDouble(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_DICHVU_SO_LUONG)));
                ptdv.setGhiChu(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_DICHVU_GHI_CHU)));
                ptdv.setSoPhong(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.FIELD_PHONGTRO_SO_PHONG)));
                list.add(ptdv);
            }
            cursor.close();
        }
        return list;
    }

    public int demSoPhongTheoDichVu(int idDichVu) {
        SQLiteDatabase db = getDb();
        String sql = "SELECT COUNT(*) FROM " + DBHelper.TABLE_PHONGTRO_DICHVU +
                " WHERE " + DBHelper.FIELD_PHONGTRO_DICHVU_ID_DICH_VU + " = ?";
        Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(idDichVu)});
        int count = 0;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
            cursor.close();
        }
        return count;
    }

    public List<Integer> layDanhSachIdPhongTheoDichVu(int idDichVu) {
        List<Integer> list = new ArrayList<>();
        SQLiteDatabase db = getDb();
        Cursor cursor = db.query(DBHelper.TABLE_PHONGTRO_DICHVU,
                new String[]{DBHelper.FIELD_PHONGTRO_DICHVU_ID_PHONG},
                DBHelper.FIELD_PHONGTRO_DICHVU_ID_DICH_VU + " = ?",
                new String[]{String.valueOf(idDichVu)}, null, null, null);
        if (cursor != null) {
            while (cursor.moveToNext()) {
                list.add(cursor.getInt(0));
            }
            cursor.close();
        }
        return list;
    }

    public void capNhatApDungChoDichVu(int idDichVu, List<Integer> idPhongList) {
        SQLiteDatabase db = getDb();
        db.beginTransaction();
        try {
            db.delete(DBHelper.TABLE_PHONGTRO_DICHVU,
                    DBHelper.FIELD_PHONGTRO_DICHVU_ID_DICH_VU + " = ?",
                    new String[]{String.valueOf(idDichVu)});

            if (idPhongList != null) {
                for (Integer idPhong : idPhongList) {
                    ContentValues v = new ContentValues();
                    v.put(DBHelper.FIELD_PHONGTRO_DICHVU_ID_PHONG, idPhong);
                    v.put(DBHelper.FIELD_PHONGTRO_DICHVU_ID_DICH_VU, idDichVu);
                    v.put(DBHelper.FIELD_PHONGTRO_DICHVU_SO_LUONG, 1);
                    db.insertWithOnConflict(DBHelper.TABLE_PHONGTRO_DICHVU, null, v, SQLiteDatabase.CONFLICT_REPLACE);
                }
            }
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    public void capNhatApDungChoPhong(int idPhong, List<PhongTroDichVu> listDichVu) {
        SQLiteDatabase db = getDb();
        db.beginTransaction();
        try {
            db.delete(DBHelper.TABLE_PHONGTRO_DICHVU,
                    DBHelper.FIELD_PHONGTRO_DICHVU_ID_PHONG + " = ?",
                    new String[]{String.valueOf(idPhong)});

            if (listDichVu != null) {
                for (PhongTroDichVu ptdv : listDichVu) {
                    ContentValues v = new ContentValues();
                    v.put(DBHelper.FIELD_PHONGTRO_DICHVU_ID_PHONG, idPhong);
                    v.put(DBHelper.FIELD_PHONGTRO_DICHVU_ID_DICH_VU, ptdv.getIdDichVu());
                    v.put(DBHelper.FIELD_PHONGTRO_DICHVU_SO_LUONG, ptdv.getSoLuong() > 0 ? ptdv.getSoLuong() : 1);
                    v.put(DBHelper.FIELD_PHONGTRO_DICHVU_GHI_CHU, ptdv.getGhiChu());
                    db.insertWithOnConflict(DBHelper.TABLE_PHONGTRO_DICHVU, null, v, SQLiteDatabase.CONFLICT_REPLACE);
                }
            }
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }
}
