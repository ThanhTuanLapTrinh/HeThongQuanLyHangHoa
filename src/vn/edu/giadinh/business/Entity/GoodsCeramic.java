package vn.edu.giadinh.business.Entity;

import java.time.LocalDate;

public class GoodsCeramic extends Goods{
    private String nhaSanXuat;
    private LocalDate ngayNhapKho;

    public GoodsCeramic(){}

    public GoodsCeramic(String maHang, String tenHang, int soLuongTon, double donGia, String loaiHang,String nhaSanXuat, LocalDate ngayNhapKho) {
        super(maHang,tenHang,soLuongTon,donGia,loaiHang);
        this.nhaSanXuat = nhaSanXuat;
        this.ngayNhapKho = ngayNhapKho;
    }

    public String getNhaSanXuat() {
        return nhaSanXuat;
    }

    public void setNhaSanXuat(String nhaSanXuat) {
        this.nhaSanXuat = nhaSanXuat;
    }

    public LocalDate getNgayNhapKho() {
        return ngayNhapKho;
    }

    public void setNgayNhapKho(LocalDate ngayNhapKho) {
        this.ngayNhapKho = ngayNhapKho;
    }

    @Override
    public double calculateVAT() {
        double giaBan = this.donGia * 0.10;
        return giaBan;
    }
}
