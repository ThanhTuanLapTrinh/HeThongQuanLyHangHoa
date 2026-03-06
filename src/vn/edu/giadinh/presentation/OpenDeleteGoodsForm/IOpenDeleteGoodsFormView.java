package vn.edu.giadinh.presentation.OpenDeleteGoodsForm;

import vn.edu.giadinh.presentation.GoodsViewItem;

import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.util.List;

public interface IOpenDeleteGoodsFormView {
    void showGoodsList(List<GoodsViewItem> goods);
    void showGoodsDetails(GoodsViewItem item);
    void showMessage(String message, String title, int messageType);
    void clearForm();
    String getMaHangToDelete(); // This is for getting the ID to delete
    void addDeleteListener(ActionListener listener);
    void addClearListener(ActionListener listener);
    void addTableClickListener(MouseAdapter listener);
    int getSelectedRow();
    void setModel(OpenDeleteGoodsModel model); // Correctly defined in the interface
}
