package com.rbys.roomzy.data;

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
        boolean hasRichData = false;
        if (cursor != null) {
            if (cursor.moveToFirst() && cursor.getInt(0) > 2) {
                hasRichData = true;
            }
            cursor.close();
        }

        if (hasRichData) return;

        db.delete(DBHelper.TABLE_CHITIETHOADON, null, null);
        db.delete(DBHelper.TABLE_HOADON, null, null);
        db.delete(DBHelper.TABLE_PHANHOI, null, null);
        db.delete(DBHelper.TABLE_HOPDONG, null, null);
        db.delete(DBHelper.TABLE_PHONGTRO_DICHVU, null, null);
        db.delete(DBHelper.TABLE_DICHVU, null, null);
        db.delete(DBHelper.TABLE_KHACHTHUE, null, null);
        db.delete(DBHelper.TABLE_PHONGTRO, null, null);
        db.delete(DBHelper.TABLE_TAIKHOAN, null, null);

        db.beginTransaction();
        try {
            String passwordHash = BCrypt.withDefaults().hashToString(12, "Password123@".toCharArray());

            ContentValues admin1 = new ContentValues();
            admin1.put(DBHelper.FIELD_TAIKHOAN_TEN_DANG_NHAP, "chutro1");
            admin1.put(DBHelper.FIELD_TAIKHOAN_MAT_KHAU, passwordHash);
            admin1.put(DBHelper.FIELD_TAIKHOAN_HO_TEN, "Huỳnh Đăng Khoa");
            admin1.put(DBHelper.FIELD_TAIKHOAN_SO_DIEN_THOAI, "0373819370");
            admin1.put(DBHelper.FIELD_TAIKHOAN_EMAIL, "dangkhoaforhost@gmail.com");
            admin1.put(DBHelper.FIELD_TAIKHOAN_VAI_TRO, "QUANLY");
            admin1.put(DBHelper.FIELD_TAIKHOAN_TRANG_THAI, "HOAT_DONG");
            long adminId = db.insertWithOnConflict(DBHelper.TABLE_TAIKHOAN, null, admin1, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues admin2 = new ContentValues();
            admin2.put(DBHelper.FIELD_TAIKHOAN_TEN_DANG_NHAP, "chutro2");
            admin2.put(DBHelper.FIELD_TAIKHOAN_MAT_KHAU, passwordHash);
            admin2.put(DBHelper.FIELD_TAIKHOAN_HO_TEN, "Đỗ Tuấn Kiệt");
            admin2.put(DBHelper.FIELD_TAIKHOAN_SO_DIEN_THOAI, "0819450339");
            admin2.put(DBHelper.FIELD_TAIKHOAN_EMAIL, "kietdt3@gmail.com");
            admin2.put(DBHelper.FIELD_TAIKHOAN_VAI_TRO, "QUANLY");
            admin2.put(DBHelper.FIELD_TAIKHOAN_TRANG_THAI, "HOAT_DONG");
            db.insertWithOnConflict(DBHelper.TABLE_TAIKHOAN, null, admin2, SQLiteDatabase.CONFLICT_IGNORE);

            long dvDienId = insertDichVu(db, adminId, "Điện sinh hoạt", 3500, "kWh", 1);
            long dvNuocId = insertDichVu(db, adminId, "Nước máy", 15000, "Khối", 1);
            long dvWifiId = insertDichVu(db, adminId, "Wifi cáp quang", 50000, "Phòng", 0);
            long dvRacId = insertDichVu(db, adminId, "Vệ sinh - Rác", 30000, "Phòng", 0);
            long dvXeId = insertDichVu(db, adminId, "Giữ xe máy", 100000, "Xe", 0);
            long dvQlyId = insertDichVu(db, adminId, "Phí quản lý & bảo trì", 50000, "Phòng", 0);

            ContentValues defaultTenantAcc = new ContentValues();
            defaultTenantAcc.put(DBHelper.FIELD_TAIKHOAN_TEN_DANG_NHAP, "khach1");
            defaultTenantAcc.put(DBHelper.FIELD_TAIKHOAN_MAT_KHAU, passwordHash);
            defaultTenantAcc.put(DBHelper.FIELD_TAIKHOAN_HO_TEN, "Trần Thị Thuê Phòng");
            defaultTenantAcc.put(DBHelper.FIELD_TAIKHOAN_SO_DIEN_THOAI, "0987654321");
            defaultTenantAcc.put(DBHelper.FIELD_TAIKHOAN_VAI_TRO, "NGUOITHUE");
            defaultTenantAcc.put(DBHelper.FIELD_TAIKHOAN_TRANG_THAI, "HOAT_DONG");
            long defaultTenantAccId = db.insertWithOnConflict(DBHelper.TABLE_TAIKHOAN, null, defaultTenantAcc, SQLiteDatabase.CONFLICT_IGNORE);

            ContentValues defaultTenant = new ContentValues();
            defaultTenant.put(DBHelper.FIELD_KHACHTHUE_ID_TAI_KHOAN, defaultTenantAccId);
            defaultTenant.put(DBHelper.FIELD_KHACHTHUE_HO_VA_TEN, "Trần Thị Thuê Phòng");
            defaultTenant.put(DBHelper.FIELD_KHACHTHUE_SO_DIEN_THOAI, "0987654321");
            defaultTenant.put(DBHelper.FIELD_KHACHTHUE_SO_CCCD, "079201001234");
            defaultTenant.put(DBHelper.FIELD_KHACHTHUE_QUE_QUAN, "Bình Dương");
            defaultTenant.put(DBHelper.FIELD_KHACHTHUE_NGAY_SINH, "2001-05-15");
            long defaultTenantId = db.insertWithOnConflict(DBHelper.TABLE_KHACHTHUE, null, defaultTenant, SQLiteDatabase.CONFLICT_IGNORE);

            long[] tenantIds = new long[60];
            tenantIds[0] = defaultTenantId;
            tenantIds[1] = insertKhachThue(db, passwordHash, "khach2", "Cao Hoàng Anh Vũ", "0981000000", "079203010159", "TP. Hồ Chí Minh", "2002-01-01");
            tenantIds[2] = insertKhachThue(db, passwordHash, "khach3", "Phạm Minh Đức", "0981012345", "079203010207", "Bình Dương", "2003-08-12");
            tenantIds[3] = insertKhachThue(db, passwordHash, "khach4", "Trần Duy Long", "0981024690", "079203010280", "Đồng Nai", "2004-03-23");
            tenantIds[4] = insertKhachThue(db, passwordHash, "khach5", "Nguyễn Việt Tiến", "0981037035", "079203010369", "Long An", "2005-10-06");
            tenantIds[5] = insertKhachThue(db, passwordHash, "khach6", "Nguyễn Trọng Hiếu", "0981049380", "079203010222", "Tiền Giang", "2002-05-17");
            tenantIds[6] = insertKhachThue(db, passwordHash, "khach7", "Phạm Trung Tín", "0981061725", "079203010373", "Cần Thơ", "2003-12-28");
            tenantIds[7] = insertKhachThue(db, passwordHash, "khach8", "Nguyễn Hoàng Nhật Nam", "0981074070", "079203010297", "Bến Tre", "2004-07-11");
            tenantIds[8] = insertKhachThue(db, passwordHash, "khach9", "Huỳnh Đăng Khoa", "0981086415", "079203010254", "Tây Ninh", "2005-02-22");
            tenantIds[9] = insertKhachThue(db, passwordHash, "khach10", "Đỗ Tuấn Kiệt", "0981098760", "079203010265", "Lâm Đồng", "2002-09-05");
            tenantIds[10] = insertKhachThue(db, passwordHash, "khach11", "Huỳnh Trung Tín", "0981111105", "079203010372", "Đắk Lắk", "2003-04-16");
            tenantIds[11] = insertKhachThue(db, passwordHash, "khach12", "Đinh Tấn Minh", "0981123450", "079203010289", "Bình Định", "2004-11-27");
            tenantIds[12] = insertKhachThue(db, passwordHash, "khach13", "Lạc Tô Minh", "0981135795", "079203010293", "Quảng Nam", "2005-06-10");
            tenantIds[13] = insertKhachThue(db, passwordHash, "khach14", "Trần Nguyễn Minh Nghĩa", "0981148140", "079203010303", "Đà Nẵng", "2002-01-21");
            tenantIds[14] = insertKhachThue(db, passwordHash, "khach15", "Lê Văn Nãm", "0981160485", "079203010299", "Khánh Hòa", "2003-08-04");
            tenantIds[15] = insertKhachThue(db, passwordHash, "khach16", "Nguyễn Anh Thư", "0981172830", "079203010356", "Bà Rịa - Vũng Tàu", "2004-03-15");
            tenantIds[16] = insertKhachThue(db, passwordHash, "khach17", "Nguyễn Hoàng Thanh Nhã", "0981185175", "079203010306", "An Giang", "2005-10-26");
            tenantIds[17] = insertKhachThue(db, passwordHash, "khach18", "Bùi Thị Yến Nhi", "0981197520", "079203010308", "Kiên Giang", "2002-05-09");
            tenantIds[18] = insertKhachThue(db, passwordHash, "khach19", "Lê Bá Đại", "0981209865", "079203010188", "Vĩnh Long", "2003-12-20");
            tenantIds[19] = insertKhachThue(db, passwordHash, "khach20", "Nguyễn Phúc Anh Khoa", "0981222210", "079203010259", "Hậu Giang", "2004-07-03");
            tenantIds[20] = insertKhachThue(db, passwordHash, "khach21", "Hà Hoàng Thịnh Vượng", "0981234555", "079203010404", "Bình Phước", "2005-02-14");
            tenantIds[21] = insertKhachThue(db, passwordHash, "khach22", "Lê Như Tuấn", "0981246900", "079203010391", "TP. Hồ Chí Minh", "2002-09-25");
            tenantIds[22] = insertKhachThue(db, passwordHash, "khach23", "Nguyễn Hoàng Thiện", "0981259245", "079203010352", "Bình Dương", "2003-04-08");
            tenantIds[23] = insertKhachThue(db, passwordHash, "khach24", "Hoàng Thanh Phong", "0981271590", "079203010097", "Đồng Nai", "2004-11-19");
            tenantIds[24] = insertKhachThue(db, passwordHash, "khach25", "Nguyễn Bảo Dương", "0981283935", "079203010187", "Long An", "2005-06-02");
            tenantIds[25] = insertKhachThue(db, passwordHash, "khach26", "Nguyễn Ngọc Trâm", "0981296280", "079203010379", "Tiền Giang", "2002-01-13");
            tenantIds[26] = insertKhachThue(db, passwordHash, "khach27", "Nguyễn Hồ Anh Khoa", "0981308625", "079203010257", "Cần Thơ", "2003-08-24");
            tenantIds[27] = insertKhachThue(db, passwordHash, "khach28", "Nguyễn Duy Hoàng", "0981320970", "079203010230", "Bến Tre", "2004-03-07");
            tenantIds[28] = insertKhachThue(db, passwordHash, "khach29", "Trần Nguyễn Bảo châu", "0981333315", "079203480201", "Tây Ninh", "2005-10-18");
            tenantIds[29] = insertKhachThue(db, passwordHash, "khach30", "Nguyễn Thành Đạt", "0981345660", "079203010015", "Lâm Đồng", "2002-05-01");
            tenantIds[30] = insertKhachThue(db, passwordHash, "khach31", "Nguyễn Hà Phương Thái", "0981358005", "079203030065", "Đắk Lắk", "2003-12-12");
            tenantIds[31] = insertKhachThue(db, passwordHash, "khach32", "Nguyễn Thành Long", "0981370350", "079203030017", "Bình Định", "2004-07-23");
            tenantIds[32] = insertKhachThue(db, passwordHash, "khach33", "Phạm Khánh Duy", "0981382695", "079203030084", "Quảng Nam", "2005-02-06");
            tenantIds[33] = insertKhachThue(db, passwordHash, "khach34", "Mai Hoàng Tiến Phương", "0981395040", "079203010104", "Đà Nẵng", "2002-09-17");
            tenantIds[34] = insertKhachThue(db, passwordHash, "khach35", "Nguyễn Văn Đình", "0981407385", "079203010201", "Khánh Hòa", "2003-04-28");
            tenantIds[35] = insertKhachThue(db, passwordHash, "khach36", "Nguyễn Đăng Lê Hiếu", "0981419730", "079203802010", "Bà Rịa - Vũng Tàu", "2004-11-11");
            tenantIds[36] = insertKhachThue(db, passwordHash, "khach37", "Hà Trường Đông", "0981432075", "079203010202", "An Giang", "2005-06-22");
            tenantIds[37] = insertKhachThue(db, passwordHash, "khach38", "Đào Minh Trí", "0981444420", "079203010142", "Kiên Giang", "2002-01-05");
            tenantIds[38] = insertKhachThue(db, passwordHash, "khach39", "Đào Sơn Lâm", "0981456765", "079203010063", "Vĩnh Long", "2003-08-16");
            tenantIds[39] = insertKhachThue(db, passwordHash, "khach40", "Trần Thị Diệu", "0981469110", "079203010012", "Hậu Giang", "2004-03-27");
            tenantIds[40] = insertKhachThue(db, passwordHash, "khach41", "Hoàng Thị Xuân Thịnh", "0981481455", "079203010131", "Bình Phước", "2005-10-10");
            tenantIds[41] = insertKhachThue(db, passwordHash, "khach42", "Nguyễn Hồ Trường Nam", "0981493800", "079203010298", "TP. Hồ Chí Minh", "2002-05-21");
            tenantIds[42] = insertKhachThue(db, passwordHash, "khach43", "Tống Ngọc Hoàng Huy", "0981506145", "079203010039", "Bình Dương", "2003-12-04");
            tenantIds[43] = insertKhachThue(db, passwordHash, "khach44", "Đỗ Tiến Đạt", "0981518490", "079203010192", "Đồng Nai", "2004-07-15");
            tenantIds[44] = insertKhachThue(db, passwordHash, "khach45", "Hoàng Phước Minh", "0981530835", "079203010291", "Long An", "2005-02-26");
            tenantIds[45] = insertKhachThue(db, passwordHash, "khach46", "Trương Quang Chương", "0981543180", "079203010176", "Tiền Giang", "2002-09-09");
            tenantIds[46] = insertKhachThue(db, passwordHash, "khach47", "Hoàng Nhật Long", "0981555525", "079203010276", "Cần Thơ", "2003-04-20");
            tenantIds[47] = insertKhachThue(db, passwordHash, "khach48", "Nguyễn Hoàng Phúc", "0981567870", "079203030029", "Bến Tre", "2004-11-03");
            tenantIds[48] = insertKhachThue(db, passwordHash, "khach49", "Trần Chí Cường", "0981580215", "079203030049", "Tây Ninh", "2005-06-14");
            tenantIds[49] = insertKhachThue(db, passwordHash, "khach50", "Lương Văn Hồng", "0981592560", "079203010232", "Lâm Đồng", "2002-01-25");
            tenantIds[50] = insertKhachThue(db, passwordHash, "khach51", "Trần Thái Hòa", "0981604905", "079203010030", "Đắk Lắk", "2003-08-08");
            tenantIds[51] = insertKhachThue(db, passwordHash, "khach52", "Lê Thế Tuấn", "0981617250", "079203010392", "Bình Định", "2004-03-19");
            tenantIds[52] = insertKhachThue(db, passwordHash, "khach53", "Nguyễn Hoàng Khánh", "0981629595", "079203010054", "Quảng Nam", "2005-10-02");
            tenantIds[53] = insertKhachThue(db, passwordHash, "khach54", "Lê Mỹ Yên", "0981641940", "079203010407", "Đà Nẵng", "2002-05-13");
            tenantIds[54] = insertKhachThue(db, passwordHash, "khach55", "Nguyễn Bá Hoài", "0981654285", "079203010227", "Khánh Hòa", "2003-12-24");
            tenantIds[55] = insertKhachThue(db, passwordHash, "khach56", "Nguyễn Võ Trí Dũng", "0981666630", "079203010181", "Bà Rịa - Vũng Tàu", "2004-07-07");
            tenantIds[56] = insertKhachThue(db, passwordHash, "khach57", "Lê Quốc Tính", "0981678975", "079203010374", "An Giang", "2005-02-18");
            tenantIds[57] = insertKhachThue(db, passwordHash, "khach58", "Lê Thành Hiếu", "0981691320", "079203010027", "Kiên Giang", "2002-09-01");
            tenantIds[58] = insertKhachThue(db, passwordHash, "khach59", "Phạm Đức Duy", "0981703665", "079203010186", "Vĩnh Long", "2003-04-12");
            tenantIds[59] = insertKhachThue(db, passwordHash, "khach60", "Lê Nhật Hào", "0981716010", "079203010210", "Hậu Giang", "2004-11-23");

            long p101Id = insertPhongTro(db, adminId, "P.101", 2500000, 20.0, 2, "DANG_THUE", "Có gác lửng, máy lạnh inverter, kệ bếp");
            long p102Id = insertPhongTro(db, adminId, "P.102", 2200000, 18.0, 2, "TRONG", "Quạt trần, ban công thoáng, toilet riêng");
            long p103Id = insertPhongTro(db, adminId, "P.103", 2600000, 22.0, 2, "DANG_THUE", "Máy lạnh, tủ lạnh, giường nệm cao cấp");
            long p104Id = insertPhongTro(db, adminId, "P.104", 2300000, 19.0, 2, "DANG_THUE", "Gác cao, kệ bếp đá hoa cương, cửa sổ lớn");
            long p105Id = insertPhongTro(db, adminId, "P.105", 2000000, 16.0, 1, "SUA_CHUA", "Đang sơn sửa và bảo dưỡng hệ thống nước");

            long p201Id = insertPhongTro(db, adminId, "P.201", 2800000, 25.0, 3, "DANG_THUE", "Ban công rộng, máy lạnh, tủ đồ âm tường");
            long p202Id = insertPhongTro(db, adminId, "P.202", 2700000, 23.0, 2, "DANG_THUE", "Full nội thất, máy nước nóng lạnh");
            long p203Id = insertPhongTro(db, adminId, "P.203", 2500000, 20.0, 2, "TRONG", "Căn góc hai mặt thoáng, sạch sẽ mới sơn");
            long p204Id = insertPhongTro(db, adminId, "P.204", 3000000, 28.0, 3, "DANG_THUE", "Phòng lớn có bếp riêng biệt, máy giặt riêng");
            long p205Id = insertPhongTro(db, adminId, "P.205", 2600000, 21.0, 2, "DANG_THUE", "Gác đúc kiên cố, máy lạnh, rèm cửa");

            long p301Id = insertPhongTro(db, adminId, "P.301", 2900000, 26.0, 3, "DANG_THUE", "Tầng 3 yên tĩnh, view cây xanh, máy lạnh");
            long p302Id = insertPhongTro(db, adminId, "P.302", 2700000, 22.0, 2, "TRONG", "Mới trả phòng, đã dọn dẹp vệ sinh sạch sẽ");
            long p303Id = insertPhongTro(db, adminId, "P.303", 2800000, 24.0, 2, "DANG_THUE", "Máy lạnh Panasonic, bàn học sinh viên");
            long p304Id = insertPhongTro(db, adminId, "P.304", 3200000, 30.0, 4, "DANG_THUE", "Phòng gia đình/nhóm bạn, 2 giường, tủ lạnh");
            long p305Id = insertPhongTro(db, adminId, "P.305", 2400000, 18.0, 2, "SUA_CHUA", "Đang kiểm tra hệ thống điện và chống thấm");

            long p401Id = insertPhongTro(db, adminId, "P.401", 3500000, 32.0, 3, "DANG_THUE", "Phòng studio áp mái có ban công chill, máy giặt");
            long p402Id = insertPhongTro(db, adminId, "P.402", 2600000, 20.0, 2, "TRONG", "Đầy đủ nội thất cơ bản, vào ở ngay");
            long p403Id = insertPhongTro(db, adminId, "P.403", 2700000, 22.0, 2, "DANG_THUE", "Có gác lửng cao 2m, máy lạnh mới");
            long p404Id = insertPhongTro(db, adminId, "P.404", 3800000, 35.0, 4, "DANG_THUE", "Căn hộ mini 1 phòng ngủ riêng + phòng khách");
            long p405Id = insertPhongTro(db, adminId, "P.405", 2500000, 20.0, 2, "TRONG", "Phòng thoáng mát, gần sân thượng phơi đồ");

            long hd101 = insertHopDong(db, p101Id, tenantIds[0], "2026-01-01", "2026-12-31", 2500000, 1, "HIEU_LUC");
            long hd103 = insertHopDong(db, p103Id, tenantIds[1], "2026-02-01", "2027-01-31", 2600000, 1, "HIEU_LUC");
            long hd104 = insertHopDong(db, p104Id, tenantIds[2], "2026-03-01", "2027-02-28", 2300000, 1, "HIEU_LUC");
            long hd201 = insertHopDong(db, p201Id, tenantIds[3], "2026-01-15", "2027-01-14", 2800000, 1, "HIEU_LUC");
            long hd202 = insertHopDong(db, p202Id, tenantIds[4], "2026-02-15", "2027-02-14", 2700000, 1, "HIEU_LUC");
            long hd204 = insertHopDong(db, p204Id, tenantIds[5], "2026-01-01", "2026-12-31", 3000000, 1, "HIEU_LUC");
            long hd205 = insertHopDong(db, p205Id, tenantIds[6], "2026-03-01", "2027-02-28", 2600000, 1, "HIEU_LUC");
            long hd301 = insertHopDong(db, p301Id, tenantIds[7], "2026-02-01", "2027-01-31", 2900000, 1, "HIEU_LUC");
            long hd303 = insertHopDong(db, p303Id, tenantIds[8], "2026-01-01", "2026-12-31", 2800000, 1, "HIEU_LUC");
            long hd304 = insertHopDong(db, p304Id, tenantIds[9], "2026-01-01", "2026-12-31", 3200000, 1, "HIEU_LUC");
            long hd401 = insertHopDong(db, p401Id, tenantIds[10], "2026-01-01", "2026-12-31", 3500000, 1, "HIEU_LUC");
            long hd403 = insertHopDong(db, p403Id, tenantIds[11], "2026-02-01", "2027-01-31", 2700000, 1, "HIEU_LUC");
            long hd404 = insertHopDong(db, p404Id, tenantIds[12], "2026-01-01", "2026-12-31", 3800000, 1, "HIEU_LUC");

            insertHopDong(db, p102Id, tenantIds[13], "2025-01-01", "2025-12-31", 2200000, 1, "DA_THANH_LY");
            insertHopDong(db, p203Id, tenantIds[14], "2025-02-01", "2025-12-31", 2500000, 1, "DA_THANH_LY");
            insertHopDong(db, p302Id, tenantIds[15], "2025-03-01", "2026-02-28", 2700000, 1, "DA_THANH_LY");
            insertHopDong(db, p402Id, tenantIds[16], "2025-01-01", "2025-12-31", 2600000, 1, "DA_THANH_LY");

            insertHoaDonFull(db, hd101, "2026-09", 2500000, "DA_THU", "2026-09-05 09:15:00", 60, 120, 24, 30, dvDienId, dvNuocId, dvWifiId, dvRacId);
            insertHoaDonFull(db, hd103, "2026-09", 2600000, "DA_THU", "2026-09-05 10:20:00", 50, 110, 20, 26, dvDienId, dvNuocId, dvWifiId, dvRacId);
            insertHoaDonFull(db, hd104, "2026-09", 2300000, "DA_THU", "2026-09-06 14:00:00", 45, 95, 18, 23, dvDienId, dvNuocId, dvWifiId, dvRacId);
            insertHoaDonFull(db, hd201, "2026-09", 2800000, "DA_THU", "2026-09-05 11:30:00", 80, 160, 30, 38, dvDienId, dvNuocId, dvWifiId, dvRacId);
            insertHoaDonFull(db, hd202, "2026-09", 2700000, "DA_THU", "2026-09-07 16:45:00", 70, 140, 25, 32, dvDienId, dvNuocId, dvWifiId, dvRacId);
            insertHoaDonFull(db, hd204, "2026-09", 3000000, "DA_THU", "2026-09-06 08:30:00", 90, 185, 35, 44, dvDienId, dvNuocId, dvWifiId, dvRacId);
            insertHoaDonFull(db, hd301, "2026-09", 2900000, "DA_THU", "2026-09-05 15:10:00", 75, 150, 28, 35, dvDienId, dvNuocId, dvWifiId, dvRacId);

            insertHoaDonFull(db, hd101, "2026-10", 2500000, "CHUA_THU", null, 120, 180, 30, 36, dvDienId, dvNuocId, dvWifiId, dvRacId);
            insertHoaDonFull(db, hd103, "2026-10", 2600000, "DA_THU", "2026-10-06 09:40:00", 110, 175, 26, 33, dvDienId, dvNuocId, dvWifiId, dvRacId);
            insertHoaDonFull(db, hd104, "2026-10", 2300000, "CHUA_THU", null, 95, 148, 23, 29, dvDienId, dvNuocId, dvWifiId, dvRacId);
            insertHoaDonFull(db, hd201, "2026-10", 2800000, "DA_THU", "2026-10-05 16:20:00", 160, 245, 38, 47, dvDienId, dvNuocId, dvWifiId, dvRacId);
            insertHoaDonFull(db, hd202, "2026-10", 2700000, "CHUA_THU", null, 140, 215, 32, 40, dvDienId, dvNuocId, dvWifiId, dvRacId);
            insertHoaDonFull(db, hd204, "2026-10", 3000000, "CHUA_THU", null, 185, 280, 44, 54, dvDienId, dvNuocId, dvWifiId, dvRacId);
            insertHoaDonFull(db, hd205, "2026-10", 2600000, "DA_THU", "2026-10-07 14:15:00", 100, 165, 22, 28, dvDienId, dvNuocId, dvWifiId, dvRacId);
            insertHoaDonFull(db, hd301, "2026-10", 2900000, "DA_THU", "2026-10-06 11:00:00", 150, 230, 35, 43, dvDienId, dvNuocId, dvWifiId, dvRacId);
            insertHoaDonFull(db, hd303, "2026-10", 2800000, "CHUA_THU", null, 115, 185, 25, 32, dvDienId, dvNuocId, dvWifiId, dvRacId);
            insertHoaDonFull(db, hd304, "2026-10", 3200000, "CHUA_THU", null, 200, 310, 40, 52, dvDienId, dvNuocId, dvWifiId, dvRacId);
            insertHoaDonFull(db, hd401, "2026-10", 3500000, "DA_THU", "2026-10-08 17:30:00", 180, 275, 36, 46, dvDienId, dvNuocId, dvWifiId, dvRacId);
            insertHoaDonFull(db, hd403, "2026-10", 2700000, "CHUA_THU", null, 130, 195, 28, 35, dvDienId, dvNuocId, dvWifiId, dvRacId);
            insertHoaDonFull(db, hd404, "2026-10", 3800000, "CHUA_THU", null, 220, 340, 48, 62, dvDienId, dvNuocId, dvWifiId, dvRacId);

            insertPhanHoi(db, p101Id, tenantIds[0], "Vòi nước bồn rửa chén rò rỉ", "Vòi nước bồn rửa chén bị rỉ nước liên tục, nhờ ban quản lý kiểm tra hỗ trợ thay gioăng cao su.", "2026-10-10 14:30:00", "CHO_XU_LY");
            insertPhanHoi(db, p103Id, tenantIds[1], "Máy lạnh thổi gió yếu và kêu to", "Máy lạnh phòng P.103 bật 20 độ nhưng không mát, cục nóng ngoài phát tiếng ồn lớn, nhờ thợ kiểm tra gas.", "2026-10-12 09:15:00", "DANG_SUA");
            insertPhanHoi(db, p104Id, tenantIds[2], "Bóng đèn nhà vệ sinh bị cháy", "Bóng đèn led trong toilet bị chập cháy tối qua, nhờ ban quản lý cấp bóng mới.", "2026-10-05 18:20:00", "HOAN_TAT");
            insertPhanHoi(db, p201Id, tenantIds[3], "Cửa sổ ban công bị kẹt khóa", "Khóa chốt cửa sổ ban công bị rỉ sét khó đóng mở khi trời mưa to, cần xịt dầu hoặc thay then cài.", "2026-10-15 11:00:00", "CHO_XU_LY");
            insertPhanHoi(db, p202Id, tenantIds[4], "Bộ phát Wifi hành lang tầng 2 mất mạng", "Từ tối qua wifi tầng 2 không vào được internet, nhờ kiểm tra lại modem wifi.", "2026-10-18 20:45:00", "DANG_SUA");
            insertPhanHoi(db, p204Id, tenantIds[5], "Aptomat tổng thỉnh thoảng bị nhảy", "Khi cắm bếp từ nấu ăn cùng lúc bật bình nóng lạnh thì aptomat tự ngắt, nhờ kiểm tra công suất.", "2026-10-20 08:30:00", "CHO_XU_LY");
            insertPhanHoi(db, p301Id, tenantIds[7], "Vệ sinh và bảo dưỡng cục nóng máy lạnh", "Đã vệ sinh lưới lọc bụi máy lạnh định kỳ 6 tháng theo lịch hẹn.", "2026-10-02 15:10:00", "HOAN_TAT");
            insertPhanHoi(db, p303Id, tenantIds[8], "Xin cấp thêm thẻ từ thang máy và thẻ xe", "Em có bạn mới chuyển vào ở ghép, xin làm thêm 1 thẻ từ ra vào cổng và 1 thẻ gửi xe máy.", "2026-09-28 10:00:00", "HOAN_TAT");
            insertPhanHoi(db, p401Id, tenantIds[10], "Áp lực nước tắm trên tầng 4 hơi yếu", "Khoảng 18h - 19h tối áp lực nước sinh hoạt trên tầng áp mái hơi yếu, nhờ bật thêm bơm tăng áp.", "2026-10-22 17:40:00", "CHO_XU_LY");
            insertPhanHoi(db, p404Id, tenantIds[12], "Kiểm tra chuông báo cháy phòng định kỳ", "Kỹ thuật đã kiểm tra đầu báo khói và còi báo cháy phòng 404 hoạt động tốt.", "2026-09-15 08:00:00", "HOAN_TAT");

            long[] allRooms = new long[]{
                    p101Id, p102Id, p103Id, p104Id, p105Id,
                    p201Id, p202Id, p203Id, p204Id, p205Id,
                    p301Id, p302Id, p303Id, p304Id, p305Id,
                    p401Id, p402Id, p403Id, p404Id, p405Id
            };

            for (long roomId : allRooms) {
                insertPhongTroDichVu(db, roomId, dvDienId, 1);
                insertPhongTroDichVu(db, roomId, dvNuocId, 1);
                insertPhongTroDichVu(db, roomId, dvWifiId, 1);
                insertPhongTroDichVu(db, roomId, dvRacId, 1);
            }
            insertPhongTroDichVu(db, p101Id, dvXeId, 2);
            insertPhongTroDichVu(db, p103Id, dvXeId, 1);
            insertPhongTroDichVu(db, p104Id, dvXeId, 1);
            insertPhongTroDichVu(db, p201Id, dvXeId, 2);
            insertPhongTroDichVu(db, p204Id, dvXeId, 2);
            insertPhongTroDichVu(db, p301Id, dvXeId, 1);
            insertPhongTroDichVu(db, p304Id, dvXeId, 2);
            insertPhongTroDichVu(db, p401Id, dvXeId, 1);
            insertPhongTroDichVu(db, p404Id, dvXeId, 2);

            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    private static long insertDichVu(SQLiteDatabase db, long adminId, String ten, double donGia, String dvt, int laDongHo) {
        ContentValues v = new ContentValues();
        v.put(DBHelper.FIELD_DICHVU_ID_QUAN_LY, adminId);
        v.put(DBHelper.FIELD_DICHVU_TEN_DICH_VU, ten);
        v.put(DBHelper.FIELD_DICHVU_DON_GIA, donGia);
        v.put(DBHelper.FIELD_DICHVU_DON_VI_TINH, dvt);
        v.put(DBHelper.FIELD_DICHVU_LA_DICH_VU_DONG_HO, laDongHo);
        return db.insertWithOnConflict(DBHelper.TABLE_DICHVU, null, v, SQLiteDatabase.CONFLICT_IGNORE);
    }

    private static long insertKhachThue(SQLiteDatabase db, String passwordHash, String username, String hoTen, String sdt, String cccd, String queQuan, String ngaySinh) {
        ContentValues acc = new ContentValues();
        acc.put(DBHelper.FIELD_TAIKHOAN_TEN_DANG_NHAP, username);
        acc.put(DBHelper.FIELD_TAIKHOAN_MAT_KHAU, passwordHash);
        acc.put(DBHelper.FIELD_TAIKHOAN_HO_TEN, hoTen);
        acc.put(DBHelper.FIELD_TAIKHOAN_SO_DIEN_THOAI, sdt);
        acc.put(DBHelper.FIELD_TAIKHOAN_VAI_TRO, "NGUOITHUE");
        acc.put(DBHelper.FIELD_TAIKHOAN_TRANG_THAI, "HOAT_DONG");
        long accId = db.insertWithOnConflict(DBHelper.TABLE_TAIKHOAN, null, acc, SQLiteDatabase.CONFLICT_IGNORE);

        ContentValues kt = new ContentValues();
        kt.put(DBHelper.FIELD_KHACHTHUE_ID_TAI_KHOAN, accId);
        kt.put(DBHelper.FIELD_KHACHTHUE_HO_VA_TEN, hoTen);
        kt.put(DBHelper.FIELD_KHACHTHUE_SO_DIEN_THOAI, sdt);
        kt.put(DBHelper.FIELD_KHACHTHUE_SO_CCCD, cccd);
        kt.put(DBHelper.FIELD_KHACHTHUE_QUE_QUAN, queQuan);
        kt.put(DBHelper.FIELD_KHACHTHUE_NGAY_SINH, ngaySinh);
        return db.insertWithOnConflict(DBHelper.TABLE_KHACHTHUE, null, kt, SQLiteDatabase.CONFLICT_IGNORE);
    }

    private static long insertPhongTro(SQLiteDatabase db, long adminId, String soPhong, double gia, double dienTich, int sucChua, String trangThai, String ghiChu) {
        ContentValues v = new ContentValues();
        v.put(DBHelper.FIELD_PHONGTRO_ID_QUAN_LY, adminId);
        v.put(DBHelper.FIELD_PHONGTRO_SO_PHONG, soPhong);
        v.put(DBHelper.FIELD_PHONGTRO_GIA_THUE_GOC, gia);
        v.put(DBHelper.FIELD_PHONGTRO_DIEN_TICH, dienTich);
        v.put(DBHelper.FIELD_PHONGTRO_SUC_CHUA_TOI_DA, sucChua);
        v.put(DBHelper.FIELD_PHONGTRO_TRANG_THAI, trangThai);
        v.put(DBHelper.FIELD_PHONGTRO_GHI_CHU, ghiChu);
        return db.insertWithOnConflict(DBHelper.TABLE_PHONGTRO, null, v, SQLiteDatabase.CONFLICT_IGNORE);
    }

    private static long insertHopDong(SQLiteDatabase db, long phongId, long tenantId, String ngayBd, String ngayKt, double tienCoc, int kyHan, String trangThai) {
        ContentValues v = new ContentValues();
        v.put(DBHelper.FIELD_HOPDONG_ID_PHONG, phongId);
        v.put(DBHelper.FIELD_HOPDONG_ID_KHACH_THUE, tenantId);
        v.put(DBHelper.FIELD_HOPDONG_NGAY_BAT_DAU, ngayBd);
        v.put(DBHelper.FIELD_HOPDONG_NGAY_KET_THUC, ngayKt);
        v.put(DBHelper.FIELD_HOPDONG_TIEN_DAT_COC, tienCoc);
        v.put(DBHelper.FIELD_HOPDONG_KY_HAN_DONG_TIEN, kyHan);
        v.put(DBHelper.FIELD_HOPDONG_TRANG_THAI, trangThai);
        return db.insertWithOnConflict(DBHelper.TABLE_HOPDONG, null, v, SQLiteDatabase.CONFLICT_IGNORE);
    }

    private static void insertHoaDonFull(SQLiteDatabase db, long hdId, String thangNam, double roomRent, String status, String ngayTt,
                                        double elecOld, double elecNew, double waterOld, double waterNew,
                                        long dvElecId, long dvWaterId, long dvWifiId, long dvRacId) {
        double elecUsage = elecNew - elecOld;
        double waterUsage = waterNew - waterOld;
        double elecAmount = elecUsage * 3500;
        double waterAmount = waterUsage * 15000;
        double wifiAmount = 50000;
        double racAmount = 30000;
        double total = roomRent + elecAmount + waterAmount + wifiAmount + racAmount;

        ContentValues hd = new ContentValues();
        hd.put(DBHelper.FIELD_HOADON_ID_HOP_DONG, hdId);
        hd.put(DBHelper.FIELD_HOADON_THANG_NAM, thangNam);
        hd.put(DBHelper.FIELD_HOADON_TONG_TIEN, total);
        hd.put(DBHelper.FIELD_HOADON_TRANG_THAI_THANH_TOAN, status);
        hd.put(DBHelper.FIELD_HOADON_NGAY_THANH_TOAN, ngayTt);
        long invoiceId = db.insertWithOnConflict(DBHelper.TABLE_HOADON, null, hd, SQLiteDatabase.CONFLICT_IGNORE);

        if (invoiceId > 0) {
            insertChiTiet(db, invoiceId, dvElecId, elecUsage, elecAmount, 3500, elecOld, elecNew);
            insertChiTiet(db, invoiceId, dvWaterId, waterUsage, waterAmount, 15000, waterOld, waterNew);
            insertChiTiet(db, invoiceId, dvWifiId, 1, wifiAmount, 50000, 0, 0);
            insertChiTiet(db, invoiceId, dvRacId, 1, racAmount, 30000, 0, 0);
        }
    }

    private static void insertChiTiet(SQLiteDatabase db, long invoiceId, long dvId, double sl, double tt, double donGia, double oldIdx, double newIdx) {
        ContentValues ct = new ContentValues();
        ct.put(DBHelper.FIELD_CHITIETHOADON_ID_HOA_DON, invoiceId);
        ct.put(DBHelper.FIELD_CHITIETHOADON_ID_DICH_VU, dvId);
        ct.put(DBHelper.FIELD_CHITIETHOADON_SO_LUONG, sl);
        ct.put(DBHelper.FIELD_CHITIETHOADON_THANH_TIEN, tt);
        ct.put(DBHelper.FIELD_CHITIETHOADON_DON_GIA, donGia);
        ct.put(DBHelper.FIELD_CHITIETHOADON_CHI_SO_CU, oldIdx);
        ct.put(DBHelper.FIELD_CHITIETHOADON_CHI_SO_MOI, newIdx);
        db.insertWithOnConflict(DBHelper.TABLE_CHITIETHOADON, null, ct, SQLiteDatabase.CONFLICT_IGNORE);
    }

    private static void insertPhanHoi(SQLiteDatabase db, long pId, long tenantId, String tieuDe, String noiDung, String ngayGui, String status) {
        ContentValues ph = new ContentValues();
        ph.put(DBHelper.FIELD_PHANHOI_ID_PHONG, pId);
        ph.put(DBHelper.FIELD_PHANHOI_ID_KHACH_THUE, tenantId);
        ph.put(DBHelper.FIELD_PHANHOI_TIEU_DE, tieuDe);
        ph.put(DBHelper.FIELD_PHANHOI_NOI_DUNG, noiDung);
        ph.put(DBHelper.FIELD_PHANHOI_NGAY_GUI, ngayGui);
        ph.put(DBHelper.FIELD_PHANHOI_TRANG_THAI_XU_LY, status);
        db.insertWithOnConflict(DBHelper.TABLE_PHANHOI, null, ph, SQLiteDatabase.CONFLICT_IGNORE);
    }

    private static void insertPhongTroDichVu(SQLiteDatabase db, long pId, long dvId, double sl) {
        ContentValues v = new ContentValues();
        v.put(DBHelper.FIELD_PHONGTRO_DICHVU_ID_PHONG, pId);
        v.put(DBHelper.FIELD_PHONGTRO_DICHVU_ID_DICH_VU, dvId);
        v.put(DBHelper.FIELD_PHONGTRO_DICHVU_SO_LUONG, sl);
        db.insertWithOnConflict(DBHelper.TABLE_PHONGTRO_DICHVU, null, v, SQLiteDatabase.CONFLICT_REPLACE);
    }
}
