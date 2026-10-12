package com.rbys.roomzy.model;

public class HopDong {
    private int id;
    private int idPhong;
    private int idKhachThue;
    private String ngayBatDau;
    private String ngayKetThuc;
    private double tienDatCoc;
    private int kyHanDongTien;
    private String trangThai;

    private String tenPhong;
    private String tenKhachThue;

    public HopDong() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdPhong() { return idPhong; }
    public void setIdPhong(int idPhong) { this.idPhong = idPhong; }
    public int getIdKhachThue() { return idKhachThue; }
    public void setIdKhachThue(int idKhachThue) { this.idKhachThue = idKhachThue; }
    public String getNgayBatDau() { return ngayBatDau; }
    public void setNgayBatDau(String ngayBatDau) { this.ngayBatDau = ngayBatDau; }
    public String getNgayKetThuc() { return ngayKetThuc; }
    public void setNgayKetThuc(String ngayKetThuc) { this.ngayKetThuc = ngayKetThuc; }
    public double getTienDatCoc() { return tienDatCoc; }
    public void setTienDatCoc(double tienDatCoc) { this.tienDatCoc = tienDatCoc; }
    public int getKyHanDongTien() { return kyHanDongTien; }
    public void setKyHanDongTien(int kyHanDongTien) { this.kyHanDongTien = kyHanDongTien; }
    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
    public String getTenPhong() { return tenPhong; }
    public void setTenPhong(String tenPhong) { this.tenPhong = tenPhong; }
    public String getTenKhachThue() { return tenKhachThue; }
    public void setTenKhachThue(String tenKhachThue) { this.tenKhachThue = tenKhachThue; }
}
