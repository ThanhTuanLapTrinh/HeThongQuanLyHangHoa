package vn.edu.giadinh.business.OpenDeleteGoodsForm;

import vn.edu.giadinh.persistence.GoodsDTO;
import vn.edu.giadinh.persistence.OpenDeleteGoodsForm.DeleteGoods.DeleteGoodsGateway;

public class DeleteGoodsUseCase {
    private final DeleteGoodsGateway deleteGoodsGateway;

    public DeleteGoodsUseCase(DeleteGoodsGateway deleteGoodsGateway) {
        this.deleteGoodsGateway = deleteGoodsGateway;
    }

    public boolean execute(String maHang) {
        if (!deleteGoodsGateway.exists(maHang)) {
            throw new IllegalArgumentException("Hàng hóa không tồn tại.");
        }
        GoodsDTO current = deleteGoodsGateway.findById(maHang);
        if (current.getSoLuongTon() > 0) {
            throw new IllegalStateException("Không thể xóa hàng còn tồn kho.");
        }
        // Now, we can simply delete using the ID
        return deleteGoodsGateway.delete(current);
    }
}
