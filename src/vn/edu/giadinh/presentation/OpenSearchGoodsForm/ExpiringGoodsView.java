package vn.edu.giadinh.presentation.OpenSearchGoodsForm;

import vn.edu.giadinh.presentation.OpenSearchGoodsForm.ExpiringGoodsModel;
import vn.edu.giadinh.presentation.GoodsViewItem;
import vn.edu.giadinh.presentation.Subscriber;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ExpiringGoodsView extends JPanel implements Subscriber,IExpiringGoodsView {
    private JTable table;

    private DefaultTableModel tableModel;
    private ExpiringGoodsModel model;
    public ExpiringGoodsView() {
        setLayout(new BorderLayout());

        String[] columns = {"ID", "Tên hàng", "Hạn sử dụng", "Nhà cung cấp"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(100, 149, 237));
        table.getTableHeader().setForeground(new Color(255, 255, 255));
        table.setGridColor(new Color(200, 200, 200));
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) c.setBackground(row % 2 == 0 ? new Color(255, 255, 255) : Color.WHITE);
                return c;
            }
        });
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JLabel title = new JLabel("Sản phẩm còn 1 tuần là hết hạn", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);
    }

    @Override
    public void showExpiringGoodsList(List<GoodsViewItem> goods) {

    }

    @Override
    public void setModel(ExpiringGoodsModel model) {
        this.model = model;
        model.registerSubscriber(this);
    }

    @Override
    public void showMessage(String message, String title, int messageType) {

    }

    @Override
    public void clearForm() {

    }

    @Override
    public void update() {
        tableModel.setRowCount(0);
        if (model != null && model.expiringGoodsList != null) {
            for (GoodsViewItem item : model.expiringGoodsList) {
                Object[] row = {item.maHang, item.tenHang, item.ngayHH, item.nhaCC};
                tableModel.addRow(row);
            }
        }
    }
}
