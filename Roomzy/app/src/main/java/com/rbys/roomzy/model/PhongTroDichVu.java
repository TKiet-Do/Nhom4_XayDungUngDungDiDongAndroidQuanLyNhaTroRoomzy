package com.rbys.roomzy.model;

import java.io.Serializable;

public class PhongTroDichVu implements Serializable {

    private int id;
    private int idPhong;
    private int idDichVu;
    private double soLuong;
    private String ghiChu;

    private String tenDichVu;
    private double donGia;
    private String donViTinh;
    private int laDichVuDongHo;
    private String soPhong;

    public PhongTroDichVu() {
    }

    public PhongTroDichVu(int idPhong, int idDichVu, double soLuong, String ghiChu) {
        this.idPhong = idPhong;
        this.idDichVu = idDichVu;
        this.soLuong = soLuong;
        this.ghiChu = ghiChu;
    }

    public PhongTroDichVu(int id, int idPhong, int idDichVu, double soLuong, String ghiChu) {
        this.id = id;
        this.idPhong = idPhong;
        this.idDichVu = idDichVu;
        this.soLuong = soLuong;
        this.ghiChu = ghiChu;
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

    public int getIdDichVu() {
        return idDichVu;
    }

    public void setIdDichVu(int idDichVu) {
        this.idDichVu = idDichVu;
    }

    public double getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(double soLuong) {
        this.soLuong = soLuong;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    public String getTenDichVu() {
        return tenDichVu;
    }

    public void setTenDichVu(String tenDichVu) {
        this.tenDichVu = tenDichVu;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public String getDonViTinh() {
        return donViTinh;
    }

    public void setDonViTinh(String donViTinh) {
        this.donViTinh = donViTinh;
    }

    public int getLaDichVuDongHo() {
        return laDichVuDongHo;
    }

    public void setLaDichVuDongHo(int laDichVuDongHo) {
        this.laDichVuDongHo = laDichVuDongHo;
    }

    public String getSoPhong() {
        return soPhong;
    }

    public void setSoPhong(String soPhong) {
        this.soPhong = soPhong;
    }

    public double getThanhTien() {
        return soLuong * donGia;
    }
}
