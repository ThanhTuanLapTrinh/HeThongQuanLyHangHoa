package vn.edu.giadinh.persistence.OpenDeleteGoodsForm.DeleteGoods;

import vn.edu.giadinh.persistence.GoodsDTO;

public interface DeleteGoodsGateway {
    boolean delete(GoodsDTO goodsDTO);
    GoodsDTO findById(String maHang);
    boolean exists(String maHang);
}
