/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hocsinh.services;

import hocsinh.bean.HocKyBean;
import hocsinh.bean.LopHocBean;
import java.util.List;

/**
 *
 * @author cuong
 */
public interface ThongKeService {
     public List<LopHocBean> getListByLopHoc();
     public List<HocKyBean> getListByHocKy();
}
