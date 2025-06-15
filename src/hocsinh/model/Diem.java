/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hocsinh.model;

/**
 *
 * @author cuong
 */
public class Diem {
    private Hocsinh hocSinh;
    private Monhoc monHoc;
    private float diem;        // Giá trị điểm của học sinh trong môn học cụ thể

    public Diem() {
    }

    public Diem(Hocsinh hocSinh, Monhoc monHoc, float diem) {
        this.hocSinh = hocSinh;
        this.monHoc = monHoc;
        this.diem = diem;
    }

    public Hocsinh getHocSinh() {
        return hocSinh;
    }

    public void setHocSinh(Hocsinh hocSinh) {
        this.hocSinh = hocSinh;
    }

    public Monhoc getMonHoc() {
        return monHoc;
    }

    public void setMonHoc(Monhoc monHoc) {
        this.monHoc = monHoc;
    }

    public float getDiem() {
        return diem;
    }

    public void setDiem(float diem) {
        this.diem = diem;
    }

    
}
