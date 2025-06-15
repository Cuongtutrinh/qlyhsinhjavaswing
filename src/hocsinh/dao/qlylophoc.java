/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hocsinh.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import hocsinh.model.Lophoc;
import hocsinh.model.Lichhoc;


/**
 *
 * @author minhd
 */
public class qlylophoc {
     private boolean hienthi = false;

    public Connection getConnection() {
        Connection conn = DBConnect.getDBConnect();  // Kết nối cơ sở dữ liệu
        if (conn != null) {
            if (!hienthi) {
                System.out.println("Ket noi thanh cong");
                hienthi = true;
            }
        } else {
            System.out.println("Ket noi taht bai");
        }
        return conn;
    }

    public int add(Lophoc lh) {
        try (Connection conn = getConnection()) {
            String sql = "INSERT INTO lop_hoc(malop, tenlop, phong, giaovien) VALUES (?, ?, ?, ?)";
            try (PreparedStatement sttm = conn.prepareStatement(sql)) {
                sttm.setString(1, lh.getMalop());
                sttm.setString(2, lh.getTenlop());
                sttm.setString(3, lh.getPhong());
                sttm.setString(4, lh.getGiaovien());
                return sttm.executeUpdate();
            }
        } catch (SQLException ex) {
            System.out.println("Lỗi khi thêm sinh viên: " + ex.getMessage());
            return -1;
        }
    }
    public int up(Lophoc lh) {
        //String tenlopcu = "Tên lớp cũ";
        try (Connection conn = getConnection()) {
            String sql = "UPDATE lop_hoc SET tenlop = ?, phong = ?, giaovien = ? WHERE malop = ?";
            try (PreparedStatement sttm = conn.prepareStatement(sql)) {
                sttm.setString(1, lh.getTenlop());
                sttm.setString(2, lh.getPhong());
                sttm.setString(3, lh.getGiaovien());
                sttm.setString(4, lh.getMalop());
             //   sttm.setString(5, tenlopcu);
                return sttm.executeUpdate();
            }
        } catch (SQLException ex) {
            System.out.println("Lỗi khi cập nhật sinh viên: " + ex.getMessage());
            return -1;
        }
    }
    
    public boolean updateClass(Lophoc lh) {
        try (Connection conn = getConnection()) {
            String sql = "UPDATE lop_hoc SET tenlop = ?, phong = ?, giaovien = ? WHERE malop = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
               pstmt.setString(1, lh.getTenlop());
               pstmt.setString(2, lh.getPhong());
               pstmt.setString(3, lh.getGiaovien());
               pstmt.setString(4, lh.getMalop());
        
               int rowsAffected = pstmt.executeUpdate();
                return rowsAffected > 0;
            }
            } catch (SQLException ex) {
                System.out.println("Lỗi khi cập nhật sinh viên: " + ex.getMessage());
                return false;
             }
    }




    public boolean deleteClass(String malop) {
    String query = "DELETE FROM lop_hoc WHERE malop = ?";
    try (Connection conn = DBConnect.getDBConnect();
         PreparedStatement stmt = conn.prepareStatement(query)) {
        stmt.setString(1, malop);
        int affectedRows = stmt.executeUpdate();
        return affectedRows > 0; // Trả về true nếu có dòng bị xóa
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
   }


    public List<Lophoc> getAll() {
      List<Lophoc> ab = new ArrayList<>();
      String sql = "SELECT * FROM lop_hoc";
      try (Connection conn = getConnection()) {
        System.out.println("Đang truy vấn danh sách lớp học...");
        try (Statement sttm = conn.createStatement(); ResultSet rs = sttm.executeQuery(sql)) {
            while (rs.next()) {
                Lophoc lh = new Lophoc();
                lh.setMalop(rs.getString("malop"));
                lh.setTenlop(rs.getString("tenlop"));
                lh.setPhong(rs.getString("phong"));
                lh.setGiaovien(rs.getString("giaovien"));
                ab.add(lh);
            }
            System.out.println("Đã truy vấn danh sách lớp học, số lượng lớp học: " + ab.size());
        }
       } catch (SQLException ex) {
        System.out.println("Lỗi khi lấy danh sách sinh viên: " + ex.getMessage());
    }
    return ab;
    }
    
     public List<Lophoc> laylophoc() {
    List<Lophoc> danhsachlophoc = new ArrayList<>();
    String sql = "SELECT tenlop FROM lop_hoc";

    try (Connection conn = getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
           Lophoc lh=new Lophoc();
            lh.setTenlop(rs.getString("tenlop"));
            danhsachlophoc.add(lh);
        }
    } catch (SQLException ex) {
        System.out.println("Lỗi khi lấy danh sách môn học: " + ex.getMessage());
    }
    return danhsachlophoc;
    }
    
   public boolean isClassExists(String malop) {
    try (Connection conn = getConnection()) {
        String query = "SELECT COUNT(*) FROM lop_hoc WHERE malop = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, malop);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;  // Trả về true nếu lớp học tồn tại
            }
        }
    } catch (SQLException e) {
        System.out.println("Lỗi khi kiểm tra lớp học: " + e.getMessage());
    }
    return false;
}

}
