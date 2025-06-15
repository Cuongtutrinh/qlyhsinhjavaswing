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
import hocsinh.model.Monhoc;
import hocsinh.dao.DBConnect;
import hocsinh.model.Lophoc;
import hocsinh.model.Lichhoc;

/**
 *
 * @author minhd
 */
public class qlymonhoc {
    private boolean hienthi = false;

    public Connection getConnection() {
        Connection conn = DBConnect.getDBConnect();  // Kết nối cơ sở dữ liệu
        if (conn != null) {
            if (!hienthi) {
                System.out.println("Kết nối thành công");
                hienthi = true;
            }
        } else {
            System.out.println("Kết nối thất bại");
        }
        return conn;
    }

    public int add(Monhoc mh) {
        try (Connection conn = getConnection()) {
            String sql = "INSERT INTO Monhoc(mamon,ten_mon_hoc,giao_vien) VALUES (?, ?, ?)";
            try (PreparedStatement sttm = conn.prepareStatement(sql)) {
                sttm.setString(1,mh.getMamon());
                sttm.setString(2, mh.getTen_mon_hoc());
                sttm.setString(3, mh.getGiao_vien());
               
                return sttm.executeUpdate();
            }
        } catch (SQLException ex) {
            System.out.println("Lỗi khi thêm sinh viên: " + ex.getMessage());
            return -1;
        }
    }
    public int up(Monhoc mh) {
       // String tenlopcu = "Tên lớp cũ";
        try (Connection conn = getConnection()) {
            String sql = "UPDATE Monhoc SET  ten_mon_hoc = ?, giao_vien = ? WHERE mamon= ?";
            try (PreparedStatement sttm = conn.prepareStatement(sql)) {
               sttm.setString(1, mh.getTen_mon_hoc());
                sttm.setString(2, mh.getGiao_vien());
               sttm.setString(3, mh.getMamon());
                return sttm.executeUpdate();
            }
        } catch (SQLException ex) {
            System.out.println("Lỗi khi cập nhật sinh viên: " + ex.getMessage());
            return -1;
        }
    }

    public int xoa(String mamon) {
        try (Connection conn = getConnection()) {
            String sql = "DELETE FROM Monhoc WHERE mamon = ?";
            try (PreparedStatement sttm = conn.prepareStatement(sql)) {
                sttm.setString(1, mamon);
                return sttm.executeUpdate();
            }
        } catch (SQLException ex) {
            System.out.println("Lỗi khi xóa sinh viên: " + ex.getMessage());
            return -1;
        }
    }
    
    public boolean updateClass(Monhoc lh) {
        try (Connection conn = getConnection()) {
            String sql = "UPDATE Monhoc SET ten_mon_hoc = ?, giao_vien = ? WHERE mamon = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
               pstmt.setString(1, lh.getTen_mon_hoc());
               pstmt.setString(2, lh.getGiao_vien());
               pstmt.setString(3, lh.getMamon());
        
               int rowsAffected = pstmt.executeUpdate();
                return rowsAffected > 0;
            }
            } catch (SQLException ex) {
                System.out.println("Lỗi khi cập nhật sinh viên: " + ex.getMessage());
                return false;
             }
    }

    public List<Monhoc> laymonhoc() {
    List<Monhoc> danhsachmonhoc = new ArrayList<>();
    String sql = "SELECT ten_mon_hoc FROM Monhoc";

    try (Connection conn = getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            Monhoc mh =new Monhoc();
            mh.setTen_mon_hoc(rs.getString("ten_mon_hoc"));
            danhsachmonhoc.add(mh);
        }
    } catch (SQLException ex) {
        System.out.println("Lỗi khi lấy danh sách môn học: " + ex.getMessage());
    }

    return danhsachmonhoc;
}
    
    
   public boolean isMonExists(String mamon) {
    try (Connection conn = getConnection()) {
        String query = "SELECT COUNT(*) FROM Monhoc WHERE mamon = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, mamon);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;  // Trả về true nếu lớp học tồn tại
            }
        }
    } catch (SQLException e) {
        System.out.println("Lỗi khi kiểm tra mon học: " + e.getMessage());
    }
    return false;
}
}
