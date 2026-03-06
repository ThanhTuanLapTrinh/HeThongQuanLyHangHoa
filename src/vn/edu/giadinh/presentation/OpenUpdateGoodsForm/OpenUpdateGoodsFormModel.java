package vn.edu.giadinh.presentation.OpenUpdateGoodsForm;

import vn.edu.giadinh.business.ResGoodsDTO;
import vn.edu.giadinh.presentation.GoodsViewItem;
import vn.edu.giadinh.presentation.Publisher;

import java.util.List;

public class OpenUpdateGoodsFormModel extends Publisher {
    public List<GoodsViewItem> listRestGoodsDTO;

    private ResGoodsDTO resGoodsDTO;

    public void setResGoodsDTO(ResGoodsDTO resGoodsDTO) {
        this.resGoodsDTO = resGoodsDTO;
    }
}
