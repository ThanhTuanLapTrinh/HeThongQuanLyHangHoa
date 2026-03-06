package vn.edu.giadinh.persistence.OpenDeleteGoodsForm.DeleteGoods;

import vn.edu.giadinh.persistence.GoodsDTO;
import vn.edu.giadinh.persistence.InMemoryGoodsDB;

public class MockDeleteGoodsDAO implements DeleteGoodsGateway{

    @Override
    public boolean delete(GoodsDTO dto) {
        // Tìm theo mã hàng và xóa
        return InMemoryGoodsDB.deleteGoods(dto.getMaHang());
    }

    @Override
    public GoodsDTO findById(String maHang) {
        return InMemoryGoodsDB.findById(maHang);
    }

    @Override
    public boolean exists(String maHang) {
        return InMemoryGoodsDB.exists(maHang);
    }
}
