package vn.edu.giadinh.business;

import vn.edu.giadinh.business.OpenAddGoodsForm.Category;
import vn.edu.giadinh.business.OpenAddGoodsForm.ResCategoryDTO;
import vn.edu.giadinh.persistence.OpenAddGoodsForm.CategoryDTO;

import java.util.ArrayList;
import java.util.List;

public class CategoryConvert {
    // Chuyển đối từ Entity sang CategoryDTO
    public static Category toCategory(CategoryDTO dto) {
        return new Category(dto.getId(), dto.getName(), null);
    }

    public static ResCategoryDTO toResCategoryDTO(Category category) {
        ResCategoryDTO resDTO = new ResCategoryDTO();
        resDTO.setId(category.getId());
        resDTO.setName(category.getName());
        return resDTO;
    }
    // Chuyển đối từ list DTO sang list Entity
    public static List<Category> toCategoryList(List<CategoryDTO> dtos) {
        List<Category> categories = new ArrayList<>();
        for (CategoryDTO dto : dtos) {
            categories.add(toCategory(dto));
        }
        return categories;
    }
    public static List<ResCategoryDTO> toResCategoryDTOList(List<Category> categories) {
        List<ResCategoryDTO> resDTOs = new ArrayList<>();
        for (Category category : categories) {
            resDTOs.add(toResCategoryDTO(category));
        }
        return resDTOs;
    }
}
