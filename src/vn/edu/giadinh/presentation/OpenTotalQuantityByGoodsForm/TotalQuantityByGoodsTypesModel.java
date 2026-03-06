package vn.edu.giadinh.presentation.OpenTotalQuantityByGoodsForm;

import vn.edu.giadinh.presentation.Publisher;

import java.util.Map;

public class TotalQuantityByGoodsTypesModel extends Publisher {
    public Map<String, Integer> quantitiesByType;

    public void setQuantities(Map<String, Integer> quantities) {
        this.quantitiesByType = quantities;
    }
}
