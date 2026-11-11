package com.rbys.roomzy.model;

import java.io.Serializable;

public class HopDong implements Serializable {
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

    public HopDong(int idPhong, int idKhachThue, String ngayBatDau, String ngayKetThuc, double tienDatCoc, int kyHanDongTien, String trangThai) {
        this.idPhong = idPhong;
        this.idKhachThue = idKhachThue;
        this.ngayBatDau = ngayBatDau;
        this.ngayKetThuc = ngayKetThuc;
        this.tienDatCoc = tienDatCoc;
        this.kyHanDongTien = kyHanDongTien;
        this.trangThai = trangThai;
    }

    public HopDong(int id, int idPhong, int idKhachThue, String ngayBatDau, String ngayKetThuc, double tienDatCoc, int kyHanDongTien, String trangThai, String tenPhong, String tenKhachThue) {
        this.id = id;
        this.idPhong = idPhong;
        this.idKhachThue = idKhachThue;
        this.ngayBatDau = ngayBatDau;
        this.ngayKetThuc = ngayKetThuc;
        this.tienDatCoc = tienDatCoc;
        this.kyHanDongTien = kyHanDongTien;
        this.trangThai = trangThai;
        this.tenPhong = tenPhong;
        this.tenKhachThue = tenKhachThue;
    }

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        HopDong hopDong = (HopDong) o;
        return id == hopDong.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return "HĐ #" + id + " - Phòng " + tenPhong + " (" + tenKhachThue + ")";
    }
}
