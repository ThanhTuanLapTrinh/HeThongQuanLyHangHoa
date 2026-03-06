package vn.edu.giadinh.presentation.OpenAddGoodsForm;

import java.awt.event.ActionListener;
import java.util.Map;

public interface IOpenAddGoodsFormView {
    /**
     * Hiển thị một thông báo cho người dùng.
     * @param message Nội dung của thông báo.
     * @param title Tiêu đề của cửa sổ thông báo.
     * @param messageType Kiểu của thông báo (ví dụ: JOptionPane.ERROR_MESSAGE).
     */
    void showMessage(String message, String title, int messageType);

    /**
     * Xóa trắng tất cả các trường nhập liệu trên form.
     */
    void clearForm();

    /**
     * Lấy toàn bộ dữ liệu từ form dưới dạng một Map.
     * @return Một Map chứa các cặp khóa-giá trị của dữ liệu form.
     */
    Map<String, String> getFormData();

    /**
     * Đăng ký một ActionListener cho nút "Thêm".
     * @param listener ActionListener sẽ xử lý sự kiện khi nút được nhấn.
     */
    void addAddListener(ActionListener listener);

    /**
     * Đăng ký một ActionListener cho nút "Làm lại" (Clear).
     * @param listener ActionListener sẽ xử lý sự kiện khi nút được nhấn.
     */
    void addClearListener(ActionListener listener);

    void setModel(OpenAddGoodsModel model);
}
