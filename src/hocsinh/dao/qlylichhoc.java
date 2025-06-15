/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hocsinh.dao;


import hocsinh.model.Hocky;
import hocsinh.model.Lichhoc;
import hocsinh.model.Lophoc;
import hocsinh.model.Monhoc;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import hocsinh.dao.DBConnect;

/**
 *
 * @author minhd
 */
public class qlylichhoc {
     private boolean hienthi = false;

    public Connection getConnection() {
        Connection conn = DBConnect.getDBConnect();  // Kết nối cơ sở dữ liệu
        if (conn != null) {
            if (!hienthi) {
                System.out.println("Ket noi thanh cong");
                hienthi = true;
            }
        } else {
            System.out.println("Ket noi that bai");
        }
        return conn;
    }

    public int add(Lichhoc lh) {
        try (Connection conn = getConnection()) {
            String sql = "INSERT INTO Lichhoc(ma, tenlop, ngay_hoc, buoi,ten_mon_hoc, tiet_hoc,ten_hoc_ky ) VALUES (?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement sttm = conn.prepareStatement(sql)) {
                sttm.setInt(1, lh.getMa());
                sttm.setString(2, lh.getLopHoc().getTenlop());
                sttm.setDate(3, new java.sql.Date(lh.getNgay_hoc().getTime()));
                sttm.setString(4, lh.getBuoi());
                 sttm.setString(5, lh.getMonHoc().getTen_mon_hoc());
                  sttm.setInt(6, lh.getTiet_hoc());
                sttm.setString(7, lh.getTen_hoc_ky().getTen_hoc_ky());
                return sttm.executeUpdate();
            }
        } catch (SQLException ex) {
            System.out.println("Lỗi khi thêm sinh viên: " + ex.getMessage());
            return -1;
        }
    }
    public int up(Lichhoc lh) {
        //String tenlopcu = "Tên lớp cũ";
        try (Connection conn = getConnection()) {
            String sql = "UPDATE Lichhoc SET  tenlop=?,ngay_hoc=?, buoi=?,ten_mon_hoc=?, tiet_hoc=?,ten_hoc_ky=? WHERE ma = ?";
            try (PreparedStatement sttm = conn.prepareStatement(sql)) {
                sttm.setString(1, lh.getLopHoc().getTenlop()); // Lớp
                sttm.setDate(2, new java.sql.Date(lh.getNgay_hoc().getTime())); // Ngày học
    sttm.setString(3, lh.getBuoi()); // Buổi
    sttm.setString(4, lh.getMonHoc().getTen_mon_hoc()); // Môn học
    sttm.setInt(5, lh.getTiet_hoc()); // Tiết học
    sttm.setString(6, lh.getTen_hoc_ky().getTen_hoc_ky()); // Học ky
    sttm.setInt(7, lh.getMa()); 
    return sttm.executeUpdate();
             
            }
        } catch (SQLException ex) {
            System.out.println("Lỗi khi cập nhật sinh viên: " + ex.getMessage());
            return -1;
        }
    }


public int xoa(int ma) {
    String query = "DELETE FROM Lichhoc WHERE ma = ?";
    try (Connection conn = DBConnect.getDBConnect();
         PreparedStatement stmt = conn.prepareStatement(query)) {
        stmt.setInt(1, ma);
        
        // Thực hiện truy vấn và trả về số dòng bị ảnh hưởng
        int affectedRows = stmt.executeUpdate();
        return affectedRows;
        
    } catch (SQLException e) {
        e.printStackTrace();
        return 0;  // Trả về 0 nếu có lỗi
    }
}




   public boolean islichExists(int ma) {
    try (Connection conn = getConnection()) {
        String query = "SELECT COUNT(*) FROM Lichhoc WHERE ma= ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, ma);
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
public List<Lichhoc> lich(String selectedLop) {
    List<Lichhoc> lichHocList = new ArrayList<>();
    String query = "SELECT Lichhoc.ma, Lichhoc.tenlop, Lichhoc.ngay_hoc, Lichhoc.buoi, Lichhoc.ten_mon_hoc, Lichhoc.tiet_hoc, Lichhoc.ten_hoc_ky " +
               "FROM Lichhoc " +
               "JOIN lop_hoc ON Lichhoc.tenlop = lop_hoc.tenlop " +
               "WHERE lop_hoc.tenlop = ?";


    try (Connection conn = getConnection(); 
         PreparedStatement ps = conn.prepareStatement(query)) {
        ps.setString(1, selectedLop);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Lichhoc lh = new Lichhoc();
                lh.setMa(rs.getInt("ma"));
                lh.setNgay_hoc(rs.getDate("ngay_hoc"));
                lh.setBuoi(rs.getString("buoi"));
                lh.setTiet_hoc(rs.getInt("tiet_hoc"));
                
                // Tạo và gán giá trị cho các đối tượng
                Lophoc lop = new Lophoc();
                lop.setTenlop(rs.getString("tenlop"));
                lh.setLopHoc(lop);

                Monhoc monHoc = new Monhoc();
                monHoc.setTen_mon_hoc(rs.getString("ten_mon_hoc"));
                lh.setMonHoc(monHoc);

                Hocky hocky = new Hocky();
                hocky.setTen_hoc_ky(rs.getString("ten_hoc_ky"));
                lh.setTen_hoc_ky(hocky);

                lichHocList.add(lh);
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return lichHocList;
}

    // Phương thức lấy tất cả các bản ghi lịch học từ cơ sở dữ liệu
    public List<Lichhoc> layTatCaLichhoc() {
        List<Lichhoc> lichHocList = new ArrayList<>();
            // Kết nối cơ sở dữ liệu
         String query = "SELECT * FROM Lichhoc";  // Truy vấn để lấy tất cả các bản ghi
          try (Connection conn = getConnection(); 
         PreparedStatement ps = conn.prepareStatement(query)) {
        //ps.setString(1, selectedLop);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Lichhoc lh = new Lichhoc();
                lh.setMa(rs.getInt("ma"));
                lh.setNgay_hoc(rs.getDate("ngay_hoc"));
                lh.setBuoi(rs.getString("buoi"));
                lh.setTiet_hoc(rs.getInt("tiet_hoc"));
                
                // Tạo và gán giá trị cho các đối tượng
                Lophoc lop = new Lophoc();
                lop.setTenlop(rs.getString("tenlop"));
                lh.setLopHoc(lop);

                Monhoc monHoc = new Monhoc();
                monHoc.setTen_mon_hoc(rs.getString("ten_mon_hoc"));
                lh.setMonHoc(monHoc);

                Hocky hocky = new Hocky();
                hocky.setTen_hoc_ky(rs.getString("ten_hoc_ky"));
                lh.setTen_hoc_ky(hocky);

                lichHocList.add(lh);
            }
        }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lichHocList;
    }
    


}


