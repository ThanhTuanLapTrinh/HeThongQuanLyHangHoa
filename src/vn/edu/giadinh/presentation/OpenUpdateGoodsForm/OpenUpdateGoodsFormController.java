package vn.edu.giadinh.presentation.OpenUpdateGoodsForm;

import vn.edu.giadinh.business.GoodsConverter;
import vn.edu.giadinh.business.OpenUpdateGoodsForm.OpenUpdateGoodsFormUseCase;
import vn.edu.giadinh.business.OpenUpdateGoodsForm.UpdateGoodsUseCase;
import vn.edu.giadinh.business.ResGoodsDTO;
import vn.edu.giadinh.presentation.GoodsViewItem;
import vn.edu.giadinh.business.GoodsConverter; // Import the new converter

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OpenUpdateGoodsFormController {
    private final OpenUpdateGoodsFormUseCase updateFormUC;
    private final UpdateGoodsUseCase updateUseCase;
    private final OpenUpdateGoodsFormModel model;
    private final IOpenUpdateGoodsFormView view;

    public OpenUpdateGoodsFormController(OpenUpdateGoodsFormUseCase updateFormUC, OpenUpdateGoodsFormModel model, UpdateGoodsUseCase updateUseCase, IOpenUpdateGoodsFormView view) {
        this.updateFormUC = updateFormUC;
        this.model = model;
        this.updateUseCase = updateUseCase;
        this.view = view;

        // bind model <-> view
        this.view.setModel(model);

        // gắn sự kiện
        this.view.addUpdateListener(e -> onUpdate());
        this.view.addClearListener(e -> view.clearForm());
        this.view.addTableClickListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                onTableClick();
            }
        });
    }

    public void execute(){
        // Controller này chịu trách nhiệm khởi tạo dữ liệu ban đầu
        List<ResGoodsDTO> dtoList = updateFormUC.execute();
        List<GoodsViewItem> presenList = dtoList.stream()
                .map(GoodsConverter::toGoodsViewItem) // Use converter
                .collect(Collectors.toList());

        model.listRestGoodsDTO =  presenList;
        model.notifySubscribers();
    }

    private void onTableClick() {
        int selectedRow = view.getSelectedRow();
        if (selectedRow != -1) {
            GoodsViewItem item = model.listRestGoodsDTO.get(selectedRow);
            view.showGoodsDetails(item);
        }
    }

    private void onUpdate() {
        Map<String, String> formData = view.getFormData();
        String ma = formData.get("maHang");

        if (ma == null || ma.isEmpty()) {
            view.showMessage("Vui lòng chọn 1 hàng để cập nhật.", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            ResGoodsDTO resDto = GoodsConverter.fromMapToResGoodsDTO(formData); // Use converter
            updateUseCase.execute(resDto);

            view.showMessage("Cập nhật thành công.", "Thành công", JOptionPane.INFORMATION_MESSAGE);
            execute(); // Tải lại danh sách sau khi cập nhật

        } catch (NumberFormatException ex) { // Catch NumberFormatException for parsing errors
            view.showMessage(ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) { // Catch NumberFormatException for parsing errors
            view.showMessage(ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}
