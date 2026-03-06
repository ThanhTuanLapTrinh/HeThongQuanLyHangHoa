package vn.edu.giadinh.persistence.OpenDeleteGoodsForm;

import vn.edu.giadinh.persistence.GoodsDTO;
import vn.edu.giadinh.persistence.InMemoryGoodsDB;

import java.util.List;

public class MockOpenDeleteGoodsDAO implements OpenDeleteGoodsGateway {

    @Override
    public List<GoodsDTO> getAllGoods() {
        return InMemoryGoodsDB.getAllGoods();
    }

}
