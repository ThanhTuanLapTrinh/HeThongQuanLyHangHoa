package vn.edu.giadinh.presentation.OpenUpdateGoodsForm;

import vn.edu.giadinh.presentation.GoodsViewItem;
import vn.edu.giadinh.presentation.OpenAddGoodsForm.CategoryItem;
import vn.edu.giadinh.presentation.Subscriber;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.util.*;
import java.util.List;

public class OpenUpdateGoodsFormView extends JPanel implements Subscriber, IOpenUpdateGoodsFormView {
    private JTextField txtMaHang, txtTenHang, txtSoLuongTon, txtDonGia,
            txtNgaySX, txtNgayHH, txtNhaCC, txtBaoHanh, txtCongSuat, txtNhaSX, txtNgayNhap;
    private JButton btnUpdate, btnClear;
    private JComboBox<String> comboLoaiHang;
    private JTable table;
    private DefaultTableModel tableModel;
    private OpenUpdateGoodsFormModel model;
    private JPanel dynamicPanel;
    private JPanel pnlFood, pnlElectronic, pnlCeramic;

    @Override
    public Map<String, String> getFormData() {
        Map<String, String> formData = new HashMap<>();
        formData.put("maHang", txtMaHang.getText().trim());
        formData.put("tenHang", txtTenHang.getText().trim());
        formData.put("soLuongTon", txtSoLuongTon.getText().trim());
        formData.put("donGia", txtDonGia.getText().trim());
        String selectedCategoryName = (String) comboLoaiHang.getSelectedItem();
        if (selectedCategoryName != null) {
            // Convert category name back to ID for the UseCase if needed, or pass name directly
            // For simplicity, we'll pass the name and let the converter handle it.
            // If the UseCase expects ID (1,2,3), you'd need a mapping here.
            // For now, let's assume the converter can map names to IDs or the UseCase can handle names.
            // Based on GoodsResDTOFactory, it expects "1", "2", "3". So we need to map.
            String categoryId = "";
            switch (selectedCategoryName) {
                case "Thực phẩm": categoryId = "1"; break;
                case "Điện tử": categoryId = "2"; break;
                case "Sành sứ": categoryId = "3"; break;
            }
            formData.put("loaiHang", categoryId);
            switch (selectedCategoryName) {
                case "Thực phẩm":
                    formData.put("ngaySX", txtNgaySX.getText().trim());
                    formData.put("ngayHH", txtNgayHH.getText().trim());
                    formData.put("nhaCC", txtNhaCC.getText().trim());
                    break;
                case "Điện tử":
                    formData.put("baoHanh", txtBaoHanh.getText().trim());
                    formData.put("congSuat", txtCongSuat.getText().trim());
                    break;
                case "Sành sứ":
                    formData.put("nhaSX", txtNhaSX.getText().trim());
                    formData.put("ngayNhap", txtNgayNhap.getText().trim());
                    break;
            }
        }
        return formData;
    }

    @Override
    public void addUpdateListener(ActionListener listener) {
        btnUpdate.addActionListener(listener);
    }

    @Override
    public void setModel(OpenUpdateGoodsFormModel model) {
        this.model = model;
        model.registerSubscriber(this);
    }


    public OpenUpdateGoodsFormView() {
        // ... (Phần khởi tạo giao diện giữ nguyên) ...
        // Tất cả các thành phần UI, layout, styling đều nằm ở đây.
        // Các listeners cho bảng và nút phải được đăng ký từ Controller.
        setLayout(new BorderLayout());
        Color backgroundColor = new Color(245, 250, 255);
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 14);
        Font titleFont = new Font("Segoe UI", Font.BOLD, 20);
        String[] columns = {"ID", "Tên hàng", "Số lượng tồn", "Đơn giá", "Loại hàng", "VAT",
                "Ngày SX", "Ngày HH", "Nhà CC", "Bảo hành", "Công suất", "Nhà SX", "Ngày nhập kho"};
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
        leftPanel.setBackground(new Color(233,233,233));
        JLabel title = new JLabel("Cập Nhật Hàng Hóa Siêu Thị", SwingConstants.CENTER);
        title.setFont(titleFont);
        title.setForeground(new Color(30, 60, 90));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        leftPanel.add(title);
        leftPanel.add(Box.createVerticalStrut(20));
        txtMaHang = new JTextField(20); txtMaHang.setEditable(false);
        txtTenHang = new JTextField(20);
        txtSoLuongTon = new JTextField(20);
        txtDonGia = new JTextField(20);
        comboLoaiHang = new JComboBox<>();
        // Khởi tạo pnlFood
        pnlFood = new JPanel();
        pnlFood.setLayout(new BoxLayout(pnlFood, BoxLayout.Y_AXIS));
        pnlFood.setBackground(new Color(245, 250, 255)); // Hoặc màu nền bạn muốn
        // Thêm các trường nhập liệu cho thực phẩm
        txtNgaySX = new JTextField(20);
        txtNgayHH = new JTextField(20);
        txtNhaCC = new JTextField(20);
        styleTextField(txtNgaySX);
        styleTextField(txtNgayHH);
        styleTextField(txtNhaCC);
        // Thêm các trường vào pnlFood
        pnlFood.add(createFormRow("Ngày sản xuất:", txtNgaySX, labelFont));
        pnlFood.add(createFormRow("Ngày hết hạn:", txtNgayHH, labelFont));
        pnlFood.add(createFormRow("Nhà cung cấp:", txtNhaCC, labelFont));

        // Khởi tạo pnlElectronic
        pnlElectronic = new JPanel();
        pnlElectronic.setLayout(new BoxLayout(pnlElectronic, BoxLayout.Y_AXIS));
        pnlElectronic.setBackground(new Color(245, 250, 255)); // Hoặc màu nền bạn muốn
        txtBaoHanh = new JTextField(20);
        txtCongSuat = new JTextField(20);
        styleTextField(txtBaoHanh);
        styleTextField(txtCongSuat);
        leftPanel.add(createFormRow("Mã hàng:", txtMaHang, labelFont));
        leftPanel.add(createFormRow("Tên hàng:", txtTenHang, labelFont));
        pnlElectronic.add(createFormRow("Bảo hành:", txtBaoHanh, labelFont));
        pnlElectronic.add(createFormRow("Công suất:", txtCongSuat, labelFont));

        // Ceramic panel
        pnlCeramic = new JPanel();
        pnlCeramic.setLayout(new BoxLayout(pnlCeramic, BoxLayout.Y_AXIS));
        pnlCeramic.setBackground(backgroundColor);
        pnlCeramic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        txtNhaSX = new JTextField();
        txtNgayNhap = new JTextField();
        styleTextField(txtNhaSX);
        styleTextField(txtNgayNhap);
        pnlCeramic.add(createFormRow("Nhà sản xuất:", txtNhaSX, labelFont));
        pnlCeramic.add(createFormRow("Ngày nhập (dd/MM/yyyy):", txtNgayNhap, labelFont));

        // Thêm các panel vào dynamicPanel
        dynamicPanel = new JPanel(new CardLayout());
        dynamicPanel.add(pnlFood, "Thực phẩm");
        dynamicPanel.add(pnlElectronic, "Điện tử");
        dynamicPanel.add(pnlCeramic, "Sành sứ");

        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(dynamicPanel);
        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnPanel.setBackground(backgroundColor);
        btnUpdate = new JButton("Cập nhật"); btnUpdate.setEnabled(false);
        btnClear = new JButton("Làm lại");
        styleButton(btnUpdate, new Color(255, 77, 0));
        styleButton(btnClear, new Color(158, 158, 158));
        btnPanel.add(btnUpdate);
        btnPanel.add(btnClear);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(btnPanel);
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, scrollPane);
        splitPane.setResizeWeight(0.4);
        add(splitPane, BorderLayout.CENTER);
        // Combo box event show card panel
        comboLoaiHang.addActionListener(e -> {
            String selectedCategoryName = (String) comboLoaiHang.getSelectedItem();
            if (selectedCategoryName != null) {
                CardLayout cl = (CardLayout) (dynamicPanel.getLayout());
                cl.show(dynamicPanel, selectedCategoryName);
            }
        });
    }

    private JPanel createFormRow(String label, JComponent input, Font font) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBackground(new Color(245, 250, 255));
        JLabel lbl = new JLabel(label);
        lbl.setPreferredSize(new Dimension(180, 25));
        lbl.setFont(font);

        if (input != null) {
            input.setPreferredSize(new Dimension(200, 25));
        } else {
            // Xử lý trường hợp input là null
            System.out.println("Input is null for label: " + label);
            input = new JTextField(); // Hoặc khởi tạo một đối tượng mặc định khác
            input.setPreferredSize(new Dimension(200, 25));
        }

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

    // Các phương thức giao diện để Controller gọi
    @Override
    public void update() {
        this.showGoodsList(model.listRestGoodsDTO);
    }

    @Override
    public void showGoodsList(List<GoodsViewItem> goods) {
        tableModel.setRowCount(0);
        if (goods == null) return;
        Set<String> uniqueLoaiHang = new HashSet<>();
        for (GoodsViewItem item : goods) {
            Object[] row = {item.maHang, item.tenHang, item.soLuongTon, item.donGia, item.loaiHang, item.vat,
                    item.ngaySX, item.ngayHH, item.nhaCC, item.baoHanh, item.congSuat, item.nhaSX, item.ngayNhapKho};
            tableModel.addRow(row);
            uniqueLoaiHang.add(item.loaiHang);
        }
        comboLoaiHang.removeAllItems();
        for (String loai : uniqueLoaiHang) {
            if (loai != null && !loai.isEmpty()) {
                comboLoaiHang.addItem(loai);
            }
        }
        clearForm(); // Clear form after updating list
    }

    @Override
    public void showGoodsDetails(GoodsViewItem item) {
        txtMaHang.setText(item.maHang);
        txtTenHang.setText(item.tenHang);
        txtSoLuongTon.setText(item.soLuongTon);
        txtDonGia.setText(item.donGia);
        comboLoaiHang.setSelectedItem(item.loaiHang); // Set selected item by name
        // Fill specific fields based on category
        String selectedCategoryName = item.loaiHang;
        if ("Thực phẩm".equals(selectedCategoryName)) {
            txtNgaySX.setText(item.ngaySX);
            txtNgayHH.setText(item.ngayHH);
            txtNhaCC.setText(item.nhaCC);
        } else if ("Điện tử".equals(selectedCategoryName)) {
            txtBaoHanh.setText(item.baoHanh);
            txtCongSuat.setText(item.congSuat);
        } else if ("Sành sứ".equals(selectedCategoryName)) {
            txtNhaSX.setText(item.nhaSX);
            txtNgayNhap.setText(item.ngayNhapKho);
        }
        btnUpdate.setEnabled(true);
    }

    @Override
    public void clearForm() {
        // ... (logic xóa trắng form) ...
        txtMaHang.setText("");
        txtTenHang.setText("");
        txtSoLuongTon.setText("");
        txtDonGia.setText("");
        txtNgaySX.setText("");
        txtNgayHH.setText("");
        txtNhaCC.setText("");
        txtBaoHanh.setText("");
        txtCongSuat.setText("");
        txtNgayNhap.setText("");
        txtNhaSX.setText("");
        if (comboLoaiHang.getItemCount() > 0) {
            comboLoaiHang.setSelectedIndex(0); // Reset to first item or a default "select" item
        }
        btnUpdate.setEnabled(false);
    }


    @Override
    public void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }

    @Override
    public void addClearListener(ActionListener listener) {
        btnClear.addActionListener(listener);
    }

    @Override
    public void addTableClickListener(MouseAdapter listener) {
        table.addMouseListener(listener);
    }

    public int getSelectedRow() {
        return table.getSelectedRow();
    }
}