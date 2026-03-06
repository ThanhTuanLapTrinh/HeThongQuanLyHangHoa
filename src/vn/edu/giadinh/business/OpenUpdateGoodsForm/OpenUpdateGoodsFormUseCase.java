package vn.edu.giadinh.business.OpenUpdateGoodsForm;

import vn.edu.giadinh.business.Entity.Goods;
import vn.edu.giadinh.business.ResGoodsDTO;
import vn.edu.giadinh.persistence.GoodsDTO;
import vn.edu.giadinh.persistence.OpenUpdateGoodsForm.OpenUpdateGoodsGateway;
import vn.edu.giadinh.business.GoodsConverter;

import java.util.ArrayList;
import java.util.List;

public class OpenUpdateGoodsFormUseCase {
    private final OpenUpdateGoodsGateway openUpdateGoodsGateway;
    public OpenUpdateGoodsFormUseCase(OpenUpdateGoodsGateway openUpdateGoodsGateway) {
        this.openUpdateGoodsGateway = openUpdateGoodsGateway;
    }
    public List<ResGoodsDTO> execute() {
        List<GoodsDTO> listGoodsDTO = openUpdateGoodsGateway.listGateway();
        // Convert GoodsDTO => Goods
        List<Goods> listGoods = GoodsConverter.convertToGoodsList(listGoodsDTO);
        // Convert Goods => ResGoodsDTO
        return convertToResGoodsDTO(listGoods);
    }
    private List<Goods> convertToBusiness(List<GoodsDTO> listGoodsDTO) {
        List<Goods> list = new ArrayList<>();
        for (GoodsDTO dto : listGoodsDTO) {
            Goods goods = GoodsConverter.toGoodsFromDTO(dto); // Sử dụng GoodsConverter
            list.add(goods);
        }
        return list;
    }
    private List<ResGoodsDTO> convertToResGoodsDTO(List<Goods> listGoods) {
        List<ResGoodsDTO> list = new ArrayList<>();
        for (Goods goods : listGoods) {
            ResGoodsDTO res = GoodsConverter.toResGoodsDTO(goods); // Sử dụng GoodsConverter
            list.add(res);
        }
        return list;
    }
}
