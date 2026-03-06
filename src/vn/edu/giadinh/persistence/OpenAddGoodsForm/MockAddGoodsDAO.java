package vn.edu.giadinh.persistence.OpenAddGoodsForm;

import vn.edu.giadinh.persistence.GoodsDTO;
import vn.edu.giadinh.persistence.InMemoryGoodsDB;

public class MockAddGoodsDAO implements AddGoodsGateway {

    @Override
    public boolean save(GoodsDTO dto) {
        // Gọi phương thức addGoods của kho dữ liệu chung
        InMemoryGoodsDB.addGoods(dto);
        // Trả về true để báo hiệu đã lưu thành công
        return true;
    }

    @Override
    public boolean exists(String maHang) {
        return InMemoryGoodsDB.exists(maHang);
    }
}
