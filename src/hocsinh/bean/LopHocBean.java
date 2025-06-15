package hocsinh.bean;

public class LopHocBean {
    private String lop_hoc;
    private int so_luong_hoc_sinh;

    public LopHocBean() {
    }
    
    public LopHocBean(String lop_hoc, int so_luong_hoc_sinh) {
        this.lop_hoc = lop_hoc;
        this.so_luong_hoc_sinh = so_luong_hoc_sinh;
    }

    public String getLop_hoc() {
        return lop_hoc;
    }

    public void setLop_hoc(String lop_hoc) {
        this.lop_hoc = lop_hoc;
    }

    public int getSo_luong_hoc_sinh() {
        return so_luong_hoc_sinh;
    }

    public void setSo_luong_hoc_sinh(int so_luong_hoc_sinh) {
        this.so_luong_hoc_sinh = so_luong_hoc_sinh;
    }
    
    
} 