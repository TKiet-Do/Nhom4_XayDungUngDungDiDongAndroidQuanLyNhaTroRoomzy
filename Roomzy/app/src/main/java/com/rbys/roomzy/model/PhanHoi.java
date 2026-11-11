package com.rbys.roomzy.model;

import java.io.Serializable;

public class PhanHoi implements Serializable {
    private int id;
    private int idPhong;
    private int idKhachThue;
    private String tieuDe;
    private String noiDung;
    private String hinhAnh;
    private String ngayGui;
    private String trangThaiXuLy;

    private String tenPhong;
    private String tenKhachThue;

    public PhanHoi() {}

    public PhanHoi(int idPhong, int idKhachThue, String tieuDe, String noiDung, String hinhAnh, String ngayGui, String trangThaiXuLy) {
        this.idPhong = idPhong;
        this.idKhachThue = idKhachThue;
        this.tieuDe = tieuDe;
        this.noiDung = noiDung;
        this.hinhAnh = hinhAnh;
        this.ngayGui = ngayGui;
        this.trangThaiXuLy = trangThaiXuLy;
    }

    public PhanHoi(int id, int idPhong, int idKhachThue, String tieuDe, String noiDung, String hinhAnh, String ngayGui, String trangThaiXuLy, String tenPhong, String tenKhachThue) {
        this.id = id;
        this.idPhong = idPhong;
        this.idKhachThue = idKhachThue;
        this.tieuDe = tieuDe;
        this.noiDung = noiDung;
        this.hinhAnh = hinhAnh;
        this.ngayGui = ngayGui;
        this.trangThaiXuLy = trangThaiXuLy;
        this.tenPhong = tenPhong;
        this.tenKhachThue = tenKhachThue;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdPhong() { return idPhong; }
    public void setIdPhong(int idPhong) { this.idPhong = idPhong; }
    public int getIdKhachThue() { return idKhachThue; }
    public void setIdKhachThue(int idKhachThue) { this.idKhachThue = idKhachThue; }
    public String getTieuDe() { return tieuDe; }
    public void setTieuDe(String tieuDe) { this.tieuDe = tieuDe; }
    public String getNoiDung() { return noiDung; }
    public void setNoiDung(String noiDung) { this.noiDung = noiDung; }
    public String getHinhAnh() { return hinhAnh; }
    public void setHinhAnh(String hinhAnh) { this.hinhAnh = hinhAnh; }
    public String getNgayGui() { return ngayGui; }
    public void setNgayGui(String ngayGui) { this.ngayGui = ngayGui; }
    public String getTrangThaiXuLy() { return trangThaiXuLy; }
    public void setTrangThaiXuLy(String trangThaiXuLy) { this.trangThaiXuLy = trangThaiXuLy; }
    public String getTenPhong() { return tenPhong; }
    public void setTenPhong(String tenPhong) { this.tenPhong = tenPhong; }
    public String getTenKhachThue() { return tenKhachThue; }
    public void setTenKhachThue(String tenKhachThue) { this.tenKhachThue = tenKhachThue; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PhanHoi phanHoi = (PhanHoi) o;
        return id == phanHoi.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return "[" + trangThaiXuLy + "] " + tieuDe + " (Phòng " + tenPhong + ")";
    }
}
