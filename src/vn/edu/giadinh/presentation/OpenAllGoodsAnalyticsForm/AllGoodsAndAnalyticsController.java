package vn.edu.giadinh.presentation.OpenAllGoodsAnalyticsForm;

import vn.edu.giadinh.business.ResGoodsDTO;
import vn.edu.giadinh.presentation.GoodsViewItem;
import vn.edu.giadinh.business.GoodsConverter; // Import the new converter

import java.util.List;
import java.util.stream.Collectors;

public class AllGoodsAndAnalyticsController {
    private final GetAllGoodsUseCase allGoodsUC;
    private final AverageStockUseCase averageStockUC;
    private final AllGoodsAndAnalyticsModel model;
    public AllGoodsAndAnalyticsController(GetAllGoodsUseCase allGoodsUC,
                                          AverageStockUseCase averageStockUC,
                                          AllGoodsAndAnalyticsModel model) {
        this.allGoodsUC = allGoodsUC;
        this.averageStockUC = averageStockUC;
        this.model = model;
    }
    public void execute() {
        List<ResGoodsDTO> dtoList = allGoodsUC.execute();
        List<GoodsViewItem> presenList = dtoList.stream()
                .map(GoodsConverter::toGoodsViewItem) // Sử dụng converter
                .collect(Collectors.toList());
        model.setAllGoodsList(presenList);
        double avg = averageStockUC.execute();
        model.setAverageStock(avg);
        model.notifySubscribers();
    }
}
    