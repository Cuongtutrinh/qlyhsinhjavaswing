/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package hocsinh.view;

import hocsinh.model.Lophoc;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author minhd
 */
public class LophocJPanelTest {
    
    private LophocJPanel instance;
    
    @Before
    public void setUp() {
        instance = new LophocJPanel();
    }

    @Test
    public void testThem_DuLieuHopLe_ThanhCong() {
        // Thiết lập dữ liệu hợp lệ
        instance.setTextMalop("LH001");
        instance.setTextlop("10A1");
        instance.setTextphong("P101");
        instance.setTextgiaovien("Nguyễn Văn A");
        
        // Thực thi phương thức
        Lophoc result = instance.them();
        
        // Kiểm tra kết quả
        assertNotNull("Kết quả không được null", result);
        assertEquals("Mã lớp", "LH001", result.getMalop());
        assertEquals("Tên lớp", "10A1", result.getTenlop());
        assertEquals("Phòng", "P101", result.getPhong());
        assertEquals("Giáo viên", "Nguyễn Văn A", result.getGiaovien());
    }

    @Test
    public void testThem_MaLopRong_ThatBai() {
        
        instance.setTextMalop("");
        instance.setTextlop("10A1");
        instance.setTextphong("P101");
        instance.setTextgiaovien("Nguyễn Văn A");
        

        Lophoc result = instance.them();
        
        assertNull("Phải trả về null khi mã lớp rỗng", result);
    }

}