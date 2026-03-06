package vn.edu.giadinh.presentation.OpenUpdateGoodsForm;

import vn.edu.giadinh.presentation.GoodsViewItem;

import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.util.List;
import java.util.Map;

public interface IOpenUpdateGoodsFormView {
    void showGoodsList(List<GoodsViewItem> goods);
    void showGoodsDetails(GoodsViewItem item);
    void showMessage(String message, String title, int messageType);
    void clearForm();
    Map<String, String> getFormData();
    void addUpdateListener(ActionListener listener);
    void addClearListener(ActionListener listener);
    void addTableClickListener(MouseAdapter listener);
    int getSelectedRow();

    // Thêm phương thức này vào giao diện để Controller có thể gọi
    void setModel(OpenUpdateGoodsFormModel model);
}
