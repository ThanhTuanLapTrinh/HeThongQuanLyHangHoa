package vn.edu.giadinh.presentation.OpenTotalQuantityByGoodsForm;

import java.util.Map;

public class TotalQuantityByGoodsTypesController {
    private final TotalQuantityUseCase useCase;
    private final TotalQuantityByGoodsTypesModel model;
    private final ITotalQuantityByGoodsTypesView view;

    public TotalQuantityByGoodsTypesController(TotalQuantityUseCase useCase, TotalQuantityByGoodsTypesModel model, ITotalQuantityByGoodsTypesView view) {
        this.useCase = useCase;
        this.model = model;
        this.view = view;
    }

    public void execute() {
        Map<String, Integer> quantities = useCase.execute();
        model.setQuantities(quantities);
        model.notifySubscribers();
    }
}
