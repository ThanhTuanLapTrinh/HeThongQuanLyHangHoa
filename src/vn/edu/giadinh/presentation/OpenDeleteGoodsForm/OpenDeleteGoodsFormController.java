package vn.edu.giadinh.presentation.OpenDeleteGoodsForm;

import vn.edu.giadinh.business.OpenDeleteGoodsForm.DeleteGoodsUseCase;
import vn.edu.giadinh.business.OpenDeleteGoodsForm.OpenDeleteGoodsFormUseCase;
import vn.edu.giadinh.business.ResGoodsDTO;
import vn.edu.giadinh.presentation.GoodsViewItem;
import vn.edu.giadinh.business.GoodsConverter; // Import the new converter

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.stream.Collectors;

public class OpenDeleteGoodsFormController {
    private final OpenDeleteGoodsFormUseCase openFormUC;
    private final DeleteGoodsUseCase deleteUC;
    private final OpenDeleteGoodsModel model;
    private final IOpenDeleteGoodsFormView view;

    public OpenDeleteGoodsFormController(OpenDeleteGoodsFormUseCase openFormUC, OpenDeleteGoodsModel model, DeleteGoodsUseCase deleteUC, IOpenDeleteGoodsFormView view) {
        this.openFormUC = openFormUC;
        this.deleteUC = deleteUC;
        this.model = model;
        this.view = view;

        this.view.setModel(model);
        this.view.addDeleteListener(e -> onDelete());
        this.view.addClearListener(e -> view.clearForm());
        this.view.addTableClickListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                onTableClick();
            }
        });
    }

    public void execute() {
        // Lấy danh sách hàng hóa và cập nhật Model
        List<ResGoodsDTO> dtoList = openFormUC.execute();
        model.listRestGoodsDTO = dtoList.stream()
                .map(GoodsConverter::toGoodsViewItem) // Use converter
                .collect(Collectors.toList());
        model.notifySubscribers();
    }

    private void onTableClick() {
        int selectedRow = view.getSelectedRow();
        if (selectedRow != -1) {
            GoodsViewItem item = model.listRestGoodsDTO.get(selectedRow);
            view.showGoodsDetails(item);
        }
    }

    private void onDelete() {
        String maHang = view.getMaHangToDelete();
        if (maHang.isEmpty()) {
            view.showMessage("Vui lòng chọn một hàng để xóa.", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(null, "Bạn có chắc chắn muốn xóa hàng này không?", "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                deleteUC.execute(maHang);
                view.showMessage("Xóa hàng hóa thành công.", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                execute(); // Tải lại danh sách sau khi xóa

            } catch (IllegalArgumentException | IllegalStateException ex) { // Catch IllegalStateException for stock check
                view.showMessage(ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
