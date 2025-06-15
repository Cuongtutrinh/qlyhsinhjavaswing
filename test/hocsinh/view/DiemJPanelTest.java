/*
 * Click nbfs://SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package hocsinh.view;

import hocsinh.model.Diem;
import javax.swing.DefaultComboBoxModel;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Arrays;

/**
 *
 * @author Admin
 */
public class DiemJPanelTest {
    
    private DiemJPanel instance;
    
    public DiemJPanelTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
        instance = new DiemJPanel();
        
        // Thêm dữ liệu giả cho combo_mon
        DefaultComboBoxModel<String> monModel = new DefaultComboBoxModel<>();
        monModel.addElement("Toan");
        monModel.addElement("Ly");
        instance.getComboMon().setModel(monModel);
        
        // Thêm dữ liệu giả cho combo_hocsinh
        DefaultComboBoxModel<String> hocSinhModel = new DefaultComboBoxModel<>();
        hocSinhModel.addElement("Nguyen Van A");
        hocSinhModel.addElement("Tran Van B");
        instance.getComboHocSinh().setModel(hocSinhModel);
    }
    
    @After
    public void tearDown() {
        instance = null;
    }

    @Test
    public void testReset() {
        System.out.println("reset");
        
        // Thiết lập giá trị ban đầu cho các trường bằng setter
        instance.setTextMa("123");
        instance.setComboMonSelectedIndex(1); // "Ly"
        instance.setComboHocSinhSelectedIndex(1); // "Tran Van B"
        instance.setTextDiem("8.5");
        
        // Gọi phương thức reset
        instance.reset();
        
        // Kiểm tra xem các trường đã được đặt lại đúng chưa bằng getter
        assertEquals("", instance.getTextMa().getText());
        assertEquals(0, instance.getComboMonSelectedIndex());
        assertEquals(0, instance.getComboHocSinhSelectedIndex());
        assertEquals("", instance.getTextDiem().getText());
    }

    @Test
    public void testNhap() {
        System.out.println("nhap");
        
        // Thiết lập dữ liệu mẫu cho các trường nhập liệu bằng setter
        instance.getComboHocSinh().setSelectedItem("Nguyen Van A");
        instance.getComboMon().setSelectedItem("Toan");
        instance.setTextDiem("9.0");
        
        // Thiết lập dữ liệu trong Map ten bằng phương thức công khai
        instance.addHocSinhToTen("Nguyen Van A", Arrays.asList(1));
        
        // Gọi phương thức nhap
        Diem result = instance.nhap();
        
        // Kiểm tra kết quả
        assertNotNull(result);
        assertEquals("Nguyen Van A", result.getHocSinh().getHo_ten());
        assertEquals(1, result.getHocSinh().getMa_hoc_sinh());
        assertEquals("Toan", result.getMonHoc().getTen_mon_hoc());
        assertEquals(9.0f, result.getDiem(), 0.001);
    }
    
    @Test
public void testNhapWithInvalidDiem() {
    System.out.println("nhap with invalid diem");
    instance.getComboHocSinh().setSelectedItem("Nguyen Van A");
    instance.getComboMon().setSelectedItem("Toan");
    instance.setTextDiem("abc"); // Điểm không hợp lệ
    instance.addHocSinhToTen("Nguyen Van A", Arrays.asList(1));
    
    Diem result = instance.nhap();
    assertNull(result); // Kỳ vọng trả về null khi điểm không hợp lệ
}
}