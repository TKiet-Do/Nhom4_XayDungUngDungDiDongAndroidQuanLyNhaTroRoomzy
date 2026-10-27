package com.rbys.roomzy.model;

import java.io.Serializable;

public class HoaDon implements Serializable {
    private int id;
    private int idHopDong;
    private String thangNam;
    private double tongTien;
    private String trangThaiThanhToan;
    private String ngayThanhToan;
    private double chiSoDienCu;
    private double chiSoDienMoi;
    private double chiSoNuocCu;
    private double chiSoNuocMoi;

    private String tenPhong;
    private String tenKhachThue;

    public HoaDon() {}

    public HoaDon(int idHopDong, String thangNam, double tongTien, String trangThaiThanhToan, String ngayThanhToan, double chiSoDienCu, double chiSoDienMoi, double chiSoNuocCu, double chiSoNuocMoi) {
        this.idHopDong = idHopDong;
        this.thangNam = thangNam;
        this.tongTien = tongTien;
        this.trangThaiThanhToan = trangThaiThanhToan;
        this.ngayThanhToan = ngayThanhToan;
        this.chiSoDienCu = chiSoDienCu;
        this.chiSoDienMoi = chiSoDienMoi;
        this.chiSoNuocCu = chiSoNuocCu;
        this.chiSoNuocMoi = chiSoNuocMoi;
    }

    public HoaDon(int id, int idHopDong, String thangNam, double tongTien, String trangThaiThanhToan, String ngayThanhToan, double chiSoDienCu, double chiSoDienMoi, double chiSoNuocCu, double chiSoNuocMoi, String tenPhong, String tenKhachThue) {
        this.id = id;
        this.idHopDong = idHopDong;
        this.thangNam = thangNam;
        this.tongTien = tongTien;
        this.trangThaiThanhToan = trangThaiThanhToan;
        this.ngayThanhToan = ngayThanhToan;
        this.chiSoDienCu = chiSoDienCu;
        this.chiSoDienMoi = chiSoDienMoi;
        this.chiSoNuocCu = chiSoNuocCu;
        this.chiSoNuocMoi = chiSoNuocMoi;
        this.tenPhong = tenPhong;
        this.tenKhachThue = tenKhachThue;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdHopDong() { return idHopDong; }
    public void setIdHopDong(int idHopDong) { this.idHopDong = idHopDong; }
    public String getThangNam() { return thangNam; }
    public void setThangNam(String thangNam) { this.thangNam = thangNam; }
    public double getTongTien() { return tongTien; }
    public void setTongTien(double tongTien) { this.tongTien = tongTien; }
    public String getTrangThaiThanhToan() { return trangThaiThanhToan; }
    public void setTrangThaiThanhToan(String trangThaiThanhToan) { this.trangThaiThanhToan = trangThaiThanhToan; }
    public String getNgayThanhToan() { return ngayThanhToan; }
    public void setNgayThanhToan(String ngayThanhToan) { this.ngayThanhToan = ngayThanhToan; }
    public double getChiSoDienCu() { return chiSoDienCu; }
    public void setChiSoDienCu(double chiSoDienCu) { this.chiSoDienCu = chiSoDienCu; }
    public double getChiSoDienMoi() { return chiSoDienMoi; }
    public void setChiSoDienMoi(double chiSoDienMoi) { this.chiSoDienMoi = chiSoDienMoi; }
    public double getChiSoNuocCu() { return chiSoNuocCu; }
    public void setChiSoNuocCu(double chiSoNuocCu) { this.chiSoNuocCu = chiSoNuocCu; }
    public double getChiSoNuocMoi() { return chiSoNuocMoi; }
    public void setChiSoNuocMoi(double chiSoNuocMoi) { this.chiSoNuocMoi = chiSoNuocMoi; }
    public String getTenPhong() { return tenPhong; }
    public void setTenPhong(String tenPhong) { this.tenPhong = tenPhong; }
    public String getTenKhachThue() { return tenKhachThue; }
    public void setTenKhachThue(String tenKhachThue) { this.tenKhachThue = tenKhachThue; }

    @Override
    public String toString() {
        return "Hóa đơn " + thangNam + " - Phòng " + tenPhong + " (" + (long) tongTien + " VNĐ)";
    }
}
