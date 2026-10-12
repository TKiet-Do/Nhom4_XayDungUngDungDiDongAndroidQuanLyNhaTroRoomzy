package com.rbys.roomzy.model;

public class ChiTietHoaDon {
    private int id;
    private int idHoaDon;
    private int idDichVu;
    private double soLuong;
    private double thanhTien;

    private String tenDichVu;
    private String donViTinh;
    private double donGia;

    public ChiTietHoaDon() {}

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
    public String getTenDichVu() { return tenDichVu; }
    public void setTenDichVu(String tenDichVu) { this.tenDichVu = tenDichVu; }
    public String getDonViTinh() { return donViTinh; }
    public void setDonViTinh(String donViTinh) { this.donViTinh = donViTinh; }
    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) { this.donGia = donGia; }
}
