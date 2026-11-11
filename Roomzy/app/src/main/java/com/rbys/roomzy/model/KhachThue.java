package com.rbys.roomzy.model;

import java.io.Serializable;

public class KhachThue implements Serializable {
    private int id;
    private int idTaiKhoan;
    private String hoVaTen;
    private String soDienThoai;
    private String soCccd;
    private String queQuan;
    private String ngaySinh;
    private String tenPhong;

    public KhachThue() {}

    public KhachThue(int idTaiKhoan, String hoVaTen, String soDienThoai, String soCccd, String queQuan, String ngaySinh) {
        this.idTaiKhoan = idTaiKhoan;
        this.hoVaTen = hoVaTen;
        this.soDienThoai = soDienThoai;
        this.soCccd = soCccd;
        this.queQuan = queQuan;
        this.ngaySinh = ngaySinh;
    }

    public KhachThue(int id, int idTaiKhoan, String hoVaTen, String soDienThoai, String soCccd, String queQuan, String ngaySinh, String tenPhong) {
        this.id = id;
        this.idTaiKhoan = idTaiKhoan;
        this.hoVaTen = hoVaTen;
        this.soDienThoai = soDienThoai;
        this.soCccd = soCccd;
        this.queQuan = queQuan;
        this.ngaySinh = ngaySinh;
        this.tenPhong = tenPhong;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdTaiKhoan() { return idTaiKhoan; }
    public void setIdTaiKhoan(int idTaiKhoan) { this.idTaiKhoan = idTaiKhoan; }
    public String getHoVaTen() { return hoVaTen; }
    public void setHoVaTen(String hoVaTen) { this.hoVaTen = hoVaTen; }
    public String getSoDienThoai() { return soDienThoai; }
    public void setSoDienThoai(String soDienThoai) { this.soDienThoai = soDienThoai; }
    public String getSoCccd() { return soCccd; }
    public void setSoCccd(String soCccd) { this.soCccd = soCccd; }
    public String getQueQuan() { return queQuan; }
    public void setQueQuan(String queQuan) { this.queQuan = queQuan; }
    public String getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(String ngaySinh) { this.ngaySinh = ngaySinh; }
    public String getTenPhong() { return tenPhong; }
    public void setTenPhong(String tenPhong) { this.tenPhong = tenPhong; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        KhachThue khachThue = (KhachThue) o;
        return id == khachThue.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return hoVaTen + " - " + soDienThoai + (tenPhong != null ? " (" + tenPhong + ")" : "");
    }
}
