package vn.edu.giadinh.business;

import vn.edu.giadinh.business.Entity.Goods;
import vn.edu.giadinh.business.Entity.GoodsCeramic;
import vn.edu.giadinh.business.Entity.GoodsElectronic;
import vn.edu.giadinh.business.Entity.GoodsFood;
import vn.edu.giadinh.persistence.GoodsDTO;
import vn.edu.giadinh.presentation.GoodsViewItem;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GoodsConverter {
//    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    // Use the actual category name for business logic
    // Chuyển đổi DTO -> Entity
    public static Goods toGoods(ResGoodsDTO dto) {
        return GoodsFactory.createGoods(
                dto.getMaHang(),
                dto.getTenHang(),
                dto.getSoLuongTon(),
                dto.getDonGia(),
                dto.getLoaiHang(),
                // Các tham số đặc thù theo loại hàng
                dto.getNgaySX(),
                dto.getNgayHH(),
                dto.getNhaCC(),
                dto.getThoiGianBaoHanh(),
                dto.getCongSuat(),
                dto.getNhaSX(),
                dto.getNgayNhapKho()
        );
    }

    // Chuyển đổi Entity -> DTO
    public static ResGoodsDTO toResGoodsDTO(Goods goods) {
        ResGoodsDTO dto = new ResGoodsDTO();

        // Copy các thuộc tính chung
        dto.setMaHang(goods.getMaHang());
        dto.setTenHang(goods.getTenHang());
        dto.setSoLuongTon(goods.getSoLuongTon());
        dto.setDonGia(goods.getDonGia());
        dto.setLoaiHang(goods.getLoaiHang());

        // Xử lý đặc thù theo loại hàng
        if (goods instanceof GoodsFood) {
            GoodsFood food = (GoodsFood)goods;
            dto.setNgaySX(food.getNgaySanXuat());
            dto.setNgayHH(food.getNgayHetHan());
            dto.setNhaCC(food.getNhaCungCap());
        }
        // ... các trường hợp khác

        return dto;
    }


    // Chuyển đổi từ Goods sang GoodsDTO
    public static GoodsDTO toGoodsDTO(Goods goods) {
        GoodsDTO dto = new GoodsDTO();
        dto.setMaHang(goods.getMaHang());
        dto.setTenHang(goods.getTenHang());
        dto.setSoLuongTon(goods.getSoLuongTon());
        dto.setDonGia(goods.getDonGia());
        dto.setLoaiHang(goods.getLoaiHang());
        dto.setVat(goods.calculateVAT()); // Giả sử có phương thức calculateVAT trong Goods
        // Xử lý đặc thù theo loại hàng
        if (goods instanceof GoodsFood) {
            GoodsFood food = (GoodsFood) goods;
            dto.setNgaySX(food.getNgaySanXuat());
            dto.setNgayHH(food.getNgayHetHan());
            dto.setNhaCC(food.getNhaCungCap());
        } else if (goods instanceof GoodsElectronic) {
            GoodsElectronic electronic = (GoodsElectronic) goods;
            dto.setThoiGianBaoHanh(electronic.getThoiGianBaoHanh());
            dto.setCongSuat(electronic.getCongSuat());
        } else if (goods instanceof GoodsCeramic) {
            GoodsCeramic ceramic = (GoodsCeramic) goods;
            dto.setNhaSX(ceramic.getNhaSanXuat());
            dto.setNgayNhapKho(ceramic.getNgayNhapKho());
        }
        return dto;
    }

    // Chuyển đổi từ GoodsDTO sang Goods
    public static Goods toGoodsFromDTO(GoodsDTO dto) {
        return GoodsFactory.createGoods(
                dto.getMaHang(),
                dto.getTenHang(),
                dto.getSoLuongTon(),
                dto.getDonGia(),
                dto.getLoaiHang(),
                dto.getNgaySX(),
                dto.getNgayHH(),
                dto.getNhaCC(),
                dto.getThoiGianBaoHanh(),
                dto.getCongSuat(),
                dto.getNhaSX(),
                dto.getNgayNhapKho()
        );
    }

    // Thêm vào GoodsConverter.java
    public static ResGoodsDTO ResDTOfromGoodsDTO(GoodsDTO dto) {
        ResGoodsDTO res = new ResGoodsDTO();
        res.setMaHang(dto.getMaHang());
        res.setTenHang(dto.getTenHang());
        res.setSoLuongTon(dto.getSoLuongTon());
        res.setDonGia(dto.getDonGia());
        res.setLoaiHang(dto.getLoaiHang());
        res.setVat(dto.getVat());

        // Copy các trường đặc thù
        res.setNgaySX(dto.getNgaySX());
        res.setNgayHH(dto.getNgayHH());
        res.setNhaCC(dto.getNhaCC());
        res.setThoiGianBaoHanh(dto.getThoiGianBaoHanh());
        res.setCongSuat(dto.getCongSuat());
        res.setNhaSX(dto.getNhaSX());
        res.setNgayNhapKho(dto.getNgayNhapKho());

        return res;
    }

    // Chuyển đổi danh sách Goods sang danh sách ResGoodsDTO
    public static List<ResGoodsDTO> toResGoodsDTOList(List<Goods> goodsList) {
        List<ResGoodsDTO> resList = new ArrayList<>();
        for (Goods goods : goodsList) {
            resList.add(toResGoodsDTO(goods)); // Sử dụng phương thức đã có
        }
        return resList;
    }

    // Chuyển đổi từ ResDTO sang Entity
    public static List<ResGoodsDTO> convertFromGoodsDTOList(List<GoodsDTO> goodsDTOList) {
        return goodsDTOList.stream()
                .map(GoodsConverter::ResDTOfromGoodsDTO)
                .collect(Collectors.toList());
    }

    // Chuyển đổi từ GoodsDTO sang Goods
    public static List<Goods> convertToGoodsList(List<GoodsDTO> goodsDTOList) {
        return goodsDTOList.stream()
                .map(GoodsConverter::toGoodsFromDTO)
                .collect(Collectors.toList());
    }

    // Chuyển đổi từ Goods sang GoodsDTO
    public static List<GoodsDTO> convertToGoodsDTOList(List<Goods> goodsList) {
        return goodsList.stream()
                .map(GoodsConverter::toGoodsDTO)
                .collect(Collectors.toList());
    }

    // Chuyển đổi thành view item
    public static GoodsViewItem toGoodsViewItem(ResGoodsDTO dto) {
        GoodsViewItem item = new GoodsViewItem();
        item.maHang = dto.getMaHang();
        item.tenHang = dto.getTenHang();
        item.soLuongTon = String.valueOf(dto.getSoLuongTon());
        item.donGia = String.valueOf(dto.getDonGia());
        item.loaiHang = dto.getLoaiHang();
        item.vat = String.valueOf(dto.getVat());

        // Copy các trường đặc thù
        if (dto.getNgaySX() != null) {
            item.ngaySX = dto.getNgaySX().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        }
        if (dto.getNgayHH() != null) {
            item.ngayHH = dto.getNgayHH().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        }
        item.nhaCC = dto.getNhaCC();
        item.baoHanh = dto.getThoiGianBaoHanh();
        item.congSuat = dto.getCongSuat();
        item.nhaSX = dto.getNhaSX();
        if (dto.getNgayNhapKho() != null) {
            item.ngayNhapKho = dto.getNgayNhapKho().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        }

        return item;
    }
    // Chuyển đối thành danh sách view item
    public static List<GoodsViewItem> convertToGoodsViewItemList(List<ResGoodsDTO> resGoodsList) {
        return resGoodsList.stream()
                .map(GoodsConverter::toGoodsViewItem)
                .collect(Collectors.toList());
    }

    // Trong file GoodsConverter.java
    public static ResGoodsDTO fromMapToResGoodsDTO(Map<String, String> formData) {
        ResGoodsDTO resDto = new ResGoodsDTO();
        resDto.setMaHang(formData.get("maHang").trim());
        resDto.setTenHang(formData.get("tenHang").trim());

        // Xử lý các trường số
        try {
            resDto.setSoLuongTon(Integer.parseInt(formData.get("soLuongTon").trim()));
            resDto.setDonGia(Double.parseDouble(formData.get("donGia").trim()));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Số lượng và đơn giá phải là số hợp lệ");
        }

        // Xử lý loại hàng và các trường đặc thù
        String loaiHang = formData.get("loaiHang");
        resDto.setLoaiHang(loaiHang);

        if ("1".equals(loaiHang)) { // Thực phẩm
            resDto.setNgaySX(parseDate(formData.get("ngaySX")));
            resDto.setNgayHH(parseDate(formData.get("ngayHH")));
            resDto.setNhaCC(formData.get("nhaCC").trim());
        } else if ("2".equals(loaiHang)) { // Điện tử
            resDto.setThoiGianBaoHanh(formData.get("thoiGianBaoHanh").trim());
            resDto.setCongSuat(formData.get("congSuat").trim());
        } else if ("3".equals(loaiHang)) { // Sành sứ
            resDto.setNhaSX(formData.get("nhaSX").trim());
            resDto.setNgayNhapKho(parseDate(formData.get("ngayNhapKho")));
        }

        return resDto;
    }

    private static LocalDate parseDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        try {
            return LocalDate.parse(dateStr.trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Định dạng ngày không hợp lệ (dd/MM/yyyy)");
        }
    }

}

