/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hocsinh.services;

import hocsinh.bean.HocKyBean;
import hocsinh.bean.LopHocBean;
import java.util.List;
import hocsinh.dao.ThongKeDao;
import hocsinh.dao.ThongKeDaoImpl;

/**
 *
 * @author cuong
 */
public class ThongKeServiceImpl implements ThongKeService {
    private ThongKeDao thongKeDAO = null;

    public ThongKeServiceImpl() {
        this.thongKeDAO = new ThongKeDaoImpl();
    }
    
    
    @Override
    public List<LopHocBean> getListByLopHoc(){
        return thongKeDAO.getListByLopHoc();
    }

    @Override
    public List<HocKyBean> getListByHocKy() {
      //  throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        return thongKeDAO.getListByHocKy();
    }
    
    
}
