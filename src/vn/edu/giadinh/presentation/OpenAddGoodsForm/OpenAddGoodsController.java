package vn.edu.giadinh.presentation.OpenAddGoodsForm;

import vn.edu.giadinh.business.OpenAddGoodsForm.AddGoodsUseCase;
import vn.edu.giadinh.business.OpenAddGoodsForm.OpenAddGoodsUseCase;
import vn.edu.giadinh.business.OpenAddGoodsForm.ResCategoryDTO;
import vn.edu.giadinh.business.ResGoodsDTO;
import vn.edu.giadinh.business.GoodsConverter; // Import the new converter

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class OpenAddGoodsController {
    private OpenAddGoodsModel model;
    private OpenAddGoodsUseCase uc;
    private IOpenAddGoodsFormView view;
    private AddGoodsUseCase addUseCase;

    public OpenAddGoodsController(OpenAddGoodsModel model, IOpenAddGoodsFormView view, OpenAddGoodsUseCase uc, AddGoodsUseCase addUseCase) {
        this.model = model;
        this.uc = uc;
        this.view = view;
        this.addUseCase = addUseCase;

        this.view.setModel(model);
        this.view.addAddListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                onSave();
            }
        });
        // The clear listener is already handled in the view, but if you want controller to handle it:
        // this.view.addClearListener(e -> view.clean());
    }

    private void onSave() {
        try {
            Map<String, String> formData = view.getFormData();
            ResGoodsDTO goods = GoodsConverter.fromMapToResGoodsDTO(formData); // Use converter

            // Gọi use case để lưu
            addUseCase.execute(goods);

            // Cập nhật model để view tự động update (nếu cần hiển thị lại dữ liệu vừa thêm)
            // model.setResGoodsDTO(goods); // This might not be necessary for "add" form

            view.showMessage("Lưu hàng thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
             // Clear form after successful save

        } catch (NumberFormatException ex) {
            view.showMessage("Số lượng tồn và đơn giá phải là số!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
           view.showMessage("Lỗi: "+ex.getMessage(),"Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void loadData(){
        try{
            //lấy dữ liệu danh sách loại hàng hóa
            List<ResCategoryDTO> resList =  uc.execute();
            model.categoryItems = convertToPresenter(resList);
            model.notifySubscribers();
        }catch(Exception ex){
            System.err.println("Lỗi khi tải dữ liệu: " + ex.getMessage());
        }
    }

    private List<CategoryItem> convertToPresenter(List<ResCategoryDTO> resList){
        List<CategoryItem> catetoryPresenters = new ArrayList<CategoryItem>();
        for (ResCategoryDTO resCategoryDTO : resList) {
            CategoryItem item = new CategoryItem();
            item.id = resCategoryDTO.getId();
            item.name = resCategoryDTO.getName();

            catetoryPresenters.add(item);
        }
        return catetoryPresenters;
    }
}
