package vn.edu.giadinh.presentation.OpenAllGoodsAnalyticsForm;

import vn.edu.giadinh.business.ResGoodsDTO;
import vn.edu.giadinh.persistence.GoodsDTO;

import java.util.List;

public interface AllGoodsAnalyticsGateway {
    List<GoodsDTO> getAllGoods();
}
