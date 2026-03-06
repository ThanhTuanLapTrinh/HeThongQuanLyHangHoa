package vn.edu.giadinh.business.OpenAddGoodsForm;

import vn.edu.giadinh.business.*;
import vn.edu.giadinh.business.Entity.Goods;
import vn.edu.giadinh.business.GoodsConverter;
import vn.edu.giadinh.persistence.GoodsDTO;
import vn.edu.giadinh.persistence.OpenAddGoodsForm.AddGoodsGateway;


public class AddGoodsUseCase {
    private final AddGoodsGateway addGoodsGateway;

    public AddGoodsUseCase(AddGoodsGateway addGoodsGateway) {
        this.addGoodsGateway = addGoodsGateway;
    }

    public void execute (ResGoodsDTO Resdto) {
        // --- BƯỚC 1: VALIDATE DỮ LIỆU ĐẦU VÀO ---
        validateInput(Resdto);

        // --- BƯỚC 2: CHUYỂN ĐỔI SANG ĐỐI TƯỢNG BUSINESS ---
        Goods goods = GoodsConverter.toGoods(Resdto); // Use converter
        if (goods == null) {
            throw new IllegalArgumentException("Loại hàng không hợp lệ.");
        }

        // --- BƯỚC 3: KIỂM TRA LOGIC NGHIỆP VỤ ---
        if (addGoodsGateway.exists(goods.getMaHang())) {
            throw new IllegalArgumentException("Mã hàng đã tồn tại.");
        }

        // --- BƯỚC 4: CHUYỂN SANG DTO PERSISTENCE VÀ LƯU ---
        GoodsDTO goodsDTO = GoodsConverter.toGoodsDTO(goods); // Use converter
        addGoodsGateway.save(goodsDTO);
    }

    private void validateInput(ResGoodsDTO dto) {
        // Kiểm tra các trường bắt buộc chung
        if (dto.getMaHang() == null || dto.getMaHang().trim().isEmpty()) {
            throw new IllegalArgumentException("Mã hàng không được để trống.");
        }
        if (dto.getTenHang() == null || dto.getTenHang().trim().isEmpty()) {
            throw new IllegalArgumentException("Tên hàng không được để trống.");
        }
        if (dto.getSoLuongTon() < 0) {
            throw new IllegalArgumentException("Số lượng tồn phải lớn hơn hoặc bằng 0.");
        }
        if (dto.getDonGia() <= 0) {
            throw new IllegalArgumentException("Đơn giá phải lớn hơn 0.");
        }

        // Kiểm tra các trường validate riêng cho từng loại hàng
        String loaiHang = dto.getLoaiHang(); // This is the ID (1, 2, 3)
        if ("1".equals(loaiHang)) { // Thực phẩm
            if (dto.getNgaySX() == null || dto.getNgayHH() == null) {
                throw new IllegalArgumentException("Ngày sản xuất và ngày hết hạn không được để trống.");
            }
            if (dto.getNgayHH().isBefore(dto.getNgaySX())) {
                throw new IllegalArgumentException("Ngày hết hạn không được trước ngày sản xuất.");
            }
        } else if ("2".equals(loaiHang)) { // Điện tử
            if (dto.getThoiGianBaoHanh() == null || dto.getThoiGianBaoHanh().trim().isEmpty()) {
                throw new IllegalArgumentException("Thời gian bảo hành không được để trống.");
            }
        } else if ("3".equals(loaiHang)) { // Sành sứ
            if (dto.getNhaSX() == null || dto.getNhaSX().trim().isEmpty()) {
                throw new IllegalArgumentException("Nhà sản xuất không được để trống.");
            }
        }
    }
}
