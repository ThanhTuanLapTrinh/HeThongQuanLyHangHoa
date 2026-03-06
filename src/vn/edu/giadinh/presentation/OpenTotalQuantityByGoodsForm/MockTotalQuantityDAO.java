package vn.edu.giadinh.presentation.OpenTotalQuantityByGoodsForm;

import java.util.HashMap;
import java.util.Map;

public class MockTotalQuantityDAO implements TotalQuantityGateway{
    @Override
    public Map<String, Integer> getQuantitiesByType() {
        Map<String, Integer> quantities = new HashMap<>();
        quantities.put("Thực phẩm", 150);
        quantities.put("Điện tử", 45);
        quantities.put("Sành sứ", 80);
        return quantities;
    }
}
