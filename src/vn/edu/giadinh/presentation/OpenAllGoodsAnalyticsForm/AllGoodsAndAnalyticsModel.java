package vn.edu.giadinh.presentation.OpenAllGoodsAnalyticsForm;

import vn.edu.giadinh.presentation.GoodsViewItem;
import vn.edu.giadinh.presentation.Publisher;

import java.util.List;

public class AllGoodsAndAnalyticsModel extends Publisher {
    public List<GoodsViewItem> allGoodsList;
    public double averageStock;
    public void setAllGoodsList(List<GoodsViewItem> goods) {
        this.allGoodsList = goods;
    }
    public void setAverageStock(double avg) {
        this.averageStock = avg;
    }
    public void notifySubscribers() {
        // Notify subscribers to update the view
    }
}
