package com.rbys.roomzy.model;

import java.io.Serializable;

public class PhongTro implements Serializable {
    private int id;
    private int idQuanLy;
    private String soPhong;
    private double giaThueGoc;
    private double dienTich;
    private int sucChuaToiDa;
    private String trangThai;
    private String ghiChu;

    public PhongTro() {}

    public PhongTro(int idQuanLy, String soPhong, double giaThueGoc, double dienTich, int sucChuaToiDa, String trangThai, String ghiChu) {
        this.idQuanLy = idQuanLy;
        this.soPhong = soPhong;
        this.giaThueGoc = giaThueGoc;
        this.dienTich = dienTich;
        this.sucChuaToiDa = sucChuaToiDa;
        this.trangThai = trangThai;
        this.ghiChu = ghiChu;
    }

    public PhongTro(int id, int idQuanLy, String soPhong, double giaThueGoc, double dienTich, int sucChuaToiDa, String trangThai, String ghiChu) {
        this.id = id;
        this.idQuanLy = idQuanLy;
        this.soPhong = soPhong;
        this.giaThueGoc = giaThueGoc;
        this.dienTich = dienTich;
        this.sucChuaToiDa = sucChuaToiDa;
        this.trangThai = trangThai;
        this.ghiChu = ghiChu;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdQuanLy() { return idQuanLy; }
    public void setIdQuanLy(int idQuanLy) { this.idQuanLy = idQuanLy; }
    public String getSoPhong() { return soPhong; }
    public void setSoPhong(String soPhong) { this.soPhong = soPhong; }
    public double getGiaThueGoc() { return giaThueGoc; }
    public void setGiaThueGoc(double giaThueGoc) { this.giaThueGoc = giaThueGoc; }
    public double getDienTich() { return dienTich; }
    public void setDienTich(double dienTich) { this.dienTich = dienTich; }
    public int getSucChuaToiDa() { return sucChuaToiDa; }
    public void setSucChuaToiDa(int sucChuaToiDa) { this.sucChuaToiDa = sucChuaToiDa; }
    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
    public String getGhiChu() { return ghiChu; }
    public void setGhiChu(String ghiChu) { this.ghiChu = ghiChu; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PhongTro phongTro = (PhongTro) o;
        return id == phongTro.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return soPhong + " - " + (long) giaThueGoc + " VNĐ (" + trangThai + ")";
    }
}
