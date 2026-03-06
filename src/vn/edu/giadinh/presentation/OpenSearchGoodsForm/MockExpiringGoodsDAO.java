package vn.edu.giadinh.persistence;

import vn.edu.giadinh.business.ResGoodsDTO;
import vn.edu.giadinh.presentation.OpenSearchGoodsForm.ExpiringGoodsGateway;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MockExpiringGoodsDAO implements ExpiringGoodsGateway {
    @Override
    public List<ResGoodsDTO> getExpiringGoods() {
        // Giả lập dữ liệu hàng hóa sắp hết hạn
        List<ResGoodsDTO> expiringGoods = new ArrayList<>();

        // Thêm một số hàng hóa giả lập
        ResGoodsDTO item1 = new ResGoodsDTO();
        item1.setMaHang("001");
        item1.setTenHang("Sữa tươi");
        item1.setSoLuongTon(10);
        item1.setDonGia(20000);
        item1.setLoaiHang("Thực phẩm");
        item1.setNgayHH(LocalDate.now().plusDays(5)); // Hết hạn trong 5 ngày
        expiringGoods.add(item1);

        ResGoodsDTO item2 = new ResGoodsDTO();
        item2.setMaHang("002");
        item2.setTenHang("Bánh mì");
        item2.setSoLuongTon(20);
        item2.setDonGia(5000);
        item2.setLoaiHang("Thực phẩm");
        item2.setNgayHH(LocalDate.now().plusDays(2)); // Hết hạn trong 2 ngày
        expiringGoods.add(item2);

        return expiringGoods;
    }
}
