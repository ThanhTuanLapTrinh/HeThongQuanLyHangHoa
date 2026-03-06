package vn.edu.giadinh.presentation.OpenDeleteGoodsForm;

import vn.edu.giadinh.business.ResGoodsDTO;
import vn.edu.giadinh.presentation.GoodsViewItem;
import vn.edu.giadinh.presentation.Publisher;

import java.util.List;

public class OpenDeleteGoodsModel extends Publisher {
    public List<GoodsViewItem> listRestGoodsDTO;

    private ResGoodsDTO resGoodsDTO;

    public void setResGoodsDTO(ResGoodsDTO resGoodsDTO) {
        this.resGoodsDTO = resGoodsDTO;
    }
}
