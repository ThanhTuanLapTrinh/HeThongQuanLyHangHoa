package vn.edu.giadinh.persistence.OpenUpdateGoodsForm;

import vn.edu.giadinh.persistence.GoodsDTO;

public interface UpdateGoodsGateway {
    boolean update(GoodsDTO goodsDTO);
    boolean exists(String maHang);
}
