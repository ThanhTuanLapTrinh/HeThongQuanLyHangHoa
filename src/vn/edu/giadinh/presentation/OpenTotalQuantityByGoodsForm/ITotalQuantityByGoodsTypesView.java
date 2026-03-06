package vn.edu.giadinh.presentation.OpenTotalQuantityByGoodsForm;

import java.util.Map;

public interface ITotalQuantityByGoodsTypesView {
    void showQuantities(Map<String, Integer> quantities);
    void setModel(TotalQuantityByGoodsTypesModel model);
}
