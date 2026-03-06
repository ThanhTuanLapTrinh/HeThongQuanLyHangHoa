package vn.edu.giadinh.presentation.OpenAddGoodsForm;

import vn.edu.giadinh.business.ResGoodsDTO;
import vn.edu.giadinh.presentation.Publisher;

import java.util.List;

public class OpenAddGoodsModel extends Publisher {
    public List<CategoryItem> categoryItems;

    private ResGoodsDTO resGoodsDTO;

    public boolean setResGoodsDTO(ResGoodsDTO resGoodsDTO) {
        this.resGoodsDTO = resGoodsDTO;
        notifySubscribers();
        return true;
    }

    public ResGoodsDTO getResGoodsDTO() {
        return resGoodsDTO;
    }

    public void setCategoryItems(List<CategoryItem> categoryItems) {
        this.categoryItems = categoryItems;
        notifySubscribers();
    }

}
