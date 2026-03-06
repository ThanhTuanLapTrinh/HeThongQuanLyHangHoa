package vn.edu.giadinh.presentation.OpenSearchGoodsForm;

import vn.edu.giadinh.presentation.OpenSearchGoodsForm.ExpiringGoodsUseCase;
import vn.edu.giadinh.presentation.OpenSearchGoodsForm.ExpiringGoodsModel;
import vn.edu.giadinh.presentation.GoodsViewItem;
import vn.edu.giadinh.business.GoodsConverter; // Import the new converter

import java.util.List;
import java.util.stream.Collectors;

public class ExpiringGoodsController {
    private final ExpiringGoodsUseCase useCase;
    private final ExpiringGoodsModel model;
    private final IExpiringGoodsView view;

    public ExpiringGoodsController(ExpiringGoodsUseCase useCase, ExpiringGoodsModel model, IExpiringGoodsView view) {
        this.useCase = useCase;
        this.model = model;
        this.view = view;
        this.view.setModel(model);
    }

    public void execute() {
        List<GoodsViewItem> expiringGoods = useCase.execute().stream()
                .map(GoodsConverter::toGoodsViewItem) // Use converter
                .collect(Collectors.toList());

        model.expiringGoodsList = expiringGoods;

        model.notifySubscribers();
    }
}
    