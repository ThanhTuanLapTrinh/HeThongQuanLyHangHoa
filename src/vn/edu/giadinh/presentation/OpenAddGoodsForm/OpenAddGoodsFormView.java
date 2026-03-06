package vn.edu.giadinh.presentation.OpenAddGoodsForm;

import vn.edu.giadinh.business.ResGoodsDTO;
import vn.edu.giadinh.presentation.Subscriber;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class OpenAddGoodsFormView extends JPanel implements Subscriber, IOpenAddGoodsFormView{
    private JTextField txtMaHang, txtTenHang, txtSoLuongTon, txtDonGia,
            txtNgaySX, txtNgayHH, txtNhaCC, txtBaoHanh, txtCongSuat, txtNhaSX, txtNgayNhap;
    private JButton btnSave, btnClear;
    private JComboBox<CategoryItem> comboLoaiHang;
    private OpenAddGoodsModel model;
    private JPanel dynamicPanel;
    private JPanel pnlFood, pnlElectronic, pnlCeramic;

    public OpenAddGoodsFormView() {
        initComponent();
    }

    public void initComponent() {
        setLayout(new BorderLayout());

        Color backgroundColor = new Color(245, 250, 255);
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 14);
        Font titleFont = new Font("Segoe UI", Font.BOLD, 20);

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        leftPanel.setBackground(backgroundColor);

        JLabel title = new JLabel("Thêm Hàng Hóa Siêu Thị", SwingConstants.CENTER);
        title.setFont(titleFont);
        title.setForeground(new Color(30, 60, 90));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        leftPanel.add(title);
        leftPanel.add(Box.createVerticalStrut(20));

        txtMaHang = new JTextField(20);
        txtTenHang = new JTextField(20);
        txtSoLuongTon = new JTextField(20);
        txtDonGia = new JTextField(20);
        comboLoaiHang = new JComboBox<>();

        leftPanel.add(createFormRow("Mã hàng:", txtMaHang, labelFont));
        leftPanel.add(createFormRow("Tên hàng:", txtTenHang, labelFont));
        leftPanel.add(createFormRow("Số lượng tồn:", txtSoLuongTon, labelFont));
        leftPanel.add(createFormRow("Đơn giá:", txtDonGia, labelFont));
        leftPanel.add(createFormRow("Loại hàng:", comboLoaiHang, labelFont));

        dynamicPanel = new JPanel(new CardLayout());
        dynamicPanel.setBackground(backgroundColor);

        // Food panel
        pnlFood = new JPanel();
        pnlFood.setLayout(new BoxLayout(pnlFood, BoxLayout.Y_AXIS));
        pnlFood.setBackground(backgroundColor);
        pnlFood.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        txtNgaySX = new JTextField();
        txtNgayHH = new JTextField();
        txtNhaCC = new JTextField();
        styleTextField(txtNgaySX);
        styleTextField(txtNgayHH);
        styleTextField(txtNhaCC);

        pnlFood.add(createFormRow("Ngày sản xuất:", txtNgaySX, labelFont));
        pnlFood.add(createFormRow("Ngày hết hạn:", txtNgayHH, labelFont));
        pnlFood.add(createFormRow("Nhà cung cấp:", txtNhaCC, labelFont));

        dynamicPanel.add(pnlFood, "1");

        // Electronic panel
        pnlElectronic = new JPanel();
        pnlElectronic.setLayout(new BoxLayout(pnlElectronic, BoxLayout.Y_AXIS));
        pnlElectronic.setBackground(backgroundColor);
        pnlElectronic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        txtBaoHanh = new JTextField();
        txtCongSuat = new JTextField();
        styleTextField(txtBaoHanh);
        styleTextField(txtCongSuat);

        pnlElectronic.add(createFormRow("Bảo hành:", txtBaoHanh, labelFont));
        pnlElectronic.add(createFormRow("Công suất:", txtCongSuat, labelFont));

        dynamicPanel.add(pnlElectronic, "2");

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
        pnlCeramic.add(createFormRow("Ngày nhập:", txtNgayNhap, labelFont));

        dynamicPanel.add(pnlCeramic, "3");

        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(dynamicPanel);

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnPanel.setBackground(backgroundColor);
        btnSave = new JButton("Lưu");
        btnClear = new JButton("Làm lại");

        styleButton(btnSave, new Color(76, 175, 80));
        styleButton(btnClear, new Color(158, 158, 158));

        btnPanel.add(btnSave);
        btnPanel.add(btnClear);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(btnPanel);

        add(leftPanel, BorderLayout.CENTER);

        // Combo box event show card panel
        comboLoaiHang.addActionListener(e -> {
            CategoryItem selectedCategory = (CategoryItem) comboLoaiHang.getSelectedItem();
            if (selectedCategory != null) {
                CardLayout cl = (CardLayout) (dynamicPanel.getLayout());
                switch (selectedCategory.id) {
                    case "1":
                        cl.show(dynamicPanel, "1");
                        break;
                    case "2":
                        cl.show(dynamicPanel, "2");
                        break;
                    case "3":
                        cl.show(dynamicPanel, "3");
                        break;
                    default:
                        dynamicPanel.removeAll();
                        dynamicPanel.revalidate();
                        dynamicPanel.repaint();
                        break;
                }
            }
        });

        btnClear.addActionListener(e -> clean());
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

    private void styleTextField(JTextField textField) {
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textField.setPreferredSize(new Dimension(180, 28));
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
    }

    @Override
    public void showMessage(String message, String title, int messageType) {

    }

    @Override
    public void clearForm() {

    }

    // New method to get raw form data as a Map
    public Map<String, String> getFormData() {
        Map<String, String> formData = new HashMap<>();
        formData.put("maHang", txtMaHang.getText().trim());
        formData.put("tenHang", txtTenHang.getText().trim());
        formData.put("soLuongTon", txtSoLuongTon.getText().trim());
        formData.put("donGia", txtDonGia.getText().trim());
        CategoryItem selectedCategory = (CategoryItem) comboLoaiHang.getSelectedItem();
        if (selectedCategory != null) {
            formData.put("loaiHang", selectedCategory.id);
            switch (selectedCategory.id) {
                case "1": // Thực phẩm
                    formData.put("ngaySX", txtNgaySX.getText().trim());
                    formData.put("ngayHH", txtNgayHH.getText().trim());
                    formData.put("nhaCC", txtNhaCC.getText().trim());
                    break;
                case "2": // Điện tử
                    formData.put("baoHanh", txtBaoHanh.getText().trim());
                    formData.put("congSuat", txtCongSuat.getText().trim());
                    break;
                case "3": // Sành sứ
                    formData.put("nhaSX", txtNhaSX.getText().trim());
                    formData.put("ngayNhap", txtNgayNhap.getText().trim());
                    break;
            }
        }
        return formData;
    }

    @Override
    public void addAddListener(ActionListener listener) {
        btnSave.addActionListener(listener);
    }

    @Override
    public void addClearListener(ActionListener listener) {
        clean();
    }

    @Override
    public void setModel(OpenAddGoodsModel model) {
        this.model = model;
        model.registerSubscriber(this);
    }

    // Làm sạch các trường nhập liệu
    private void clean() {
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
        comboLoaiHang.setSelectedIndex(-1);
    }

    // Cập nhật giao diện khi model thay đổi
    @Override
    public void update() {
        // Cập nhật danh sách loại hàng hóa
        comboLoaiHang.removeAllItems();
        if (model.categoryItems != null) {
            for (CategoryItem item : model.categoryItems) {
                comboLoaiHang.addItem(item);
            }
        }
        // Nếu cần, có thể làm thêm cập nhật dựa trên model.getResGoodsDTO()
        // Ví dụ reset form hoặc hiển thị thông tin vừa lưu
    }

}
