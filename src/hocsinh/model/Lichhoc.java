/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hocsinh.model;

/**
 *
 * @author cuong
 */
import java.util.Date;

public class Lichhoc {
    private int ma;
    private Lophoc lopHoc;
    private Monhoc monHoc;
    private Date ngay_hoc;
    private int tiet_hoc;
    private String buoi;
    private Hocky ten_hoc_ky;

    public int getMa() {
        return ma;
    }

    public void setMa(int ma) {
        this.ma = ma;
    }
    
    public Lophoc getLopHoc() {
        return lopHoc;
    }

    public void setLopHoc(Lophoc lopHoc) {
        this.lopHoc = lopHoc;
    }

    public Monhoc getMonHoc() {
        return monHoc;
    }

    public void setMonHoc(Monhoc monHoc) {
        this.monHoc = monHoc;
    }

    public Date getNgay_hoc() {
        return ngay_hoc;
    }

    public void setNgay_hoc(Date ngay_hoc) {
        this.ngay_hoc = ngay_hoc;
    }

    public int getTiet_hoc() {
        return tiet_hoc;
    }

    public void setTiet_hoc(int tiet_hoc) {
        this.tiet_hoc = tiet_hoc;
    }

    public String getBuoi() {
        return buoi;
    }

    public void setBuoi(String buoi) {
        this.buoi = buoi;
    }

    public Hocky getTen_hoc_ky() {
        return ten_hoc_ky;
    }

    public void setTen_hoc_ky(Hocky ten_hoc_ky) {
        this.ten_hoc_ky = ten_hoc_ky;
    }


   
    
    
}
