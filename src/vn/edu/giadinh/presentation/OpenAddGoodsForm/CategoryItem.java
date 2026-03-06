package vn.edu.giadinh.presentation.OpenAddGoodsForm;

public class CategoryItem {
    public String id;
    public String name;

    @Override
    public String toString() {
        return name == null ? "" : name;
    }
}
