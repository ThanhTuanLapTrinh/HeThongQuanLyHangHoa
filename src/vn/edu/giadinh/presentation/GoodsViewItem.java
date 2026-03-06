package vn.edu.giadinh.presentation;

import vn.edu.giadinh.business.GoodsConverter;
import vn.edu.giadinh.business.ResGoodsDTO;
import vn.edu.giadinh.business.GoodsConverter; // Import the new converter

import static com.mysql.cj.util.TimeUtil.DATE_FORMATTER;

public class GoodsViewItem {
    public String maHang;
    public String tenHang;
    public String soLuongTon;
    public String donGia;
    public String loaiHang;
    public String vat;
    public String ngaySX;
    public String ngayHH;
    public String nhaCC;
    public String baoHanh;
    public String congSuat;
    public String nhaSX;
    public String ngayNhapKho;

    // Default constructor for easier mapping
    public GoodsViewItem() {
    }

    // Constructor
    public GoodsViewItem(ResGoodsDTO dto) {
        this.maHang = dto.getMaHang();
        this.tenHang = dto.getTenHang();
        this.soLuongTon = String.valueOf(dto.getSoLuongTon());
        this.donGia = String.valueOf(dto.getDonGia());
        this.loaiHang = dto.getLoaiHang();
        this.vat = String.valueOf(dto.getVat());
        // Chỉ khởi tạo các trường cần thiết
        if (dto.getNgaySX() != null) this.ngaySX = dto.getNgaySX().format(DATE_FORMATTER);
        if (dto.getNgayHH() != null) this.ngayHH = dto.getNgayHH().format(DATE_FORMATTER);
        this.nhaCC = dto.getNhaCC();
        this.baoHanh = dto.getThoiGianBaoHanh();
        this.congSuat = dto.getCongSuat();
        this.nhaSX = dto.getNhaSX();
        if (dto.getNgayNhapKho() != null) this.ngayNhapKho = dto.getNgayNhapKho().format(DATE_FORMATTER);
    }

    // Cập nhật phương thức toGoodsViewItem
    public static GoodsViewItem toGoodsViewItem(ResGoodsDTO dto) {
        return new GoodsViewItem(dto); // Chỉ khởi tạo một lần
    }
}
