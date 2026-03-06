package vn.edu.giadinh.presentation.OpenAllGoodsAnalyticsForm;

import vn.edu.giadinh.business.GoodsConverter;
import vn.edu.giadinh.business.ResGoodsDTO;

import java.util.List;
import java.util.stream.Collectors;

public class GetAllGoodsUseCase {
    private final AllGoodsAnalyticsGateway gateway;
    public GetAllGoodsUseCase(AllGoodsAnalyticsGateway gateway) {
        this.gateway = gateway;
    }
    public List<ResGoodsDTO> execute() {
        return gateway.getAllGoods().stream()
                .map(GoodsConverter::ResDTOfromGoodsDTO) // Sử dụng phương thức mới
                .collect(Collectors.toList());
    }
}
