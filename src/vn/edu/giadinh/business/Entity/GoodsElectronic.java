package vn.edu.giadinh.business.Entity;

public class GoodsElectronic extends Goods {
    private String thoiGianBaoHanh;
    private String congSuat;

    public GoodsElectronic(){}

    public GoodsElectronic(String maHang, String tenHang, int soLuongTon, double donGia, String loaiHang,String thoiGianBaoHanh, String congSuat){
        super(maHang,tenHang,soLuongTon,donGia,loaiHang);
        this.thoiGianBaoHanh =  thoiGianBaoHanh;
        this.congSuat = congSuat;
    }

    public String getThoiGianBaoHanh() {
        return thoiGianBaoHanh;
    }

    public void setThoiGianBaoHanh(String thoiGianBaoHanh) {
        this.thoiGianBaoHanh = thoiGianBaoHanh;
    }

    public String getCongSuat() {
        return congSuat;
    }

    public void setCongSuat(String congSuat) {
        this.congSuat = congSuat;
    }

    @Override
    public double calculateVAT() {
        double giaBan =  this.donGia * 0.10;
        return giaBan;
    }
}
