package vn.edu.giadinh.presentation.OpenTotalQuantityByGoodsForm;

import vn.edu.giadinh.presentation.Subscriber;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Map;

public class TotalQuantityByGoodsTypesView extends JPanel implements Subscriber, ITotalQuantityByGoodsTypesView {
    private JTable table;
    private DefaultTableModel tableModel;
    private TotalQuantityByGoodsTypesModel model;

    public TotalQuantityByGoodsTypesView() {
        setLayout(new BorderLayout());

        String[] columns = {"Loại hàng", "Tổng số lượng"};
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

        JLabel title = new JLabel("Tổng số lượng cho từng loại hàng hóa", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);
    }

    @Override
    public void showQuantities(Map<String, Integer> quantities) {

    }

    public void setModel(TotalQuantityByGoodsTypesModel model) {
        this.model = model;
        model.registerSubscriber(this);
    }

    @Override
    public void update() {
        tableModel.setRowCount(0);
        if (model != null && model.quantitiesByType != null) {
            for (Map.Entry<String, Integer> entry : model.quantitiesByType.entrySet()) {
                Object[] row = {entry.getKey(), entry.getValue()};
                tableModel.addRow(row);
            }
        }
    }
}
