package vn.edu.giadinh.presentation;

import vn.edu.giadinh.business.OpenAddGoodsForm.AddGoodsUseCase;
import vn.edu.giadinh.business.OpenAddGoodsForm.OpenAddGoodsUseCase;
import vn.edu.giadinh.business.OpenDeleteGoodsForm.DeleteGoodsUseCase;
import vn.edu.giadinh.business.OpenDeleteGoodsForm.OpenDeleteGoodsFormUseCase;
import vn.edu.giadinh.business.OpenUpdateGoodsForm.OpenUpdateGoodsFormUseCase;
import vn.edu.giadinh.business.OpenUpdateGoodsForm.UpdateGoodsUseCase;
import vn.edu.giadinh.persistence.MockExpiringGoodsDAO;
import vn.edu.giadinh.persistence.OpenAddGoodsForm.AddGoodsGateway;
import vn.edu.giadinh.persistence.OpenAddGoodsForm.MockAddGoodsDAO;
import vn.edu.giadinh.persistence.OpenAddGoodsForm.MockOpenAddGoodsDAO;
import vn.edu.giadinh.persistence.OpenAddGoodsForm.OpenAddGoodsGateway;
import vn.edu.giadinh.persistence.OpenDeleteGoodsForm.DeleteGoods.DeleteGoodsGateway;
import vn.edu.giadinh.persistence.OpenDeleteGoodsForm.DeleteGoods.MockDeleteGoodsDAO;
import vn.edu.giadinh.persistence.OpenDeleteGoodsForm.MockOpenDeleteGoodsDAO;
import vn.edu.giadinh.persistence.OpenDeleteGoodsForm.OpenDeleteGoodsGateway;
import vn.edu.giadinh.persistence.OpenUpdateGoodsForm.MockOpenUpdateGoodsDAO;
import vn.edu.giadinh.persistence.OpenUpdateGoodsForm.MockUpdateGoodsDAO;
import vn.edu.giadinh.persistence.OpenUpdateGoodsForm.OpenUpdateGoodsGateway;
import vn.edu.giadinh.persistence.OpenUpdateGoodsForm.UpdateGoodsGateway;
import vn.edu.giadinh.presentation.OpenAddGoodsForm.OpenAddGoodsController;
import vn.edu.giadinh.presentation.OpenAddGoodsForm.OpenAddGoodsFormView;
import vn.edu.giadinh.presentation.OpenAddGoodsForm.OpenAddGoodsModel;
import vn.edu.giadinh.presentation.OpenAllGoodsAnalyticsForm.*;
import vn.edu.giadinh.presentation.OpenDeleteGoodsForm.OpenDeleteGoodsFormController;
import vn.edu.giadinh.presentation.OpenDeleteGoodsForm.OpenDeleteGoodsFormView;
import vn.edu.giadinh.presentation.OpenDeleteGoodsForm.OpenDeleteGoodsModel;
import vn.edu.giadinh.presentation.OpenSearchGoodsForm.*;
import vn.edu.giadinh.presentation.OpenTotalQuantityByGoodsForm.*;
import vn.edu.giadinh.presentation.OpenUpdateGoodsForm.OpenUpdateGoodsFormController;
import vn.edu.giadinh.presentation.OpenUpdateGoodsForm.OpenUpdateGoodsFormModel;
import vn.edu.giadinh.presentation.OpenUpdateGoodsForm.OpenUpdateGoodsFormView;

import javax.swing.*;
import java.awt.*;

public class MainViewUI extends JFrame {
    public MainViewUI() {
        setTitle("Hệ thống quản lý siêu thị");
        setSize(1055, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Icon cho frame (nếu có)
        setIconImage(new ImageIcon("C:\\Users\\PC\\IdeaProjects\\DP_1_K17\\SystemManagementGoods\\src\\asset\\market_store_shop.png").getImage());

        // Tạo tabbedPane
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // Tạo các JPanel cho từng tab
        HomeViewUI homeViewUI = new HomeViewUI();


        // Khởi tạo các thành phần cho tab "Thêm hàng hóa"
        OpenAddGoodsGateway formGateway = new MockOpenAddGoodsDAO();
        AddGoodsGateway addGateway = new MockAddGoodsDAO();
        OpenAddGoodsUseCase formUseCase = new OpenAddGoodsUseCase(formGateway);
        AddGoodsUseCase addUseCase = new AddGoodsUseCase(addGateway);
        OpenAddGoodsModel model = new OpenAddGoodsModel();
        OpenAddGoodsFormView formAddView = new OpenAddGoodsFormView();
        formAddView.setModel(model);

        OpenAddGoodsController controller = new OpenAddGoodsController(model, formAddView, formUseCase, addUseCase);
        controller.loadData();  // Load dữ liệu ngay sau khi tạo


        // Khởi tạo các thành phần cho tab "Xóa hàng hóa"
        OpenDeleteGoodsGateway deleteGateway = new MockOpenDeleteGoodsDAO();
        DeleteGoodsGateway deleteGoodsGateway = new MockDeleteGoodsDAO();
        OpenDeleteGoodsFormUseCase formDeleteUseCase = new OpenDeleteGoodsFormUseCase(deleteGateway);
        DeleteGoodsUseCase deleteGoodsUseCase = new DeleteGoodsUseCase(deleteGoodsGateway);
        OpenDeleteGoodsModel modelDelete = new OpenDeleteGoodsModel();
        OpenDeleteGoodsFormView formDeleteView = new OpenDeleteGoodsFormView();
        formDeleteView.setModel(modelDelete);

        OpenDeleteGoodsFormController controllerDelete = new OpenDeleteGoodsFormController(
                formDeleteUseCase,
                modelDelete,
                deleteGoodsUseCase,
                formDeleteView
        );
        controllerDelete.execute();


        // Khởi tạo các thành phần cho tab "Cập nhật hàng hóa"
        OpenUpdateGoodsFormView formUpdateView = new OpenUpdateGoodsFormView();
        OpenUpdateGoodsGateway updateGoodsFormGateway = new MockOpenUpdateGoodsDAO();
        UpdateGoodsGateway updateGoodsGateway = new MockUpdateGoodsDAO();
        OpenUpdateGoodsFormModel updateGoodsFormModel = new OpenUpdateGoodsFormModel();
        OpenUpdateGoodsFormUseCase updateGoodsFormUseCase = new OpenUpdateGoodsFormUseCase(updateGoodsFormGateway);
        UpdateGoodsUseCase updateGoodsUseCase = new UpdateGoodsUseCase(updateGoodsGateway);
        OpenUpdateGoodsFormController updateGoodsFormController = new OpenUpdateGoodsFormController(
                updateGoodsFormUseCase,
                updateGoodsFormModel,
                updateGoodsUseCase,
                formUpdateView
        );
        updateGoodsFormController.execute();


        // Khởi tạo AllGoodsUseCase
        AllGoodsAnalyticsGateway allGoodsGateway = new MockAllGoodsAnalyticsDAO();
        GetAllGoodsUseCase allGoodsUseCase = new GetAllGoodsUseCase(allGoodsGateway);
        AverageStockUseCase avgStockUseCase = new AverageStockUseCase(allGoodsGateway);
        AllGoodsAndAnalyticsModel analyticsModel = new AllGoodsAndAnalyticsModel();
        AllGoodsAndAnalyticsView analyticsView = new AllGoodsAndAnalyticsView(); // Sử dụng lớp cụ thể
        AllGoodsAndAnalyticsController analyticsController = new AllGoodsAndAnalyticsController(
                allGoodsUseCase,
                avgStockUseCase,
                analyticsModel
        );
        analyticsController.execute(); // Tải dữ liệu ngay sau khi tạo

        // Khởi tạo TotalQuantity
        TotalQuantityGateway quantityGateway = new MockTotalQuantityDAO();
        TotalQuantityByGoodsTypesModel quantityModel = new TotalQuantityByGoodsTypesModel();
        TotalQuantityByGoodsTypesView quantityView = new TotalQuantityByGoodsTypesView();
        TotalQuantityByGoodsTypesController quantityController = new TotalQuantityByGoodsTypesController(
                new TotalQuantityUseCase(quantityGateway),
                quantityModel,
                quantityView
        );
        quantityController.execute();


        // Khởi tạo thành phần cho Tìm kiếm
        ExpiringGoodsGateway expiringGoodsGateway = new MockExpiringGoodsDAO();
        ExpiringGoodsModel expiringGoodsModel = new ExpiringGoodsModel();
        ExpiringGoodsView expiringGoodsView = new ExpiringGoodsView();
        ExpiringGoodsUseCase expiringGoodsUseCase = new ExpiringGoodsUseCase(expiringGoodsGateway);
        ExpiringGoodsController expiringGoodsController = new ExpiringGoodsController(
                expiringGoodsUseCase,
                expiringGoodsModel,
                expiringGoodsView
        );

        expiringGoodsController.execute();

        // Thêm các tab
        tabbedPane.addTab("Trang chủ", homeViewUI);
        tabbedPane.add("Thêm hàng hóa", formAddView);
        tabbedPane.add("Cập nhật hàng hóa", formUpdateView);
        tabbedPane.add("Xóa hàng hóa", formDeleteView);
        // Thêm vào tabbedPane
        tabbedPane.add("Tất cả hàng hóa", analyticsView); // Sử dụng đối tượng cụ thể

        tabbedPane.add("Tìm kiếm hàng hóa",  expiringGoodsView);

        tabbedPane.add("Tổng số lượng", quantityView);


        // Gắn tabbedPane vào frame
        add(tabbedPane);
    }
}
