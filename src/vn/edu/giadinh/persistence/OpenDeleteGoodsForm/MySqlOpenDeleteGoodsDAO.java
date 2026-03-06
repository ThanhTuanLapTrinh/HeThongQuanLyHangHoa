package vn.edu.giadinh.persistence.OpenDeleteGoodsForm;

import vn.edu.giadinh.persistence.DB;
import vn.edu.giadinh.persistence.OpenDeleteGoodsForm.DeleteGoods.DeleteGoodsGateway;

import java.sql.Connection;

public class MySqlOpenDeleteGoodsDAO {

//    @Override
//    public void delete(String id) {
//        try{
//           Connection conn = DB.getConnection();
//
//            conn.prepareStatement("DELETE FROM GoodsFood WHERE MaHang='" + id + "'").executeUpdate();
//            conn.prepareStatement("DELETE FROM GoodsElectronic WHERE MaHang='" + id + "'").executeUpdate();
//            conn.prepareStatement("DELETE FROM GoodsCaremic WHERE MaHang='" + id + "'").executeUpdate();
//
//            // Xóa bảng chính
//            conn.prepareStatement("DELETE FROM Goods WHERE MaHang='" + id + "'").executeUpdate();
//
//            System.out.println("Xóa hàng hóa thành công!");
//        }catch(Exception e){
//            e.printStackTrace();
//        }
//    }
}
