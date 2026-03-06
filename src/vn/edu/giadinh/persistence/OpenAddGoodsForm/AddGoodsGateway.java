package vn.edu.giadinh.persistence.OpenAddGoodsForm;

import vn.edu.giadinh.persistence.GoodsDTO;

public interface AddGoodsGateway {
    boolean save(GoodsDTO dto);
    boolean exists(String maHang); // Thêm phương thức này vào
}
