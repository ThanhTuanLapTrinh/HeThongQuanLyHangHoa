package vn.edu.giadinh.presentation.OpenSearchGoodsForm;

import vn.edu.giadinh.business.ResGoodsDTO;
import vn.edu.giadinh.presentation.OpenSearchGoodsForm.ExpiringGoodsGateway;

import java.util.List;

public class ExpiringGoodsUseCase {
    private final vn.edu.giadinh.presentation.OpenSearchGoodsForm.ExpiringGoodsGateway gateway;

    public ExpiringGoodsUseCase(vn.edu.giadinh.presentation.OpenSearchGoodsForm.ExpiringGoodsGateway gateway) {
        this.gateway = gateway;
    }

    public List<ResGoodsDTO> execute() {
        return gateway.getExpiringGoods();
    }
}
