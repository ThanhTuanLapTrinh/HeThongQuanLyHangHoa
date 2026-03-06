package vn.edu.giadinh.presentation.OpenTotalQuantityByGoodsForm;

import vn.edu.giadinh.business.Entity.Goods;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TotalQuantityUseCase {
    private final TotalQuantityGateway gateway;

    public TotalQuantityUseCase(TotalQuantityGateway gateway) {
        this.gateway = gateway;
    }

    public Map<String, Integer> execute() {
        return gateway.getQuantitiesByType();
    }
}
