package hocsinh.view;

import org.assertj.swing.edt.GuiActionRunner;
import org.assertj.swing.fixture.FrameFixture;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import javax.swing.JFrame;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public class MonhocJpanelTest {

    private FrameFixture frameFixture;
    private MonhocJpanel panel;

    @Before
    public void setUp() {
        try {
            // Đảm bảo không chạy ở chế độ headless
            System.setProperty("java.awt.headless", "false");

            // Khởi tạo MonhocJpanel trong EDT
            panel = GuiActionRunner.execute(() -> new MonhocJpanel());
            if (panel == null) {
                throw new IllegalStateException("Không thể tạo MonhocJpanel");
            }

            // Bỏ qua loadDataIntoTable trong kiểm thử
            panel.setTesting(true);

            // Làm sạch bảng trước khi chạy bài kiểm tra
            panel.clearTable();

            // Tạo JFrame và thêm MonhocJpanel
            JFrame frame = GuiActionRunner.execute(() -> {
                JFrame f = new JFrame();
                f.add(panel);
                f.setSize(800, 600); // Đặt kích thước để đảm bảo giao diện hiển thị đầy đủ
                return f;
            });
            if (frame == null) {
                throw new IllegalStateException("Không thể tạo JFrame");
            }

            // Khởi tạo FrameFixture
            frameFixture = new FrameFixture(frame);
            frameFixture.show(); // Hiển thị giao diện
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Lỗi khi thiết lập kiểm thử: " + e.getMessage(), e);
        }
    }

    @After
    public void tearDown() {
        if (frameFixture != null) {
            frameFixture.cleanUp();
        }
        if (panel != null) {
            panel.clearTable();
        }
        panel = null;
    }

    @Test
    public void testThemMonHoc_Success() {
        // Nhập dữ liệu hợp lệ
        frameFixture.textBox("text_ma").enterText("MH001");
        frameFixture.textBox("text_ten").enterText("Toán");
        frameFixture.textBox("text_giaovien").enterText("Nguyễn Văn A");

        // Nhấn nút "Thêm"
        frameFixture.button("btnThem").click();

        // Kiểm tra bảng table_monhoc có chứa dòng mới
        String[][] expectedContents = new String[][] {
            {"MH001", "Toán", "Nguyễn Văn A"}
        };
        frameFixture.table("table_monhoc").requireContents(expectedContents);

        // Kiểm tra các trường nhập liệu đã được reset
        frameFixture.textBox("text_ma").requireEmpty();
        frameFixture.textBox("text_ten").requireEmpty();
        frameFixture.textBox("text_giaovien").requireEmpty();
    }

    @Test
    public void testThemMonHoc_InvalidGiaoVien() {
        // Nhập dữ liệu với giáo viên không hợp lệ (chứa số)
        frameFixture.textBox("text_ma").enterText("MH002");
        frameFixture.textBox("text_ten").enterText("Lý");
        frameFixture.textBox("text_giaovien").enterText("Nguyễn Văn 123");

        // Nhấn nút "Thêm"
        frameFixture.button("btnThem").click();

        // Kiểm tra bảng không có dòng nào được thêm
        frameFixture.table("table_monhoc").requireRowCount(0);

        // Kiểm tra các trường nhập liệu không bị reset
        frameFixture.textBox("text_ma").requireText("MH002");
        frameFixture.textBox("text_ten").requireText("Lý");
        frameFixture.textBox("text_giaovien").requireText("Nguyễn Văn 123");
    }

    @Test
    public void testThemMonHoc_DuplicateMaMon() {
        // Thêm môn học đầu tiên
        frameFixture.textBox("text_ma").enterText("MH003");
        frameFixture.textBox("text_ten").enterText("Toán");
        frameFixture.textBox("text_giaovien").enterText("Nguyễn B");
        frameFixture.button("btnThem").click();

        // Thêm lại môn học với mã trùng
        frameFixture.textBox("text_ma").enterText("MH003");
        frameFixture.textBox("text_ten").enterText("Toán");
        frameFixture.textBox("text_giaovien").enterText("Nguyễn B");

        // Kiểm tra ngoại lệ khi thêm mã trùng
        String expectedMessage = "Tạo Môn Học Thất Bại: [Mã Môn Học Đã Tồn Tại]: Mã Môn Học [MH003] Đã Tồn Tại, Người Dùng Vẫn Muốn Thêm Môn Học Này?";
        try {
            frameFixture.button("btnThem").click();
            fail("Khong truy xuat duoc du lieu");
        } catch (IllegalStateException e) {
            assertEquals(expectedMessage, e.getMessage());
        }

        // Kiểm tra bảng vẫn chỉ có 1 dòng
        String[][] expectedContents = new String[][] {
            {"MH003", "Toán", "Nguyễn B"}
        };
        frameFixture.table("table_monhoc").requireContents(expectedContents);

        // Kiểm tra các trường nhập liệu không bị reset
        frameFixture.textBox("text_ma").requireText("MH003");
        frameFixture.textBox("text_ten").requireText("Toán");
        frameFixture.textBox("text_giaovien").requireText("Nguyễn B");
    }
}