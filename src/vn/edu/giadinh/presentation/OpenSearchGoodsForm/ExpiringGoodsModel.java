package vn.edu.giadinh.presentation.OpenSearchGoodsForm;

import vn.edu.giadinh.presentation.GoodsViewItem;
import vn.edu.giadinh.presentation.Publisher;

import java.util.List;

public class ExpiringGoodsModel extends Publisher {
    public List<GoodsViewItem> expiringGoodsList;

    public void setExpiringGoodsList(List<GoodsViewItem> expiringGoodsList) {
        this.expiringGoodsList = expiringGoodsList;
    }

    public void notifySubscribers() {
        // Notify subscribers to update the view
    }
}
