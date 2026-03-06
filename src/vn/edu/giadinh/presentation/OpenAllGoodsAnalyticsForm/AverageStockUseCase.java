package vn.edu.giadinh.presentation.OpenAllGoodsAnalyticsForm;

import vn.edu.giadinh.business.Entity.Goods;
import vn.edu.giadinh.business.GoodsConverter;
import vn.edu.giadinh.business.ResGoodsDTO;
import vn.edu.giadinh.persistence.GoodsDTO;

import java.util.List;
import java.util.stream.Collectors;

public class AverageStockUseCase {
    private final AllGoodsAnalyticsGateway gateway;
    public AverageStockUseCase(AllGoodsAnalyticsGateway gateway) {
        this.gateway = gateway;
    }
    public double execute() {
        List<ResGoodsDTO> goods = gateway.getAllGoods().stream()
                .map(GoodsConverter::ResDTOfromGoodsDTO) // Sử dụng phương thức mới
                .collect(Collectors.toList());
        return goods.stream()
                .mapToInt(ResGoodsDTO::getSoLuongTon)
                .average()
                .orElse(0);
    }
}
