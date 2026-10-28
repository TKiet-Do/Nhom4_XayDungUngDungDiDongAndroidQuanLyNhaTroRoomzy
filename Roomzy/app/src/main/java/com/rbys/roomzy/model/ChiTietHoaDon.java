package com.rbys.roomzy.model;

import java.io.Serializable;

public class ChiTietHoaDon implements Serializable {
    private int id;
    private int idHoaDon;
    private int idDichVu;
    private double soLuong;
    private double thanhTien;
    private double donGia;
    private double chiSoCu;
    private double chiSoMoi;

    private String tenDichVu;
    private String donViTinh;

    public ChiTietHoaDon() {}

    public ChiTietHoaDon(int idHoaDon, int idDichVu, double soLuong, double thanhTien, double donGia, double chiSoCu, double chiSoMoi) {
        this.idHoaDon = idHoaDon;
        this.idDichVu = idDichVu;
        this.soLuong = soLuong;
        this.thanhTien = thanhTien;
        this.donGia = donGia;
        this.chiSoCu = chiSoCu;
        this.chiSoMoi = chiSoMoi;
    }

    public ChiTietHoaDon(int id, int idHoaDon, int idDichVu, double soLuong, double thanhTien, double donGia, double chiSoCu, double chiSoMoi, String tenDichVu, String donViTinh) {
        this.id = id;
        this.idHoaDon = idHoaDon;
        this.idDichVu = idDichVu;
        this.soLuong = soLuong;
        this.thanhTien = thanhTien;
        this.donGia = donGia;
        this.chiSoCu = chiSoCu;
        this.chiSoMoi = chiSoMoi;
        this.tenDichVu = tenDichVu;
        this.donViTinh = donViTinh;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdHoaDon() { return idHoaDon; }
    public void setIdHoaDon(int idHoaDon) { this.idHoaDon = idHoaDon; }
    public int getIdDichVu() { return idDichVu; }
    public void setIdDichVu(int idDichVu) { this.idDichVu = idDichVu; }
    public double getSoLuong() { return soLuong; }
    public void setSoLuong(double soLuong) { this.soLuong = soLuong; }
    public double getThanhTien() { return thanhTien; }
    public void setThanhTien(double thanhTien) { this.thanhTien = thanhTien; }
    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) { this.donGia = donGia; }
    public double getChiSoCu() { return chiSoCu; }
    public void setChiSoCu(double chiSoCu) { this.chiSoCu = chiSoCu; }
    public double getChiSoMoi() { return chiSoMoi; }
    public void setChiSoMoi(double chiSoMoi) { this.chiSoMoi = chiSoMoi; }
    public String getTenDichVu() { return tenDichVu; }
    public void setTenDichVu(String tenDichVu) { this.tenDichVu = tenDichVu; }
    public String getDonViTinh() { return donViTinh; }
    public void setDonViTinh(String donViTinh) { this.donViTinh = donViTinh; }

    @Override
    public String toString() {
        return tenDichVu + ": " + soLuong + " " + donViTinh + " = " + (long) thanhTien + " VNĐ";
    }
}
