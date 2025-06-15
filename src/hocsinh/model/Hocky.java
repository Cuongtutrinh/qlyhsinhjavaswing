/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hocsinh.model;

/**
 *
 * @author cuong
 */
import java.sql.Date;

public class Hocky{
    private int id;
    private String ten_hoc_ky;   // Tên học kỳ
    private java.util.Date ngay_bat_dau;   // Ngày bắt đầu
    private java.util.Date ngay_ket_thuc;  // Ngày kết thúc

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public String getTen_hoc_ky() {
        return ten_hoc_ky;
    }

    public void setTen_hoc_ky(String ten_hoc_ky) {
        this.ten_hoc_ky = ten_hoc_ky;
    }
    

    public java.util.Date getNgay_bat_dau() {
        return ngay_bat_dau;
    }

    public void setNgay_bat_dau(java.util.Date ngay_bat_dau) {
        this.ngay_bat_dau = ngay_bat_dau;
    }

    public java.util.Date getNgay_ket_thuc() {
        return ngay_ket_thuc;
    }

    public void setNgay_ket_thuc(java.util.Date ngay_ket_thuc) {
        this.ngay_ket_thuc = ngay_ket_thuc;
    }

   
}


