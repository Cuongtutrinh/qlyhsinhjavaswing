package hocsinh.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import hocsinh.model.Hocsinh;

public class qlyhsinh {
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

    public int add(Hocsinh sv) {
        try (Connection conn = getConnection()) {
            String sql = "INSERT INTO hoc_sinh(ma_hoc_sinh, ho_ten, so_dien_thoai, dia_chi, ngay_sinh, gioi_tinh) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement sttm = conn.prepareStatement(sql)) {
                sttm.setInt(1, sv.getMa_hoc_sinh());
                sttm.setString(2, sv.getHo_ten());
                sttm.setString(3, sv.getSo_dien_thoai());
                sttm.setString(4, sv.getDia_chi());
                sttm.setDate(5, new java.sql.Date(sv.getNgay_sinh().getTime())); // Chuyển đổi sang java.sql.Date
                sttm.setString(6, sv.getGioi_tinh());
                return sttm.executeUpdate();
            }
        } catch (SQLException ex) {
            System.out.println("Loi khi them hoc sinh: " + ex.getMessage());
            return -1;
        }
    }

    public int up(Hocsinh sv) {
        try (Connection conn = getConnection()) {
            String sql = "UPDATE hoc_sinh SET ho_ten = ?, so_dien_thoai = ?, dia_chi = ?, ngay_sinh = ?, gioi_tinh = ? WHERE ma_hoc_sinh = ?";
            try (PreparedStatement sttm = conn.prepareStatement(sql)) {
                sttm.setString(1, sv.getHo_ten());
                sttm.setString(2, sv.getSo_dien_thoai());
                sttm.setString(3, sv.getDia_chi());
                sttm.setDate(4, new java.sql.Date(sv.getNgay_sinh().getTime())); // Sử dụng ngay_sinh từ đối tượng sv
                sttm.setString(5, sv.getGioi_tinh());
                sttm.setInt(6, sv.getMa_hoc_sinh()); // Đặt mã sinh viên cuối cùng
                return sttm.executeUpdate();
            }
        } catch (SQLException ex) {
            System.out.println("Loi khi cap nhat hoc sinh: " + ex.getMessage());
            return -1;
        }
    }
    
    
     public boolean updateStudents(Hocsinh sv) {
        try (Connection conn = getConnection()) {
            String sql = "UPDATE hoc_sinh SET ho_ten = ?, so_dien_thoai = ?, dia_chi = ?, ngay_sinh = ?, gioi_tinh = ? WHERE ma_hoc_sinh = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, sv.getHo_ten());
                pstmt.setString(2, sv.getSo_dien_thoai());
                pstmt.setString(3, sv.getDia_chi());
                pstmt.setDate(4, new java.sql.Date(sv.getNgay_sinh().getTime())); // Sử dụng ngay_sinh từ đối tượng sv
                pstmt.setString(5, sv.getGioi_tinh());
                pstmt.setInt(6, sv.getMa_hoc_sinh()); 
        
               int rowsAffected = pstmt.executeUpdate();
               return rowsAffected > 0;
            }
            } catch (SQLException ex) {
                System.out.println("Lỗi khi cập nhật sinh viên: " + ex.getMessage());
                return false;
             }
    }

    public boolean deleteStudent(int maHocSinh) {
    String query = "DELETE FROM hoc_sinh WHERE ma_hoc_sinh = ?";
    try (Connection conn = DBConnect.getDBConnect();
         PreparedStatement stmt = conn.prepareStatement(query)) {
        stmt.setInt(1, maHocSinh);
        int affectedRows = stmt.executeUpdate();
        return affectedRows > 0; // Trả về true nếu có dòng bị xóa
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
   }


    public List<Hocsinh> getAll() {
        List<Hocsinh> ls = new ArrayList<>();
        String sql = "SELECT * FROM hoc_sinh";
        try (Connection conn = getConnection()) {
            try (Statement sttm = conn.createStatement(); ResultSet rs = sttm.executeQuery(sql)) {
                while (rs.next()) {
                    Hocsinh hs = new Hocsinh();
                    hs.setMa_hoc_sinh(rs.getInt("ma_hoc_sinh"));
                    hs.setHo_ten(rs.getString("ho_ten"));
                    hs.setSo_dien_thoai(rs.getString("so_dien_thoai"));
                    hs.setDia_chi(rs.getString("dia_chi"));
                    hs.setNgay_sinh(rs.getDate("ngay_sinh"));
                    hs.setGioi_tinh(rs.getString("gioi_tinh"));
                    ls.add(hs);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Loi khi lay danh sach sinh vien: " + ex.getMessage());
        }
        return ls;
    }
    
     public List<Hocsinh> layhocsinhchodiem() {
    List<Hocsinh> danhsachlophoc = new ArrayList<>();
    String sql = "SELECT ma_hoc_sinh , ho_ten FROM hoc_sinh";

    try (Connection conn = getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
           Hocsinh lh=new Hocsinh();
           lh.setMa_hoc_sinh(rs.getInt("Ma_hoc_sinh"));
            lh.setHo_ten(rs.getString("ho_ten"));
            danhsachlophoc.add(lh);
        }
    } catch (SQLException ex) {
        System.out.println("Lỗi khi lấy danh sách môn học: " + ex.getMessage());
    }
    return danhsachlophoc;
    }
    
    public List<Hocsinh> layDanhSachHocsinh() {
    List<Hocsinh> danhSachHocsinh = new ArrayList<>();
    try {
        Connection conn = DBConnect.getDBConnect();
        String query = """
            SELECT * 
            FROM hoc_sinh 
            WHERE ma_hoc_sinh NOT IN (SELECT ma_hoc_sinh FROM Danhsachhocsinhlop WHERE ma_hoc_sinh IS NOT NULL)
        """;
        PreparedStatement stmt = conn.prepareStatement(query);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Hocsinh hs = new Hocsinh();
            hs.setMa_hoc_sinh(rs.getInt("ma_hoc_sinh"));
            hs.setHo_ten(rs.getString("ho_ten"));
            danhSachHocsinh.add(hs);
        }
        rs.close();
        stmt.close();
        conn.close();
    } catch (SQLException e) {
        System.out.println("Lỗi khi lấy danh sách học sinh: " + e.getMessage());
    }
    return danhSachHocsinh;
}
    

    public boolean isStudentExists(int ma_hoc_sinh) {
        try (Connection conn = getConnection()) {
            String query = "SELECT COUNT(*) FROM hoc_sinh WHERE ma_hoc_sinh = ?";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setInt(1, ma_hoc_sinh);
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
