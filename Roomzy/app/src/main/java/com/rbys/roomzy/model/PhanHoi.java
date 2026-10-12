package com.rbys.roomzy.model;

public class PhanHoi {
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
}
