/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hocsinh.dao;

import hocsinh.bean.HocKyBean;
import hocsinh.bean.LopHocBean;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ThongKeDaoImpl implements ThongKeDao{

    @Override
    public List<LopHocBean> getListByLopHoc() {
        Connection cons = DBConnect.getDBConnect();
        String sql = "SELECT tenlop, COUNT(*) AS so_luong " +
                     "FROM Danhsachhocsinhlop " +
                     "GROUP BY tenlop";
        List<LopHocBean> list = new ArrayList<>();
        try {
            PreparedStatement ps = (PreparedStatement) cons.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                LopHocBean lopHocBean = new LopHocBean();
                 lopHocBean.setLop_hoc(rs.getString("tenlop")); // Set tên lớp
                lopHocBean.setSo_luong_hoc_sinh(rs.getInt("so_luong"));
                list.add(lopHocBean);
            }
            ps.close();
            cons.close();
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    @Override
    public List<HocKyBean> getListByHocKy() {
        Connection cons = DBConnect.getDBConnect();
        String sql = "SELECT ten_hoc_ky, ngay_bat_dau, ngay_ket_thuc FROM hoc_ky ORDER BY ngay_bat_dau ASC";
        List<HocKyBean> list = new ArrayList<>();
        try {
            PreparedStatement ps = (PreparedStatement) cons.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                HocKyBean hk = new HocKyBean();
                hk.setTenhocky(rs.getString("ten_hoc_ky"));
                hk.setNgaybatdau(rs.getDate("ngay_bat_dau"));
                hk.setNgayketthuc(rs.getDate("ngay_ket_thuc"));
                list.add(hk);
            }
            ps.close();
            cons.close();
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    
}
