package vn.edu.giadinh.persistence;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class InMemoryGoodsDB {
    private static final List<GoodsDTO> goodsDTOList = new ArrayList<>();

    static {
        // ... (phần khởi tạo dữ liệu ban đầu) ...
        // Hàng thực phẩm (10 món)
        goodsDTOList.add(createFood("MH01", "Bánh tráng trộn", 5, 20000, "2020-01-01", "2021-01-01", "Barket"));
        goodsDTOList.add(createFood("MH02", "Phở bò Hà Nội", 10, 35000, "2020-02-01", "2021-02-01", "Phở 24"));
        goodsDTOList.add(createFood("MH03", "Bún chả", 8, 30000, "2020-03-01", "2021-03-01", "Bún Chả Hương Liên"));
        goodsDTOList.add(createFood("MH04", "Bánh mì pate", 15, 15000, "2020-04-01", "2021-04-01", "Tiệm Bánh A"));
        goodsDTOList.add(createFood("MH05", "Chả giò", 20, 25000, "2020-05-01", "2021-05-01", "Cơm Tấm 123"));
        goodsDTOList.add(createFood("MH16", "Gỏi cuốn", 25, 22000, "2020-06-01", "2021-06-01", "Nhà Hàng Quê"));
        goodsDTOList.add(createFood("MH17", "Xôi gà", 18, 28000, "2020-07-01", "2021-07-01", "Xôi Yến"));
        goodsDTOList.add(createFood("MH18", "Súp cua", 30, 18000, "2020-08-01", "2021-08-01", "Quán Súp Hương"));
        goodsDTOList.add(createFood("MH19", "Bánh bèo", 22, 15000, "2020-09-01", "2021-09-01", "Bánh Bèo Huế"));
        goodsDTOList.add(createFood("MH20", "Bánh khọt", 28, 20000, "2020-10-01", "2021-10-01", "Bánh Khọt Vũng Tàu"));

        // Hàng điện tử (10 món)
        goodsDTOList.add(createElectronic("MH06", "Điều hòa Panasonic", 5, 20000000, "8 tháng", "100w"));
        goodsDTOList.add(createElectronic("MH07", "Tivi Samsung 55 inch", 3, 15000000, "12 tháng", "200w"));
        goodsDTOList.add(createElectronic("MH08", "Máy giặt LG", 4, 8000000, "18 tháng", "500w"));
        goodsDTOList.add(createElectronic("MH09", "Laptop Dell", 6, 25000000, "24 tháng", "65w"));
        goodsDTOList.add(createElectronic("MH10", "Điện thoại iPhone 14", 7, 30000000, "12 tháng", "20w"));
        goodsDTOList.add(createElectronic("MH21", "Loa Bluetooth Sony", 12, 2500000, "12 tháng", "50w"));
        goodsDTOList.add(createElectronic("MH22", "Máy ảnh Canon EOS", 4, 18000000, "24 tháng", "15w"));
        goodsDTOList.add(createElectronic("MH23", "Máy hút bụi Dyson", 8, 9000000, "18 tháng", "800w"));
        goodsDTOList.add(createElectronic("MH24", "Máy sấy tóc Philips", 20, 500000, "12 tháng", "1200w"));
        goodsDTOList.add(createElectronic("MH25", "Quạt điều hòa Sunhouse", 10, 3500000, "12 tháng", "150w"));

        // Hàng sành sứ (10 món)
        goodsDTOList.add(createCeramic("MH11", "Nồi sứ", 5, 120000, "Ánh Linh Phương", "2020-01-01"));
        goodsDTOList.add(createCeramic("MH12", "Chén sứ trắng", 20, 15000, "Gốm Sứ Minh Long", "2020-02-01"));
        goodsDTOList.add(createCeramic("MH13", "Bình hoa sứ", 10, 80000, "Gốm Chu Đậu", "2020-03-01"));
        goodsDTOList.add(createCeramic("MH14", "Bát tô sứ", 15, 25000, "Gốm Bát Tràng", "2020-04-01"));
        goodsDTOList.add(createCeramic("MH15", "Đĩa sứ tròn", 12, 30000, "Gốm Sứ Minh Long", "2020-05-01"));
        goodsDTOList.add(createCeramic("MH26", "Ly sứ in logo", 50, 20000, "Gốm Bát Tràng", "2020-06-01"));
        goodsDTOList.add(createCeramic("MH27", "Bộ ấm chén", 18, 150000, "Gốm Chu Đậu", "2020-07-01"));
        goodsDTOList.add(createCeramic("MH28", "Tượng sứ", 6, 500000, "Gốm Sứ Minh Long", "2020-08-01"));
        goodsDTOList.add(createCeramic("MH29", "Lọ đựng gia vị", 25, 40000, "Gốm Bát Tràng", "2020-09-01"));
        goodsDTOList.add(createCeramic("MH30", "Khay sứ chữ nhật", 14, 35000, "Gốm Chu Đậu", "2020-10-01"));
        goodsDTOList.add(createFood("MH31", "Bánh tráng trộn", 0, 25000, "2020-06-09", "2021-06-09", "Bánh tráng Bà Lan"));
    }

    public static List<GoodsDTO> getAllGoods() {
        return new ArrayList<>(goodsDTOList);
    }

    public static GoodsDTO findById(String maHang) {
        return goodsDTOList.stream()
                .filter(g -> g.getMaHang().equals(maHang))
                .findFirst()
                .orElse(null);
    }

    public static boolean exists(String maHang) {
        return goodsDTOList.stream().anyMatch(g -> g.getMaHang().equals(maHang));
    }

    public static boolean deleteGoods(String maHang) {
        return goodsDTOList.removeIf(g -> g.getMaHang().equals(maHang));
    }

    /**
     * Phương thức mới để thêm một hàng hóa vào danh sách.
     * Kiểm tra xem mã hàng đã tồn tại chưa để đảm bảo tính duy nhất.
     */
    public static void addGoods(GoodsDTO goodsDTO) {
        if (!exists(goodsDTO.getMaHang())) {
            goodsDTOList.add(goodsDTO);
        } else {
            // Có thể xử lý lỗi ở đây, ví dụ: throw exception
            System.err.println("Lỗi: Mã hàng " + goodsDTO.getMaHang() + " đã tồn tại.");
        }
    }

    /**
     * Cập nhật thông tin của một hàng hóa.
     * @param updatedGoodsDTO Đối tượng GoodsDTO chứa thông tin cập nhật.
     * @return true nếu cập nhật thành công, false nếu không tìm thấy hàng hóa.
     */
    public static boolean updateGoods(GoodsDTO updatedGoodsDTO) {
        for (int i = 0; i < goodsDTOList.size(); i++) {
            if (goodsDTOList.get(i).getMaHang().equals(updatedGoodsDTO.getMaHang())) {
                goodsDTOList.set(i, updatedGoodsDTO);
                return true;
            }
        }
        return false;
    }

    private static GoodsDTO createFood(String ma, String ten, int soLuong, double donGia,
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

    private static GoodsDTO createElectronic(String ma, String ten, int soLuong, double donGia,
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

    private static GoodsDTO createCeramic(String ma, String ten, int soLuong, double donGia,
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