/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hocsinh.dao;

/**
 *
 * @author minhd
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import hocsinh.model.Hocky;
import hocsinh.model.Lichhoc;


public class qlyhocky {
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
    
    public int add(Hocky hk) {
        try (Connection conn = getConnection()) {
            String sql = "INSERT INTO hoc_ky(id, ten_hoc_ky, ngay_bat_dau, ngay_ket_thuc) VALUES (?, ?, ?, ?)";
            try (PreparedStatement sttm = conn.prepareStatement(sql)) {
                sttm.setInt(1, hk.getId());
                sttm.setString(2, hk.getTen_hoc_ky());
                sttm.setDate(3, new java.sql.Date(hk.getNgay_bat_dau().getTime()));
                sttm.setDate(4, new java.sql.Date(hk.getNgay_ket_thuc().getTime()));
                return sttm.executeUpdate();
            }
        } catch (SQLException ex) {
            System.out.println("Lỗi khi thêm sinh viên: " + ex.getMessage());
            return -1;
        }
    }
    
     public int up(Hocky hk) {
        try (Connection conn = getConnection()) {
            String sql = "UPDATE hoc_ky SET ten_hoc_ky = ?, ngay_bat_dau = ?, ngay_ket_thuc = ? WHERE id = ?";
            try (PreparedStatement sttm = conn.prepareStatement(sql)) {
                sttm.setString(1, hk.getTen_hoc_ky());
                sttm.setDate(2, new java.sql.Date(hk.getNgay_bat_dau().getTime()));
                sttm.setDate(3, new java.sql.Date(hk.getNgay_ket_thuc().getTime())); // Sử dụng ngay_sinh từ đối tượng hk
                sttm.setInt(4, hk.getId()); 
                return sttm.executeUpdate();
            }
        } catch (SQLException ex) {
            System.out.println("Loi khi cap nhat sinh vien: " + ex.getMessage());
            return -1;
        }
    }
     
      public boolean updateHocky(Hocky hk) {
        try (Connection conn = getConnection()) {
            String sql = "UPDATE hoc_ky SET ten_hoc_ky = ?, ngay_bat_dau = ?, ngay_ket_thuc = ? WHERE id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, hk.getTen_hoc_ky());
                pstmt.setDate(2, new java.sql.Date(hk.getNgay_bat_dau().getTime()));
                pstmt.setDate(3, new java.sql.Date(hk.getNgay_ket_thuc().getTime())); 
                pstmt.setInt(4, hk.getId()); 
        
               int rowsAffected = pstmt.executeUpdate();
               return rowsAffected > 0;
            }
            } catch (SQLException ex) {
                System.out.println("Lỗi khi cập nhật sinh viên: " + ex.getMessage());
                return false;
             }
        }
      
      
    public boolean deleteHk(int id) {
    String query = "DELETE FROM hoc_ky WHERE id = ?";
    try (Connection conn = DBConnect.getDBConnect();
         PreparedStatement stmt = conn.prepareStatement(query)) {
        stmt.setInt(1, id);
        int affectedRows = stmt.executeUpdate();
        return affectedRows > 0; // Trả về true nếu có dòng bị xóa
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
    }
    
     public List<Hocky> getAll() {
        List<Hocky> ls = new ArrayList<>();
        String sql = "SELECT * FROM hoc_ky";
        try (Connection conn = getConnection()) {
            try (Statement sttm = conn.createStatement(); ResultSet rs = sttm.executeQuery(sql)) {
                while (rs.next()) {
                    Hocky hk = new Hocky();
                    hk.setId(rs.getInt("id"));
                    hk.setTen_hoc_ky(rs.getString("ten_hoc_ky"));
                    hk.setNgay_bat_dau(rs.getDate("ngay_bat_dau"));
                    hk.setNgay_ket_thuc(rs.getDate("ngay_ket_thuc"));
      
                    ls.add(hk);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Loi khi lay danh sach sinh vien: " + ex.getMessage());
        }
        return ls;
    }
    
     public List<Hocky> layhocky() {
    List<Hocky> danhsachhocky = new ArrayList<>();
    String sql = "SELECT ten_hoc_ky FROM hoc_ky";

    try (Connection conn = getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
           Hocky kh= new Hocky();
            kh.setTen_hoc_ky(rs.getString("ten_hoc_ky"));
            danhsachhocky.add(kh);
        }
    } catch (SQLException ex) {
        System.out.println("Lỗi khi lấy danh sách môn học: " + ex.getMessage());
    }
    return danhsachhocky;}
     
     
     public boolean isHkExists(int id) {
        try (Connection conn = getConnection()) {
            String query = "SELECT COUNT(*) FROM hoc_ky WHERE id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setInt(1, id);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    return rs.getInt(1) > 0;  // Trả về true nếu sinh viên tồn tại
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi kiem tra sinh vien: " + e.getMessage());
        }
        return false;
    }

     
}
