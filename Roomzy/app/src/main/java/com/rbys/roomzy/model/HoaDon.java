package com.rbys.roomzy.model;

import java.io.Serializable;

public class HoaDon implements Serializable {
    private int id;
    private int idHopDong;
    private String thangNam;
    private double tongTien;
    private String trangThaiThanhToan;
    private String ngayThanhToan;

    private String tenPhong;
    private String tenKhachThue;

    public HoaDon() {}

    public HoaDon(int idHopDong, String thangNam, double tongTien, String trangThaiThanhToan, String ngayThanhToan) {
        this.idHopDong = idHopDong;
        this.thangNam = thangNam;
        this.tongTien = tongTien;
        this.trangThaiThanhToan = trangThaiThanhToan;
        this.ngayThanhToan = ngayThanhToan;
    }

    public HoaDon(int id, int idHopDong, String thangNam, double tongTien, String trangThaiThanhToan, String ngayThanhToan, String tenPhong, String tenKhachThue) {
        this.id = id;
        this.idHopDong = idHopDong;
        this.thangNam = thangNam;
        this.tongTien = tongTien;
        this.trangThaiThanhToan = trangThaiThanhToan;
        this.ngayThanhToan = ngayThanhToan;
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
    public String getTenPhong() { return tenPhong; }
    public void setTenPhong(String tenPhong) { this.tenPhong = tenPhong; }
    public String getTenKhachThue() { return tenKhachThue; }
    public void setTenKhachThue(String tenKhachThue) { this.tenKhachThue = tenKhachThue; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        HoaDon hoaDon = (HoaDon) o;
        return id == hoaDon.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return "Hóa đơn " + thangNam + " - Phòng " + tenPhong + " (" + (long) tongTien + " VNĐ)";
    }
}
