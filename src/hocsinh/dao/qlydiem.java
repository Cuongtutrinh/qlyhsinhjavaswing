/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hocsinh.dao;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import hocsinh.model.Diem;
import hocsinh.model.Hocsinh;
import hocsinh.dao.DBConnect;
import java.sql.Connection;
import hocsinh.model.Monhoc;

/**
 *
 * @author minhd
 */
public class qlydiem {
   private boolean hienthi = false;

    public java.sql.Connection getConnection() {
        java.sql.Connection conn = DBConnect.getDBConnect();  // Kết nối cơ sở dữ liệu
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
    
    public int add(Diem diem) {
    try (Connection conn = getConnection()) {
        String sql = "INSERT INTO Diem(ma_hoc_sinh, ho_ten, ten_mon_hoc, diem) VALUES (?, ?, ?, ?)";
        try (PreparedStatement sttm = conn.prepareStatement(sql)) {
            sttm.setInt(1, diem.getHocSinh().getMa_hoc_sinh());       // Mã học sinh
            sttm.setString(2, diem.getHocSinh().getHo_ten());  
            sttm.setString(3, diem.getMonHoc().getTen_mon_hoc());     // Tên môn học
            sttm.setFloat(4, diem.getDiem());                         // Điểm
            return sttm.executeUpdate();
        }
    } catch (SQLException ex) {
        System.out.println("Lỗi khi thêm : " + ex.getMessage());
        return -1;
    }
}


    public int up(Diem diemm) {
       try (Connection conn = getConnection()) {
        String sql = "UPDATE Diem SET diem = ? WHERE ma_hoc_sinh = ? AND ten_mon_hoc = ?";
        try (PreparedStatement sttm = conn.prepareStatement(sql)) {
            sttm.setFloat(1, diemm.getDiem());                             // Cập nhật điểm
            sttm.setInt(2, diemm.getHocSinh().getMa_hoc_sinh());          // Mã học sinh
            sttm.setString(3, diemm.getMonHoc().getTen_mon_hoc());        // Tên môn học
            
            return sttm.executeUpdate();                                  // Trả về số dòng bị ảnh hưởng
        }
    } catch (SQLException ex) {
        System.out.println("Lỗi khi cập nhật điểm: " + ex.getMessage());
        return -1;  // Trả về -1 nếu có lỗi xảy ra
    }
    }

    public int xoa(int ma_hoc_sinh) {
        try (java.sql.Connection conn = getConnection()) {
            String sql = "DELETE FROM Diem WHERE ma_hoc_sinh = ?";
            try (PreparedStatement sttm = conn.prepareStatement(sql)) {
                sttm.setInt(1, ma_hoc_sinh);
                return sttm.executeUpdate();
            }
        } catch (SQLException ex) {
            System.out.println("Lỗi khi xóa sinh viên: " + ex.getMessage());
            return -1;
        }
    }

    public List<Diem> getDiemByMaHocSinh(int ma_hoc_sinh) {
    List<Diem> danhSachDiem = new ArrayList<>();
    String sql = "SELECT * FROM Diem WHERE ma_hoc_sinh = ?";

    try (Connection conn = getConnection();
         PreparedStatement sttm = conn.prepareStatement(sql)) {
        
        sttm.setInt(1, ma_hoc_sinh); // Thiết lập mã học sinh
        
        try (ResultSet rs = sttm.executeQuery()) {
            while (rs.next()) {
                Diem diem = new Diem();
                Hocsinh hocsinh = new Hocsinh(); // Giả sử bạn đã có lớp Hocsinh
                Monhoc monhoc = new Monhoc(); // Giả sử bạn đã có lớp Monhoc
                
                hocsinh.setMa_hoc_sinh(rs.getInt("ma_hoc_sinh"));
                hocsinh.setHo_ten(rs.getString("ho_ten"));
                
                monhoc.setTen_mon_hoc(rs.getString("ten_mon_hoc"));
                
                diem.setHocSinh(hocsinh);
                diem.setMonHoc(monhoc);
                diem.setDiem(rs.getFloat("diem"));
                
                danhSachDiem.add(diem);
            }
        }
    } catch (SQLException ex) {
        System.out.println("Lỗi khi truy vấn điểm: " + ex.getMessage());
    }
    return danhSachDiem;
}

    
    public boolean isDiemExists(int maHocSinh, String tenMonHoc) {
        String sql = "SELECT COUNT(*) FROM Diem WHERE ma_hoc_sinh = ? AND ten_mon_hoc = ?";
       try (Connection conn = getConnection();
         PreparedStatement sttm = conn.prepareStatement(sql)) {
        
        sttm.setInt(1, maHocSinh);                   // Thiết lập mã học sinh
        sttm.setString(2, tenMonHoc);                 // Thiết lập tên môn học
        
        try (ResultSet rs = sttm.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1) > 0;                // Trả về true nếu số lượng điểm lớn hơn 0
            }
        }
    } catch (SQLException ex) {
        System.out.println("Lỗi khi kiểm tra điểm: " + ex.getMessage());
    }
    return false; }
}
