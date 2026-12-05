package com.rbys.roomzy.model;

import java.io.Serializable;

public class YeuCauThue implements Serializable {
    private int id;
    private int idPhong;
    private int idKhachThue;
    private String ngayGui;
    private String ghiChu;
    private String trangThai;
    private String tenPhong;
    private String tenKhachThue;
    private String sdtKhachThue;
    private double giaThuePhong;
    private double dienTich;

    public YeuCauThue() {
    }

    public YeuCauThue(int idPhong, int idKhachThue, String ngayGui, String ghiChu, String trangThai) {
        this.idPhong = idPhong;
        this.idKhachThue = idKhachThue;
        this.ngayGui = ngayGui;
        this.ghiChu = ghiChu;
        this.trangThai = trangThai;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdPhong() {
        return idPhong;
    }

    public void setIdPhong(int idPhong) {
        this.idPhong = idPhong;
    }

    public int getIdKhachThue() {
        return idKhachThue;
    }

    public void setIdKhachThue(int idKhachThue) {
        this.idKhachThue = idKhachThue;
    }

    public String getNgayGui() {
        return ngayGui;
    }

    public void setNgayGui(String ngayGui) {
        this.ngayGui = ngayGui;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getTenPhong() {
        return tenPhong;
    }

    public void setTenPhong(String tenPhong) {
        this.tenPhong = tenPhong;
    }

    public String getTenKhachThue() {
        return tenKhachThue;
    }

    public void setTenKhachThue(String tenKhachThue) {
        this.tenKhachThue = tenKhachThue;
    }

    public String getSdtKhachThue() {
        return sdtKhachThue;
    }

    public void setSdtKhachThue(String sdtKhachThue) {
        this.sdtKhachThue = sdtKhachThue;
    }

    public double getGiaThuePhong() {
        return giaThuePhong;
    }

    public void setGiaThuePhong(double giaThuePhong) {
        this.giaThuePhong = giaThuePhong;
    }

    public double getDienTich() {
        return dienTich;
    }

    public void setDienTich(double dienTich) {
        this.dienTich = dienTich;
    }
}
