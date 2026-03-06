package vn.edu.giadinh.business.OpenUpdateGoodsForm;

import vn.edu.giadinh.business.*;
import vn.edu.giadinh.business.Entity.Goods;
import vn.edu.giadinh.persistence.GoodsDTO;
import vn.edu.giadinh.persistence.OpenUpdateGoodsForm.UpdateGoodsGateway;
import vn.edu.giadinh.business.GoodsConverter; // Import the new converter

public class UpdateGoodsUseCase {
    private final UpdateGoodsGateway updateGoodsGateway;

    public UpdateGoodsUseCase(UpdateGoodsGateway updateGoodsGateway) {
        this.updateGoodsGateway = updateGoodsGateway;
    }

    public void execute(ResGoodsDTO resdto) {
        // Bước 1: Validate dữ liệu đầu vào.
        validateInput(resdto);
        // Bước 2: Kiểm tra logic nghiệp vụ: hàng hóa có tồn tại không.
        if (!updateGoodsGateway.exists(resdto.getMaHang())) {
            throw new IllegalArgumentException("Mã hàng không tồn tại để cập nhật.");
        }
        // Bước 3: Chuyển đổi sang đối tượng business và sau đó là DTO persistence.
        Goods goods = GoodsConverter.toGoods(resdto); // Sử dụng GoodsService
        if (goods == null) {
            throw new IllegalArgumentException("Loại hàng không hợp lệ.");
        }
        GoodsDTO goodsDTO = GoodsConverter.toGoodsDTO(goods); // Sử dụng GoodsService
        // Bước 4: Cập nhật thông tin qua Gateway.
        updateGoodsGateway.update(goodsDTO);
    }

    private void validateInput(ResGoodsDTO dto) {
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

        // Thêm các validate riêng cho từng loại hàng tương tự như AddGoodsUseCase.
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
