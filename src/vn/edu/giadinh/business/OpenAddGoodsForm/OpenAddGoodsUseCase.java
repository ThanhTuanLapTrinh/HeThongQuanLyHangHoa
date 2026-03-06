package vn.edu.giadinh.business.OpenAddGoodsForm;

import vn.edu.giadinh.business.CategoryConvert;
import vn.edu.giadinh.persistence.OpenAddGoodsForm.CategoryDTO;
import vn.edu.giadinh.persistence.OpenAddGoodsForm.OpenAddGoodsGateway;

import java.util.ArrayList;
import java.util.List;

public class OpenAddGoodsUseCase {
    private OpenAddGoodsGateway openAddGoodsGateway;

    public OpenAddGoodsUseCase(OpenAddGoodsGateway openAddGoodsGateway) {
        this.openAddGoodsGateway = openAddGoodsGateway;
    }

    public List<ResCategoryDTO> execute(){
        List<CategoryDTO> listDTO = openAddGoodsGateway.getAllListCategories();
        List<Category> listCategory = CategoryConvert.toCategoryList(listDTO); // chuyển đói từ dto sang entity
        List<ResCategoryDTO> listResDTO =  CategoryConvert.toResCategoryDTOList(listCategory); // Sử dụng CategoryService
        return listResDTO;
    }

}
