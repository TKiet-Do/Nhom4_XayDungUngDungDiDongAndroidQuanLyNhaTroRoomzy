package com.rbys.roomzy.model;

import java.io.Serializable;

public class TaiKhoan implements Serializable {
    private int id;
    private String tenDangNhap;
    private String matKhau;
    private String hoTen;
    private String soDienThoai;
    private String vaiTro;
    private String trangThai;
    private String email;
    private String maOtp;
    private String thoiGianOtp;

    public TaiKhoan() {}

    public TaiKhoan(String tenDangNhap, String matKhau, String hoTen, String soDienThoai, String vaiTro) {
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
        this.vaiTro = vaiTro;
        this.trangThai = "HOAT_DONG";
    }

    public TaiKhoan(int id, String tenDangNhap, String matKhau, String hoTen, String soDienThoai, String vaiTro, String trangThai, String maOtp, String thoiGianOtp) {
        this.id = id;
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
        this.vaiTro = vaiTro;
        this.trangThai = trangThai;
        this.maOtp = maOtp;
        this.thoiGianOtp = thoiGianOtp;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTenDangNhap() { return tenDangNhap; }
    public void setTenDangNhap(String tenDangNhap) { this.tenDangNhap = tenDangNhap; }
    public String getMatKhau() { return matKhau; }
    public void setMatKhau(String matKhau) { this.matKhau = matKhau; }
    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public String getSoDienThoai() { return soDienThoai; }
    public void setSoDienThoai(String soDienThoai) { this.soDienThoai = soDienThoai; }
    public String getVaiTro() { return vaiTro; }
    public void setVaiTro(String vaiTro) { this.vaiTro = vaiTro; }
    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getMaOtp() { return maOtp; }
    public void setMaOtp(String maOtp) { this.maOtp = maOtp; }
    public String getThoiGianOtp() { return thoiGianOtp; }
    public void setThoiGianOtp(String thoiGianOtp) { this.thoiGianOtp = thoiGianOtp; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TaiKhoan taiKhoan = (TaiKhoan) o;
        return id == taiKhoan.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return id + "\t" + tenDangNhap + "\t" + hoTen + "\t" + vaiTro;
    }
}
