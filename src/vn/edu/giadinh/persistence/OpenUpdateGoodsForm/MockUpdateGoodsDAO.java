package vn.edu.giadinh.persistence.OpenUpdateGoodsForm;

import vn.edu.giadinh.persistence.GoodsDTO;
import vn.edu.giadinh.persistence.InMemoryGoodsDB;

import java.util.ArrayList;
import java.util.List;

public class MockUpdateGoodsDAO implements UpdateGoodsGateway{
    @Override
    public boolean exists(String maHang) {
        return InMemoryGoodsDB.exists(maHang);
    }

    @Override
    public boolean update(GoodsDTO goodsDTO) {
        return InMemoryGoodsDB.updateGoods(goodsDTO);
    }
}
