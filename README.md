# Quản lý học sinh Java Swing

Ứng dụng desktop Java Swing dùng để quản lý thông tin học sinh, lớp học, môn học, lịch học, điểm số và thống kê. Ứng dụng có màn hình đăng nhập/đăng ký, kết nối SQL Server qua JDBC và cung cấp giao diện quản trị dạng menu nhiều màn hình.

> Repository: `Cuongtutrinh/qlyhsinhjavaswing`

## Mục lục

- [Tính năng](#tính-năng)
- [Kiến trúc và flow hệ thống](#kiến-trúc-và-flow-hệ-thống)
- [Cấu trúc source code](#cấu-trúc-source-code)
- [Công nghệ và thư viện](#công-nghệ-và-thư-viện)
- [Yêu cầu môi trường](#yêu-cầu-môi-trường)
- [Cấu hình cơ sở dữ liệu](#cấu-hình-cơ-sở-dữ-liệu)
- [Chạy ứng dụng](#chạy-ứng-dụng)
- [Luồng sử dụng chính](#luồng-sử-dụng-chính)
- [Kiểm thử](#kiểm-thử)
- [Lưu ý bảo mật và vận hành](#lưu-ý-bảo-mật-và-vận-hành)
- [Hướng phát triển](#hướng-phát-triển)

## Tính năng

- Đăng nhập bằng username và mật khẩu.
- Mật khẩu được băm bằng BCrypt.
- Đăng ký tài khoản qua OTP gửi bằng Gmail SMTP.
- Quên mật khẩu và đổi mật khẩu qua các màn hình OTP.
- Quản lý học sinh:
  - Thêm, sửa, xóa và cập nhật dữ liệu.
  - Tìm kiếm theo mã, họ tên, số điện thoại, địa chỉ, giới tính hoặc ngày sinh.
  - Hiển thị danh sách từ cơ sở dữ liệu SQL Server.
  - Import và export dữ liệu Excel `.xlsx`.
- Quản lý lớp học, lịch học, môn học và học kỳ.
- Quản lý điểm theo học sinh và môn học.
- Thống kê dữ liệu học sinh bằng biểu đồ.
- Xem thông tin tài khoản người dùng và đăng xuất.

## Kiến trúc và flow hệ thống

Ứng dụng sử dụng mô hình phân lớp đơn giản gồm giao diện Swing, controller chuyển màn hình, các lớp model/bean và lớp DAO truy cập SQL Server.

### 1. Khởi động và đăng nhập

Điểm vào của ứng dụng được cấu hình trong `nbproject/project.properties`:

```text
main.class=quanlyhocsinh.Dangnhap
```

Khi chạy `quanlyhocsinh.Dangnhap`:

1. Hiển thị form đăng nhập.
2. Người dùng nhập username và mật khẩu.
3. `Dangnhap` mở kết nối đến SQL Server và truy vấn bảng `users` theo username.
4. Mật khẩu nhập vào được kiểm tra với mật khẩu BCrypt đã lưu bằng `BCrypt.checkpw(...)`.
5. Nếu hợp lệ, username được lưu vào `MainJFrame.loggedInUsername`.
6. Ứng dụng mở `hocsinh.view.MainJFrame` và đóng form đăng nhập.

### 2. Đăng ký tài khoản

Flow đăng ký nằm trong `quanlyhocsinh.Dangky`:

1. Kiểm tra username, email, mật khẩu và mật khẩu nhập lại.
2. Kiểm tra độ dài mật khẩu tối thiểu 6 ký tự.
3. Kiểm tra username/email đã tồn tại trong bảng `users`.
4. Băm mật khẩu bằng BCrypt.
5. Sinh OTP 6 chữ số.
6. Gửi OTP qua Gmail SMTP bằng JavaMail.
7. Chuyển sang `OTP2` để xác thực.
8. Sau khi xác thực thành công, thông tin tài khoản mới được hoàn tất theo flow của màn hình OTP.

### 3. Màn hình chính và chuyển màn hình

`hocsinh.view.MainJFrame` tạo menu bên trái gồm:

- `TrangChuJPanel` — màn hình chính.
- `HocsinhJPanel` — quản lý học sinh.
- `LichhocJPanel` — quản lý lịch học.
- `LophocJPanel` — quản lý lớp học.
- `ThongkeJPanel` — thống kê.
- `DiemJPanel` — quản lý điểm.

`hocsinh.controller.Chuyenmanhinh` đăng ký `MouseListener` cho từng mục menu. Khi người dùng chọn menu, controller:

1. Tạo JPanel tương ứng.
2. Xóa nội dung hiện tại của `jpnView`.
3. Gắn JPanel mới vào `jpnView` bằng `BorderLayout`.
4. Cập nhật màu nền của menu đang được chọn.

### 4. Flow quản lý học sinh

Màn hình `hocsinh.view.HocsinhJPanel` làm việc với `hocsinh.dao.qlyhsinh`:

- Khi khởi tạo, `loadDataIntoTable()` lấy dữ liệu từ bảng `hoc_sinh`.
- Nút **Thêm** đọc dữ liệu từ form, kiểm tra định dạng và thêm dòng tạm vào JTable.
- Nút **Lưu** duyệt các dòng trong JTable:
  - Nếu mã học sinh đã tồn tại, gọi `qlyhsinh.up(...)` để cập nhật.
  - Nếu chưa tồn tại, gọi `qlyhsinh.add(...)` để thêm mới.
- Nút **Sửa** đưa dữ liệu của dòng đang chọn lên form.
- Nút **Cập nhật** gọi `qlyhsinh.updateStudents(...)` và cập nhật lại JTable.
- Nút **Xóa** gọi `qlyhsinh.deleteStudent(...)` sau khi người dùng xác nhận.
- Ô tìm kiếm đọc dữ liệu từ SQL Server rồi lọc các trường phù hợp.
- Chức năng Import/Export sử dụng Apache POI để đọc/ghi Excel.

### 5. Flow quản lý điểm

`hocsinh.dao.qlydiem` thao tác với bảng `Diem`:

- Thêm điểm bằng `add(Diem)`.
- Cập nhật điểm bằng `up(Diem)` theo mã học sinh và tên môn học.
- Xóa điểm của học sinh bằng `xoa(int ma_hoc_sinh)`.
- Lấy danh sách điểm của một học sinh bằng `getDiemByMaHocSinh(...)`.
- Kiểm tra điểm đã tồn tại bằng `isDiemExists(...)`.

Các lớp `Hocsinh`, `Monhoc` và `Diem` đóng vai trò model truyền dữ liệu giữa giao diện và DAO.

### 6. Kết nối cơ sở dữ liệu

`hocsinh.dao.DBConnect` là lớp dùng chung để tạo kết nối JDBC đến SQL Server. Các DAO như `qlyhsinh`, `qlydiem`, `qlyhocky`, `qlylophoc`, `qlylichhoc`, `qlymonhoc`, `qlydsach` và `ThongKeDaoImpl` sử dụng lớp này để truy vấn dữ liệu.

## Cấu trúc source code

```text
.
├── build.xml                 # Build script Ant do NetBeans quản lý
├── manifest.mf               # Manifest của file JAR
├── nbproject/                # Cấu hình project Java NetBeans
├── lib/                      # Các thư viện JAR được commit cùng repository
├── src/
│   ├── hocsinh/
│   │   ├── bean/             # Bean dùng để cấu hình menu và dữ liệu chọn
│   │   ├── controller/       # Điều phối chuyển màn hình
│   │   ├── dao/              # Kết nối DB và các thao tác SQL
│   │   ├── images/            # Icon, hình ảnh giao diện
│   │   ├── model/             # Hocsinh, Diem, Monhoc, Lophoc, Hocky, Lichhoc...
│   │   ├── services/          # Service thống kê
│   │   └── view/              # JFrame/JPanel giao diện chính
│   └── quanlyhocsinh/         # Đăng nhập, đăng ký, OTP, quên/đổi mật khẩu
└── test/                      # Mã kiểm thử giao diện và chức năng
```

### Các file quan trọng

| File | Vai trò |
|---|---|
| `src/quanlyhocsinh/Dangnhap.java` | Form đăng nhập và xác thực BCrypt |
| `src/quanlyhocsinh/Dangky.java` | Đăng ký tài khoản và gửi OTP |
| `src/quanlyhocsinh/OTP.java`, `OTP2.java` | Xác thực OTP |
| `src/quanlyhocsinh/Quenmatkhau.java` | Bắt đầu flow quên mật khẩu |
| `src/quanlyhocsinh/Doimatkhau.java` | Đổi mật khẩu |
| `src/hocsinh/view/MainJFrame.java` | Cửa sổ chính và menu chức năng |
| `src/hocsinh/controller/Chuyenmanhinh.java` | Chuyển JPanel theo menu |
| `src/hocsinh/dao/DBConnect.java` | Tạo kết nối SQL Server |
| `src/hocsinh/dao/qlyhsinh.java` | CRUD học sinh |
| `src/hocsinh/dao/qlydiem.java` | CRUD điểm |
| `src/hocsinh/view/HocsinhJPanel.java` | Giao diện quản lý học sinh |
| `nbproject/project.properties` | Java version, classpath và main class |

## Công nghệ và thư viện

- **Java SE 23** — project đang khai báo `javac.source=23` và `javac.target=23`.
- **Java Swing** — xây dựng giao diện desktop.
- **Apache Ant / NetBeans** — build project theo cấu hình `nbproject`.
- **Microsoft SQL Server JDBC** — kết nối cơ sở dữ liệu SQL Server.
- **BCrypt (`jbcrypt`)** — băm và kiểm tra mật khẩu.
- **JavaMail** — gửi OTP qua SMTP.
- **JCalendar** — chọn ngày sinh/ngày học trên giao diện.
- **Apache POI** — import/export Excel.
- **JFreeChart** — biểu đồ thống kê.
- **Log4j** — thư viện logging được khai báo trong classpath.

## Yêu cầu môi trường

- JDK 23 hoặc JDK tương thích với cấu hình project.
- Apache NetBeans có hỗ trợ project Java Ant, hoặc Apache Ant độc lập.
- Microsoft SQL Server chạy tại `localhost:1433`.
- SQL Server Authentication với tài khoản có quyền truy cập database.
- Database có tên `db_qlhs`.
- Một tài khoản Gmail và App Password nếu muốn sử dụng chức năng gửi OTP.
- Các thư viện JAR trong thư mục `lib/`.
- Microsoft SQL Server JDBC driver. Project hiện khai báo driver bằng đường dẫn Windows bên ngoài repository, vì vậy cần cập nhật lại classpath trên máy mới.

## Cấu hình cơ sở dữ liệu

Mã nguồn hiện đang dùng cấu hình mặc định trong `DBConnect.java` và một số form xác thực:

```text
Server:   localhost
Port:     1433
Database: db_qlhs
User:     sa
```

Các bảng được tham chiếu trực tiếp trong source gồm:

- `users` — tài khoản, mật khẩu đã băm và email.
- `hoc_sinh` — mã học sinh, họ tên, số điện thoại, địa chỉ, ngày sinh, giới tính.
- `Diem` — điểm theo học sinh và môn học.
- `Danhsachhocsinhlop` — danh sách học sinh thuộc lớp.
- Các bảng phục vụ học kỳ, lớp học, môn học, lịch học và thống kê được truy cập trong các DAO tương ứng.

> Repository chưa kèm file migration/schema SQL. Cần tạo database và các bảng tương ứng trước khi chạy ứng dụng.

## Chạy ứng dụng

### Cách 1: NetBeans

1. Clone repository:

   ```bash
   git clone https://github.com/Cuongtutrinh/qlyhsinhjavaswing.git
   cd qlyhsinhjavaswing
   ```

2. Mở thư mục project bằng NetBeans.
3. Kiểm tra `nbproject/project.properties`:
   - `javac.source` và `javac.target`.
   - `main.class`.
   - Đường dẫn đến SQL Server JDBC driver.
   - Đường dẫn các thư viện JAR.
4. Cấu hình SQL Server và database `db_qlhs`.
5. Clean and Build project.
6. Run project. Entry point là:

   ```text
   quanlyhocsinh.Dangnhap
   ```

### Cách 2: Apache Ant

```bash
ant clean
ant jar
ant run
```

Nếu `ant run` không hoạt động do cấu hình NetBeans hoặc classpath, chạy trực tiếp class chính sau khi build:

```bash
java -cp "dist/quanlyhocsinh.jar;lib/*;<path-to-mssql-jdbc-driver>" quanlyhocsinh.Dangnhap
```

Trên Linux/macOS, thay dấu phân cách classpath `;` bằng `:`.

## Luồng sử dụng chính

### Đăng nhập

```text
Dangnhap
   └── SELECT users theo username
          ├── Không tồn tại  → báo tài khoản không tồn tại
          ├── Sai BCrypt     → báo sai mật khẩu
          └── Đúng           → MainJFrame
                                  └── Chuyenmanhinh
                                        ├── TrangChuJPanel
                                        ├── HocsinhJPanel
                                        ├── LichhocJPanel
                                        ├── LophocJPanel
                                        ├── ThongkeJPanel
                                        └── DiemJPanel
```

### CRUD học sinh

```text
Form nhập liệu
   └── HocsinhJPanel.nhap()
          └── Hocsinh model
                 └── JTable tạm
                        └── Nút Lưu
                               ├── qlyhsinh.add()
                               └── qlyhsinh.up()
                                      └── DBConnect
                                             └── SQL Server
```

## Kiểm thử

Project có thư mục `test/` và khai báo thư viện JUnit/AssertJ Swing trong `nbproject/project.properties`. Có thể chạy kiểm thử từ NetBeans hoặc Ant sau khi bổ sung đầy đủ các dependency kiểm thử vào classpath.

```bash
ant test
```

Hiện repository chưa có tài liệu riêng mô tả phạm vi và dữ liệu đầu vào của từng test, vì vậy nên kiểm tra các class trong `test/` trước khi dùng làm test hồi quy.

## Lưu ý bảo mật và vận hành

- **Không nên commit thông tin đăng nhập thật.** Source hiện chứa username/password SQL Server dạng hard-code trong `DBConnect.java` và các form đăng nhập/đăng ký.
- Source đăng ký tài khoản hiện chứa thông tin Gmail SMTP và App Password. App Password này cần được thu hồi và thay bằng biến môi trường hoặc file cấu hình bên ngoài repository.
- Nên gom cấu hình database và SMTP vào một lớp cấu hình riêng, đọc từ biến môi trường hoặc file `.properties` không commit.
- Nên đóng `Connection`, `PreparedStatement` và `ResultSet` bằng try-with-resources ở mọi nơi; một số màn hình hiện tự quản lý connection thủ công.
- Nên dùng một chuẩn đặt tên thống nhất cho class DAO/model, vì hiện có các tên như `qlyhsinh`, `qlydiem` và tên Java chuẩn như `ThongKeDaoImpl`.
- Cần kiểm tra lại sự khác nhau giữa giá trị giới tính `"Nu"` và nhãn hiển thị `"Nữ"` trong một số màn hình.
- Nên thêm file schema SQL, hướng dẫn seed dữ liệu và file cấu hình mẫu để người mới có thể chạy project dễ dàng hơn.
- `nbproject/project.properties` hiện còn các đường dẫn tuyệt đối tới thư mục `Downloads` trên máy phát triển cũ; các đường dẫn này cần được thay bằng đường dẫn tương đối trong repository hoặc dependency manager.

## Hướng phát triển

1. Tách thông tin cấu hình DB/SMTP khỏi mã nguồn.
2. Bổ sung `database/schema.sql` và `database/seed.sql`.
3. Chuẩn hóa DAO theo interface/service rõ ràng hơn.
4. Dùng `PreparedStatement` và truy vấn phân trang cho các màn hình danh sách lớn.
5. Bổ sung validation dùng chung cho học sinh, điểm, lớp và lịch học.
6. Hoàn thiện test tự động cho đăng nhập, CRUD học sinh, CRUD điểm và chuyển màn hình.
7. Bổ sung tài liệu ảnh chụp giao diện và quy trình nghiệp vụ.
8. Cân nhắc chuyển dependency sang Maven hoặc Gradle để loại bỏ các đường dẫn JAR tuyệt đối.
