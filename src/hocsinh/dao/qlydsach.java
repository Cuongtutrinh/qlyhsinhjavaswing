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
import hocsinh.model.Danhsachhocsinhlop;
import hocsinh.model.Hocsinh;
import hocsinh.model.Lophoc;
import hocsinh.dao.DBConnect;
import hocsinh.dao.qlyhsinh;

/**
 *
 * @author minhd
 */
public class qlydsach {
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

    public int add(Danhsachhocsinhlop ds) {
        try (Connection conn = getConnection()) {
            String sql = "INSERT INTO Danhsachhocsinhlop(tenlop,ma_hoc_sinh, ho_ten) VALUES (?,?,?)";
            try (PreparedStatement sttm = conn.prepareStatement(sql)) {
                //sttm.setInt(1,ds.getId());
                sttm.setString(1,ds.getLop().getTenlop());
                sttm.setInt(2, ds.getHocSinh().getMa_hoc_sinh());
                sttm.setString(3, ds.getHocSinh().getHo_ten());
             
                return sttm.executeUpdate();
            }
        } catch (SQLException ex) {
            System.out.println("Lỗi khi thêm sinh viên: " + ex.getMessage());
            return -1;
        }
    }
     public int up(Danhsachhocsinhlop ds) {
           if (ds.getLop() == null || ds.getHocSinh() == null) {
        System.out.println("Dữ liệu cập nhật không hợp lệ.");
        return -1;
    }
        try (Connection conn = getConnection()) {
            String sql = "UPDATE Danhsachhocsinhlop SET  tenlop=?  WHERE ma_hoc_sinh = ?";
            try (PreparedStatement sttm = conn.prepareStatement(sql)) {
                //sttm.setInt(1,ds.getId());
                sttm.setString(1, ds.getLop().getTenlop());
               //sttm.setString(3, ds.getHocSinh().getHo_ten());
            // Thiết lập giá trị cho ma_hoc_sinh
            sttm.setInt(2, ds.getHocSinh().getMa_hoc_sinh());
                return sttm.executeUpdate();
            }
        } catch (SQLException ex) {
            System.out.println("Lỗi khi cập nhật sinh viên: " + ex.getMessage());
            return -1;
        }
    }

    public int xoa(int ma_hoc_sinh) {
        try (Connection conn = getConnection()) {
            String sql = "DELETE FROM Danhsachhocsinhlop WHERE ma_hoc_sinh = ?";
            try (PreparedStatement sttm = conn.prepareStatement(sql)) {
                sttm.setInt(1, ma_hoc_sinh);
                return sttm.executeUpdate();
            }
        } catch (SQLException ex) {
            System.out.println("Lỗi khi xóa sinh viên: " + ex.getMessage());
            return -1;
        }
    }

    public List<Hocsinh> getAll() {
        List<Hocsinh> ls = new ArrayList<>();
        String sql = "SELECT * FROM Danhsachhocsinhlop";
        try (Connection conn = getConnection()) {
            try (Statement sttm = conn.createStatement(); ResultSet rs = sttm.executeQuery(sql)) {
                while (rs.next()) {
                    Hocsinh hs = new Hocsinh();
                    hs.setMa_hoc_sinh(rs.getInt("ma"));
                    hs.setHo_ten(rs.getString("ten"));
                    hs.setSo_dien_thoai(rs.getString("so_dien_thoai"));
                    hs.setDia_chi(rs.getString("dia_chi"));
                    hs.setNgay_sinh(rs.getDate("ngay_sinh"));
                    hs.setGioi_tinh(rs.getString("gioi_tinh"));
                    ls.add(hs);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Lỗi khi lấy danh sách sinh viên: " + ex.getMessage());
        }
        return ls;
    }

public boolean isdsachExists(int ma_hoc_sinh) {
    try (Connection conn = getConnection()) {
        String query = "SELECT COUNT(*) FROM Danhsachhocsinhlop WHERE ma_hoc_sinh = ? ";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, ma_hoc_sinh);  // Set student ID
                   // Set class ID
            ResultSet rs = stmt.executeQuery();
           if (rs.next()) {
                return rs.getInt(1) > 0;  // Trả về true nếu lớp học tồn tại
            }
        }
    } catch (SQLException e) {
        System.out.println("Lỗi khi kiểm tra học sinh trong lớp: " + e.getMessage());
    }
    return false;  // Return false if no record found or an error occurred
}

   
public List<Danhsachhocsinhlop> ds(String selectedLop) {
    List<Danhsachhocsinhlop> dsList = new ArrayList<>();
    String query = "SELECT Danhsachhocsinhlop.tenlop, Danhsachhocsinhlop.ma_hoc_sinh, Danhsachhocsinhlop.ho_ten " +
               "FROM Danhsachhocsinhlop " +
               "JOIN lop_hoc ON Danhsachhocsinhlop.tenlop = lop_hoc.tenlop " +
               "WHERE lop_hoc.tenlop = ?";

    try (Connection conn = getConnection(); 
         PreparedStatement ps = conn.prepareStatement(query)) {
        ps.setString(1, selectedLop);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Danhsachhocsinhlop dss = new Danhsachhocsinhlop();
                // Tạo và gán giá trị cho đối tượng lớp
                Lophoc lop = new Lophoc();
                lop.setTenlop(rs.getString("tenlop"));
                dss.setLop(lop);

                // Tạo và gán giá trị cho đối tượng học sinh
                Hocsinh hs = new Hocsinh();
                hs.setMa_hoc_sinh(rs.getInt("ma_hoc_sinh"));  // Gán mã học sinh
                hs.setHo_ten(rs.getString("ho_ten"));  // Gán họ tên học sinh
                dss.setHocSinh(hs);  // Gán đối tượng học sinh vào Danhsachhocsinhlop

                // Thêm đối tượng vào danh sách
                dsList.add(dss);
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return dsList;
}


    // Phương thức lấy tất cả các bản ghi lịch học từ cơ sở dữ liệu
    public List<Danhsachhocsinhlop> layTatCaLichhoc() {
        List<Danhsachhocsinhlop> dsList = new ArrayList<>();
        
        
            // Kết nối cơ sở dữ liệu
           
            String query = "SELECT * FROM Danhsachhocsinhlop";  // Truy vấn để lấy tất cả các bản ghi
          try (Connection conn = getConnection(); 
         PreparedStatement ps = conn.prepareStatement(query)) {
        //ps.setString(1, selectedLop);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Danhsachhocsinhlop ds= new Danhsachhocsinhlop();
                // Tạo và gán giá trị cho các đối tượng
                Lophoc lop = new Lophoc();
                lop.setTenlop(rs.getString("tenlop"));
                ds.setLop(lop);

                Hocsinh hs= new Hocsinh();
                hs.setMa_hoc_sinh(rs.getInt("ma_hoc_sinh"));
                hs.setHo_ten(rs.getString("ho_ten"));
                ds.setHocSinh(hs);
               

                dsList.add(ds);
            }
        }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return dsList;
    }
    
    
    
    public List<String> layDanhSachTen() {
    List<String> danhSachTen = new ArrayList<>();
    String query = "SELECT ten FROM hocsinh";

    try (Connection conn = getConnection(); // Sử dụng getConnection
         PreparedStatement stmt = conn.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            danhSachTen.add(rs.getString("ten")); // Thêm tên vào danh sách
        }
    } catch (SQLException e) {
        System.out.println("Lỗi khi lấy danh sách tên: " + e.getMessage());
    }

    return danhSachTen;
}
}
