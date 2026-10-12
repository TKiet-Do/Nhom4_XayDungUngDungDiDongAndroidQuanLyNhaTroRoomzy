package com.rbys.roomzy.model;

public class PhongTro {
    private int id;
    private int idQuanLy;
    private String soPhong;
    private double giaThueGoc;
    private double dienTich;
    private int sucChuaToiDa;
    private String trangThai;
    private String ghiChu;

    public PhongTro() {}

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
}
