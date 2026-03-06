package vn.edu.giadinh.business;

import vn.edu.giadinh.business.Entity.Goods;
import vn.edu.giadinh.business.Entity.GoodsCeramic;
import vn.edu.giadinh.business.Entity.GoodsElectronic;
import vn.edu.giadinh.business.Entity.GoodsFood;

public class GoodsResDTOFactory {
    public static Goods createGoods(ResGoodsDTO dto) {
        if (dto.getLoaiHang() == null) {
            throw new IllegalArgumentException("Loại hàng không được để trống");
        }

        switch (dto.getLoaiHang().trim()) {
            case "1": // Thực phẩm
                return new GoodsFood(
                        dto.getMaHang(), dto.getTenHang(),
                        dto.getSoLuongTon(), dto.getDonGia(),
                        "thực phẩm", dto.getNgaySX(), dto.getNgayHH(), dto.getNhaCC()
                );

            case "2": // Điện máy
                return new GoodsElectronic(
                        dto.getMaHang(), dto.getTenHang(),
                        dto.getSoLuongTon(), dto.getDonGia(),
                        "điện tử", dto.getThoiGianBaoHanh(), dto.getCongSuat()
                );

            case "3": // Sành sứ
                return new GoodsCeramic(
                        dto.getMaHang(), dto.getTenHang(),
                        dto.getSoLuongTon(), dto.getDonGia(),
                        "sành sứ", dto.getNhaSX(), dto.getNgayNhapKho()
                );

            default:
                throw new IllegalArgumentException("Loại hàng không hợp lệ");
        }
    }
}
