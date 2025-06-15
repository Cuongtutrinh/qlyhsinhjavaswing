package hocsinh.view;

import hocsinh.model.Monhoc;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;


public class MonhocJpanelaTest {
    
    private MonhocJpanel instance;
    
    @Before
    public void setUp() {
        // Khởi tạo đối tượng MonhocJpanel trước mỗi bài kiểm tra
        instance = new MonhocJpanel();
    }

    @Test
public void testThem_ValidInput_Success() {
    instance.setTextMa("M01");
    instance.setTextTen("Toán Cao Cấp");
    instance.setTextgiaovien("Nguyễn Văn A");
    
    Monhoc result = instance.them();
    
    assertNotNull("Kết quả không được null", result);
    assertEquals("Mã môn không khớp", "M01", result.getMamon());
    assertEquals("Tên môn không khớp", "Toán Cao Cấp", result.getTen_mon_hoc());
    assertEquals("Giáo viên không khớp", "Nguyễn Văn A", result.getGiao_vien());
}
@Test(expected = IllegalArgumentException.class)
public void testThem_EmptyMaMon_ShouldFail() {

    instance.setTextMa(""); 
    instance.setTextTen("Vật Lý");
    instance.setTextgiaovien("Trần Thị B");
    
    instance.them();
    
}
}