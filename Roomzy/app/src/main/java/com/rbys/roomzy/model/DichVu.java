package com.rbys.roomzy.model;

public class DichVu {
    private int id;
    private int idQuanLy;
    private String tenDichVu;
    private double donGia;
    private String donViTinh;
    private int laDichVuDongHo;

    public DichVu() {}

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
}
