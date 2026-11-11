package com.rbys.roomzy.model;

import java.io.Serializable;

public class DichVu implements Serializable {
    private int id;
    private int idQuanLy;
    private String tenDichVu;
    private double donGia;
    private String donViTinh;
    private int laDichVuDongHo;

    public DichVu() {}

    public DichVu(int idQuanLy, String tenDichVu, double donGia, String donViTinh, int laDichVuDongHo) {
        this.idQuanLy = idQuanLy;
        this.tenDichVu = tenDichVu;
        this.donGia = donGia;
        this.donViTinh = donViTinh;
        this.laDichVuDongHo = laDichVuDongHo;
    }

    public DichVu(int id, int idQuanLy, String tenDichVu, double donGia, String donViTinh, int laDichVuDongHo) {
        this.id = id;
        this.idQuanLy = idQuanLy;
        this.tenDichVu = tenDichVu;
        this.donGia = donGia;
        this.donViTinh = donViTinh;
        this.laDichVuDongHo = laDichVuDongHo;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdQuanLy() { return idQuanLy; }
    public void setIdQuanLy(int idQuanLy) { this.idQuanLy = idQuanLy; }
    public String getTenDichVu() { return tenDichVu; }
    public void setTenDichVu(String tenDichVu) { this.tenDichVu = tenDichVu; }
    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) { this.donGia = donGia; }
    public String getDonViTinh() { return donViTinh; }
    public void setDonViTinh(String donViTinh) { this.donViTinh = donViTinh; }
    public int getLaDichVuDongHo() { return laDichVuDongHo; }
    public void setLaDichVuDongHo(int laDichVuDongHo) { this.laDichVuDongHo = laDichVuDongHo; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DichVu dichVu = (DichVu) o;
        return id == dichVu.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return tenDichVu + " (" + (long) donGia + "đ/" + donViTinh + ")";
    }
}
