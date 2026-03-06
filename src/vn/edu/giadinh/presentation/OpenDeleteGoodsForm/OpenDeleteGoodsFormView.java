package vn.edu.giadinh.presentation.OpenDeleteGoodsForm;

import vn.edu.giadinh.business.ResGoodsDTO;
import vn.edu.giadinh.presentation.GoodsViewItem;
import vn.edu.giadinh.presentation.OpenAddGoodsForm.CategoryItem;
import vn.edu.giadinh.presentation.Subscriber;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.*;
import java.util.List;

public class OpenDeleteGoodsFormView extends JPanel implements Subscriber, IOpenDeleteGoodsFormView{
    private JTextField txtMaHang, txtTenHang, txtSoLuongTon, txtDonGia;
    private JButton btnDelete, btnClear;
    private JComboBox<String> comboLoaiHang;
    private OpenDeleteGoodsModel model;
    private JTable table;
    private DefaultTableModel tableModel;

    @Override
    public void showGoodsList(List<GoodsViewItem> goods) {
        tableModel.setRowCount(0);
        if (goods == null) return;

        Set<String> uniqueLoaiHang = new HashSet<>();

        for (GoodsViewItem item : goods) {
            // Sử dụng phương thức cleanString() khi lấy dữ liệu
            String cleanedLoaiHang = cleanString(item.loaiHang);

            Object[] row = {
                    item.maHang,
                    item.tenHang,
                    item.soLuongTon,
                    item.donGia,
                    cleanedLoaiHang,
                    item.vat
            };
            tableModel.addRow(row);
            uniqueLoaiHang.add(cleanedLoaiHang);
        }

        comboLoaiHang.removeAllItems();
        for (String loai : uniqueLoaiHang) {
            if (loai != null && !loai.isEmpty()) {
                comboLoaiHang.addItem(loai);
            }
        }

        clean();
    }

    @Override
    public void showGoodsDetails(GoodsViewItem item) {
        txtMaHang.setText(item.maHang);
        txtTenHang.setText(item.tenHang);
        txtSoLuongTon.setText(item.soLuongTon);
        txtDonGia.setText(item.donGia);
        comboLoaiHang.setSelectedItem(item.loaiHang);
        btnDelete.setEnabled(true);
    }

    @Override
    public void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }

    @Override
    public void clearForm() {
        clean();
    }

    @Override
    public void addDeleteListener(ActionListener listener) {
        btnDelete.addActionListener(listener);
    }

    @Override
    public void addClearListener(ActionListener listener) {
        btnClear.addActionListener(listener);
    }

    @Override
    public void addTableClickListener(MouseAdapter listener) {
        table.addMouseListener(listener);
    }

    @Override
    public int getSelectedRow() {
        return table.getSelectedRow();
    }

    @Override
    public void setModel(OpenDeleteGoodsModel model) {
        this.model = model;
        model.registerSubscriber(this);
    }

    public OpenDeleteGoodsFormView(){
        setLayout(new BorderLayout());

        Color backgroundColor = new Color(245, 250, 255);
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 14);
        Font titleFont = new Font("Segoe UI", Font.BOLD, 20);

        String[] columns = {"ID", "Tên hàng", "Số lượng tồn", "Đơn giá", "Loại hàng", "VAT"};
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

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        leftPanel.setBackground(backgroundColor);

        JLabel title = new JLabel("Xóa Hàng Hóa Siêu Thị", SwingConstants.CENTER);
        title.setFont(titleFont);
        title.setForeground(new Color(30, 60, 90));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        leftPanel.add(title);
        leftPanel.add(Box.createVerticalStrut(20));

        txtMaHang = new JTextField(20); txtMaHang.setEditable(false);
        txtTenHang = new JTextField(20); txtTenHang.setEditable(false);
        txtSoLuongTon = new JTextField(20); txtSoLuongTon.setEditable(false);
        txtDonGia = new JTextField(20); txtDonGia.setEditable(false);
        comboLoaiHang = new JComboBox<>();

        leftPanel.add(createFormRow("Mã hàng:", txtMaHang, labelFont));
        leftPanel.add(createFormRow("Tên hàng:", txtTenHang, labelFont));
        leftPanel.add(createFormRow("Số lượng tồn:", txtSoLuongTon, labelFont));
        leftPanel.add(createFormRow("Đơn giá:", txtDonGia, labelFont));
        leftPanel.add(createFormRow("Loại hàng:", comboLoaiHang, labelFont));

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnPanel.setBackground(backgroundColor);
        btnDelete = new JButton("Xác nhận"); btnDelete.setEnabled(false);
        btnClear = new JButton("Làm lại");

        styleButton(btnDelete, new Color(244, 67, 54));
        styleButton(btnClear, new Color(158, 158, 158));
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(btnPanel);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, scrollPane);
        splitPane.setResizeWeight(0.4);
        add(splitPane, BorderLayout.CENTER);

//        table.addMouseListener(new MouseAdapter() {
//            @Override
//            public void mouseClicked(MouseEvent e) {
//                int selectedRow = table.getSelectedRow();
//                if (selectedRow != -1) {
//                    txtMaHang.setText(table.getValueAt(selectedRow, 0).toString());
//                    txtTenHang.setText(table.getValueAt(selectedRow, 1).toString());
//                    txtSoLuongTon.setText(table.getValueAt(selectedRow, 2).toString());
//                    txtDonGia.setText(table.getValueAt(selectedRow, 3).toString());
//                    String loaiHang = table.getValueAt(selectedRow, 4).toString().trim(); // Trim the value
//
//                    comboLoaiHang.setSelectedItem(loaiHang);
//                    btnDelete.setEnabled(true);
//                }
//            }
//        });
//
//        btnClear.addActionListener(e -> clean());
    }

    private JPanel createFormRow(String label, JComponent input, Font font) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBackground(new Color(245, 250, 255));
        JLabel lbl = new JLabel(label);
        lbl.setPreferredSize(new Dimension(100, 25));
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


    @Override
    public void update() {
        this.showGoodsList(model.listRestGoodsDTO);
    }

    // Thêm phương thức làm sạch chuỗi
    private String cleanString(String s) {
        if (s == null) return null;
        // Loại bỏ các ký tự không mong muốn và khoảng trắng thừa
        return s.replaceAll("[^a-zA-Z0-9\\u00C0-\\u1EF9\\s]", "").trim();
    }

//    public Map<String, String> getFormData() {
//        Map<String, String> formData = new HashMap<>();
//        formData.put("maHang", txtMaHang.getText().trim());
//        formData.put("tenHang", txtTenHang.getText().trim());
//        formData.put("soLuongTon", txtSoLuongTon.getText().trim());
//        formData.put("donGia", txtDonGia.getText().trim());
//        CategoryItem selectedCategory = (CategoryItem) comboLoaiHang.getSelectedItem();
//        if (selectedCategory != null) {
//            formData.put("loaiHang", selectedCategory.id);
//            switch (selectedCategory.id) {
//                case "1": // Thực phẩm
//                    formData.put("ngaySX", txtNgaySanXuat.getText().trim());
//                    formData.put("ngayHH", txtNgayHetHan.getText().trim());
//                    formData.put("nhaCC", txtNhaCungCap.getText().trim());
//                    break;
//                case "2": // Điện tử
//                    formData.put("baoHanh", txtBaoHanh.getText().trim());
//                    formData.put("congSuat", txtCongSuat.getText().trim());
//                    break;
//                case "3": // Sành sứ
//                    formData.put("nhaSX", txtNhaSX.getText().trim());
//                    formData.put("ngayNhap", txtNgayNhap.getText().trim());
//                    break;
//            }
//        }
//        return formData;
//    }

    public void clean() {
        txtMaHang.setText("");
        txtTenHang.setText("");
        txtSoLuongTon.setText("");
        txtDonGia.setText("");
        comboLoaiHang.setSelectedIndex(-1);
        btnDelete.setEnabled(false);
    }
    // New method to get only the goods ID
    public String getMaHangToDelete() {
        return txtMaHang.getText().trim();
    }

}