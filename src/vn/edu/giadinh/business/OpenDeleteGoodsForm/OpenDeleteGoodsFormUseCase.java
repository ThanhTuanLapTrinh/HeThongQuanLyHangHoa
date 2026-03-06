package vn.edu.giadinh.business.OpenDeleteGoodsForm;

import vn.edu.giadinh.business.Entity.Goods;
import vn.edu.giadinh.business.ResGoodsDTO;
import vn.edu.giadinh.persistence.GoodsDTO;
import vn.edu.giadinh.persistence.OpenDeleteGoodsForm.OpenDeleteGoodsGateway;
import vn.edu.giadinh.business.GoodsConverter; // Import the new converter

import java.util.ArrayList;
import java.util.List;

public class OpenDeleteGoodsFormUseCase {
    private final OpenDeleteGoodsGateway gateway;

    public OpenDeleteGoodsFormUseCase(OpenDeleteGoodsGateway gateway) {
        this.gateway = gateway;
    }

    public List<ResGoodsDTO> execute(){
        List<GoodsDTO> listGoodsDTO = null;
        List<Goods> listGoods = null;
        listGoodsDTO = gateway.getAllGoods();

        // Convert GoodsDTO => Goods
        listGoods = convertToBusiness(listGoodsDTO);

        // Convert Goods => ResGoodsDTO
        return convertToResGoodsDTO(listGoods);
    }

    private List<Goods> convertToBusiness(List<GoodsDTO> listGoodsDTO){
        List<Goods> list = new ArrayList<>();
        for(GoodsDTO dto : listGoodsDTO){
            Goods goods = GoodsConverter.toGoodsFromDTO(dto); // Use converter
            list.add(goods);
        }
        return list;
    }

    private List<ResGoodsDTO> convertToResGoodsDTO(List<Goods> listGoods){
        List<ResGoodsDTO> list = new ArrayList<>();
        for(Goods goods : listGoods){
            ResGoodsDTO res = GoodsConverter.toResGoodsDTO(goods); // Use converter
            list.add(res);
        }
        return list;
    }
}
