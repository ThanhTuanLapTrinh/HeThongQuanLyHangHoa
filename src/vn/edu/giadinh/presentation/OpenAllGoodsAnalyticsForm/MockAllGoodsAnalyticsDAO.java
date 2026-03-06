package vn.edu.giadinh.presentation.OpenAllGoodsAnalyticsForm;

import vn.edu.giadinh.persistence.GoodsDTO;

import java.util.ArrayList;
import java.util.List;

public class MockAllGoodsAnalyticsDAO implements AllGoodsAnalyticsGateway {
    @Override
    public List<GoodsDTO> getAllGoods() {
        List<GoodsDTO> goodsList = new ArrayList<>();

        // Thêm dữ liệu giả lập
        GoodsDTO food = new GoodsDTO();
        food.setMaHang("F001");
        food.setTenHang("Gạo");
        food.setSoLuongTon(50);
        food.setDonGia(20000);
        food.setLoaiHang("Thực phẩm");
        goodsList.add(food);

        GoodsDTO electronic = new GoodsDTO();
        electronic.setMaHang("E001");
        electronic.setTenHang("Tivi");
        electronic.setSoLuongTon(10);
        electronic.setDonGia(10000000);
        electronic.setLoaiHang("Điện tử");
        goodsList.add(electronic);

        return goodsList;
    }
}
