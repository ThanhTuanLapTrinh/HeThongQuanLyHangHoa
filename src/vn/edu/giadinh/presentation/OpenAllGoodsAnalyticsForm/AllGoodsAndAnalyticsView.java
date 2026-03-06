package vn.edu.giadinh.presentation.OpenAllGoodsAnalyticsForm;

import vn.edu.giadinh.presentation.GoodsViewItem;
import vn.edu.giadinh.presentation.Subscriber;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AllGoodsAndAnalyticsView extends JPanel implements Subscriber, IAllGoodsAnalytics {
    private JTable table;
    private DefaultTableModel tableModel;
    private AllGoodsAndAnalyticsModel model;

    public AllGoodsAndAnalyticsView() {
        setLayout(new BorderLayout(10, 10));
        String[] columns = {"Mã hàng", "Tên hàng", "Số lượng tồn", "Đơn giá", "Loại hàng"};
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
        add(new JScrollPane(table), BorderLayout.CENTER);
    }
    private JPanel createFormRow(String label, JComponent input, Font font) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBackground(new Color(245, 250, 255));
        JLabel lbl = new JLabel(label);
        lbl.setPreferredSize(new Dimension(180, 25)); // Increased width for label
        lbl.setFont(font);
        input.setPreferredSize(new Dimension(200, 25));
        panel.add(lbl);
        panel.add(input);
        return panel;
    }
    private void styleButton(JButton button, Color bgColor) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(100, 35));
    }
    private void styleTextField(JTextField textField) {
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textField.setPreferredSize(new Dimension(180, 28));
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
    }
    @Override
    public void showAllGoods(List<GoodsViewItem> goods) {
        tableModel.setRowCount(0);
        for (GoodsViewItem item : goods) {
            Object[] row = {item.maHang, item.tenHang, item.soLuongTon, item.donGia, item.loaiHang};
            tableModel.addRow(row);
        }
    }
    @Override
    public void showAverageStock(double average) {
        JOptionPane.showMessageDialog(this, "Trung bình số lượng tồn: " + average);
    }
    @Override
    public void update() {
        showAllGoods(model.allGoodsList);
        showAverageStock(model.averageStock);
    }
}
