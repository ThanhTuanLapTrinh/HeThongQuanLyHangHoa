package vn.edu.giadinh.presentation.OpenSearchGoodsForm;

import vn.edu.giadinh.presentation.OpenSearchGoodsForm.ExpiringGoodsModel;
import vn.edu.giadinh.presentation.GoodsViewItem;

import java.util.List;

public interface IExpiringGoodsView {

    void setModel(ExpiringGoodsModel model);

    void showExpiringGoodsList(List<GoodsViewItem> goods);

    void showMessage(String message, String title, int messageType);

    void clearForm();

}
