package vn.edu.giadinh.persistence.OpenAddGoodsForm;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MockOpenAddGoodsDAO implements OpenAddGoodsGateway {
    private Map<Integer,CategoryDTO> category = new HashMap<Integer,CategoryDTO>();
    @Override
    public List<CategoryDTO> getAllListCategories() {
        initData();
        List<CategoryDTO> list = null;
        list = new  ArrayList<>(category.values());
        return list;
    }
    private void initData(){
        category = new HashMap<>();
        category.put(1, new CategoryDTO("1", "Thực phẩm"));
        category.put(2, new CategoryDTO("2", "Điện tử"));
        category.put(3, new CategoryDTO("3", "Sành sứ"));
    }

}
