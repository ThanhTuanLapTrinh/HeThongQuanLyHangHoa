package vn.edu.giadinh.persistence.OpenUpdateGoodsForm;

import vn.edu.giadinh.persistence.GoodsDTO;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MockOpenUpdateGoodsDAO implements OpenUpdateGoodsGateway {
    private List<GoodsDTO> listGateway = null;
    @Override
    public List<GoodsDTO> listGateway() {
        listGateway = new ArrayList<GoodsDTO>();

        // Hàng thực phẩm (10 món)
        listGateway.add(createFood("MH01", "Bánh tráng trộn", 5, 20000, "2020-01-01", "2021-01-01", "Barket"));
        listGateway.add(createFood("MH02", "Phở bò Hà Nội", 10, 35000, "2020-02-01", "2021-02-01", "Phở 24"));
        listGateway.add(createFood("MH03", "Bún chả", 8, 30000, "2020-03-01", "2021-03-01", "Bún Chả Hương Liên"));
        listGateway.add(createFood("MH04", "Bánh mì pate", 15, 15000, "2020-04-01", "2021-04-01", "Tiệm Bánh A"));
        listGateway.add(createFood("MH05", "Chả giò", 20, 25000, "2020-05-01", "2021-05-01", "Cơm Tấm 123"));
        listGateway.add(createFood("MH16", "Gỏi cuốn", 25, 22000, "2020-06-01", "2021-06-01", "Nhà Hàng Quê"));
        listGateway.add(createFood("MH17", "Xôi gà", 18, 28000, "2020-07-01", "2021-07-01", "Xôi Yến"));
        listGateway.add(createFood("MH18", "Súp cua", 30, 18000, "2020-08-01", "2021-08-01", "Quán Súp Hương"));
        listGateway.add(createFood("MH19", "Bánh bèo", 22, 15000, "2020-09-01", "2021-09-01", "Bánh Bèo Huế"));
        listGateway.add(createFood("MH20", "Bánh khọt", 28, 20000, "2020-10-01", "2021-10-01", "Bánh Khọt Vũng Tàu"));

        // Hàng điện tử (10 món)
        listGateway.add(createElectronic("MH06", "Điều hòa Panasonic", 5, 20000000, "8 tháng", "100w"));
        listGateway.add(createElectronic("MH07", "Tivi Samsung 55 inch", 3, 15000000, "12 tháng", "200w"));
        listGateway.add(createElectronic("MH08", "Máy giặt LG", 4, 8000000, "18 tháng", "500w"));
        listGateway.add(createElectronic("MH09", "Laptop Dell", 6, 25000000, "24 tháng", "65w"));
        listGateway.add(createElectronic("MH10", "Điện thoại iPhone 14", 7, 30000000, "12 tháng", "20w"));
        listGateway.add(createElectronic("MH21", "Loa Bluetooth Sony", 12, 2500000, "12 tháng", "50w"));
        listGateway.add(createElectronic("MH22", "Máy ảnh Canon EOS", 4, 18000000, "24 tháng", "15w"));
        listGateway.add(createElectronic("MH23", "Máy hút bụi Dyson", 8, 9000000, "18 tháng", "800w"));
        listGateway.add(createElectronic("MH24", "Máy sấy tóc Philips", 20, 500000, "12 tháng", "1200w"));
        listGateway.add(createElectronic("MH25", "Quạt điều hòa Sunhouse", 10, 3500000, "12 tháng", "150w"));

        // Hàng sành sứ (10 món)
        listGateway.add(createCeramic("MH11", "Nồi sứ", 5, 120000, "Ánh Linh Phương", "2020-01-01"));
        listGateway.add(createCeramic("MH12", "Chén sứ trắng", 20, 15000, "Gốm Sứ Minh Long", "2020-02-01"));
        listGateway.add(createCeramic("MH13", "Bình hoa sứ", 10, 80000, "Gốm Chu Đậu", "2020-03-01"));
        listGateway.add(createCeramic("MH14", "Bát tô sứ", 15, 25000, "Gốm Bát Tràng", "2020-04-01"));
        listGateway.add(createCeramic("MH15", "Đĩa sứ tròn", 12, 30000, "Gốm Sứ Minh Long", "2020-05-01"));
        listGateway.add(createCeramic("MH26", "Ly sứ in logo", 50, 20000, "Gốm Bát Tràng", "2020-06-01"));
        listGateway.add(createCeramic("MH27", "Bộ ấm chén", 18, 150000, "Gốm Chu Đậu", "2020-07-01"));
        listGateway.add(createCeramic("MH28", "Tượng sứ", 6, 500000, "Gốm Sứ Minh Long", "2020-08-01"));
        listGateway.add(createCeramic("MH29", "Lọ đựng gia vị", 25, 40000, "Gốm Bát Tràng", "2020-09-01"));
        listGateway.add(createCeramic("MH30", "Khay sứ chữ nhật", 14, 35000, "Gốm Chu Đậu", "2020-10-01"));
        return listGateway;
    }

    private GoodsDTO createFood(String ma, String ten, int soLuong, double donGia,
                                String ngaySX, String ngayHH, String nhaCC) {
        GoodsDTO dto = new GoodsDTO();
        dto.setMaHang(ma);
        dto.setTenHang(ten);
        dto.setSoLuongTon(soLuong);
        dto.setDonGia(donGia);
        dto.setLoaiHang("Thực phẩm");
        dto.setNgaySX(LocalDate.parse(ngaySX));
        dto.setNgayHH(LocalDate.parse(ngayHH));
        dto.setNhaCC(nhaCC);
        return dto;
    }

    private GoodsDTO createElectronic(String ma, String ten, int soLuong, double donGia,
                                      String baoHanh, String congSuat) {
        GoodsDTO dto = new GoodsDTO();
        dto.setMaHang(ma);
        dto.setTenHang(ten);
        dto.setSoLuongTon(soLuong);
        dto.setDonGia(donGia);
        dto.setLoaiHang("Điện tử");
        dto.setThoiGianBaoHanh(baoHanh);
        dto.setCongSuat(congSuat);
        return dto;
    }

    private GoodsDTO createCeramic(String ma, String ten, int soLuong, double donGia,
                                   String nhaSX, String ngayNhapKho) {
        GoodsDTO dto = new GoodsDTO();
        dto.setMaHang(ma);
        dto.setTenHang(ten);
        dto.setSoLuongTon(soLuong);
        dto.setDonGia(donGia);
        dto.setLoaiHang("Sành sứ");
        dto.setNhaSX(nhaSX);
        dto.setNgayNhapKho(LocalDate.parse(ngayNhapKho));
        return dto;
    }
}
