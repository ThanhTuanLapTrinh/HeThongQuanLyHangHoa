package vn.edu.giadinh.presentation.OpenAllGoodsAnalyticsForm;

import vn.edu.giadinh.presentation.GoodsViewItem;

import java.util.List;

public interface IAllGoodsAnalytics {
    void showAllGoods(List<GoodsViewItem> goods);
    void showAverageStock(double average);
}
