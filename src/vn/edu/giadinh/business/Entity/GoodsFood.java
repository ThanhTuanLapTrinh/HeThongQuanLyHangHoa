package vn.edu.giadinh.business.Entity;

import java.time.LocalDate;

public class GoodsFood extends Goods {
    private LocalDate ngaySanXuat;
    private LocalDate ngayHetHan;
    private String nhaCungCap;

    public GoodsFood() {}

    public GoodsFood(String maHang, String tenHang, int soLuongTon, double donGia, String loaiHang,LocalDate ngaySanXuat,  LocalDate ngayHetHan, String nhaCungCap) {
        super(maHang,tenHang,soLuongTon,donGia,loaiHang);
        this.ngaySanXuat = ngaySanXuat;
        this.ngayHetHan = ngayHetHan;
        this.nhaCungCap = nhaCungCap;
    }

    public LocalDate getNgaySanXuat() {
        return ngaySanXuat;
    }

    public void setNgaySanXuat(LocalDate ngaySanXuat) {
        this.ngaySanXuat = ngaySanXuat;
    }

    public LocalDate getNgayHetHan() {
        return ngayHetHan;
    }

    public void setNgayHetHan(LocalDate ngayHetHan) {
        this.ngayHetHan = ngayHetHan;
    }

    public String getNhaCungCap() {
        return nhaCungCap;
    }

    public void setNhaCungCap(String nhaCungCap) {
        this.nhaCungCap = nhaCungCap;
    }

    @Override
    public double calculateVAT() {
        // Giá Bán = Đơn Giá x VAT(5%)
        double giaBan = this.donGia * 0.05;
        return giaBan;
    }
}
