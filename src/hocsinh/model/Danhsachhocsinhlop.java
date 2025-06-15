/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hocsinh.model;

/**
 *
 * @author cuong
 */
public class Danhsachhocsinhlop {
    private int id;
    private Hocsinh hocSinh;
    private Lophoc lop;

    public Danhsachhocsinhlop() {
    }

    public Danhsachhocsinhlop(int id, Hocsinh hocSinh, Lophoc lop) {
        this.id = id;
        this.hocSinh = hocSinh;
        this.lop = lop;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Hocsinh getHocSinh() {
        return hocSinh;
    }

    public void setHocSinh(Hocsinh hocSinh) {
        this.hocSinh = hocSinh;
    }

    public Lophoc getLop() {
        return lop;
    }

    public void setLop(Lophoc lop) {
        this.lop = lop;
    }
    
    
}
