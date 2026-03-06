package vn.edu.giadinh.business;

import vn.edu.giadinh.business.Entity.Goods;
import vn.edu.giadinh.business.Entity.GoodsCeramic;
import vn.edu.giadinh.business.Entity.GoodsElectronic;
import vn.edu.giadinh.business.Entity.GoodsFood;

import java.time.LocalDate;

public class GoodsFactory {
    public static Goods createGoods(
            String maHang,
            String tenHang,
            int soLuongTon,
            double donGia,
            String loaiHang,
            LocalDate ngaySX,
            LocalDate ngayHH,
            String nhaCC,
            String baoHanh,
            String congSuat,
            String nhaSX,
            LocalDate ngayNhap
    ) {
        // Các tham số tuỳ chọn
        LocalDate ngaySX1 = ngaySX;
        LocalDate ngayHH1 = ngayHH;
        String nhaCC1 = nhaCC;
        String baoHanh1 = baoHanh;
        String congSuat1 = congSuat;
        String nhaSX1 = nhaSX;
        LocalDate ngayNhap1 = ngayNhap;
        switch (loaiHang.toLowerCase()) {
            case "thực phẩm":
                return new GoodsFood(maHang, tenHang, soLuongTon, donGia,
                        loaiHang, ngaySX, ngayHH, nhaCC);

            case "điện tử":
                return new GoodsElectronic(maHang, tenHang, soLuongTon, donGia,
                        loaiHang, baoHanh, congSuat);

            case "sành sứ":
                return new GoodsCeramic(maHang, tenHang, soLuongTon, donGia,
                        loaiHang, nhaSX, ngayNhap);

            default:
                throw new IllegalArgumentException("Loại hàng không hợp lệ");
        }
    }
}
