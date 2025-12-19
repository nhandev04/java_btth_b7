# Mô hình 3 lớp - Hệ thống Quản lý Nhân Viên và Phòng Ban

## Cấu trúc dự án

### 1. **Entity Layer** (`entity/`)
Lớp chứa các đối tượng dữ liệu:
- `NhanVien.java`: Entity đại diện cho Nhân Viên
- `PhongBan.java`: Entity đại diện cho Phòng Ban

### 2. **DTO Layer** (`dto/`)
Lớp truy cập dữ liệu (Data Transfer Object):
- `DatabaseConnection.java`: Quản lý kết nối cơ sở dữ liệu

### 3. **Service Layer** (`service/`)
Lớp logic nghiệp vụ:
- **Interface**:
  - `NhanVienService.java`: Interface định nghĩa các thao tác với Nhân Viên
  - `PhongBanService.java`: Interface định nghĩa các thao tác với Phòng Ban

- **Implementation** (`impl/`):
  - `NhanVienServiceImpl.java`: Cài đặt logic cho Nhân Viên
  - `PhongBanServiceImpl.java`: Cài đặt logic cho Phòng Ban

### 4. **GUI Layer** (`gui/`)
Lớp giao diện người dùng:
- `MainApp.java`: Cửa sổ chính của ứng dụng
- `NhanVienGUI.java`: Giao diện quản lý Nhân Viên
- `PhongBanGUI.java`: Giao diện quản lý Phòng Ban

## Các thao tác hỗ trợ

### Nhân Viên
- **Lấy danh sách**: `NhanVienService.getAll()`
- **Thêm**: `NhanVienService.them(NhanVien)`
- **Sửa**: `NhanVienService.sua(NhanVien)`
- **Xóa**: `NhanVienService.xoa(String maNv)`

### Phòng Ban
- **Lấy danh sách**: `PhongBanService.getAll()`
- **Thêm**: `PhongBanService.them(PhongBan)`
- **Sửa**: `PhongBanService.sua(PhongBan)`
- **Xóa**: `PhongBanService.xoa(String maPb)`

## Lợi ích của mô hình 3 lớp

1. **Tách biệt trách nhiệm**: Mỗi lớp có chuyên môn riêng
2. **Dễ bảo trì**: Thay đổi logic không ảnh hưởng đến GUI
3. **Dễ kiểm thử**: Có thể test Service riêng biệt
4. **Tái sử dụng**: Service có thể được sử dụng bởi nhiều GUI
5. **Mở rộng**: Dễ thêm tính năng mới mà không thay đổi code cũ

## Cấu hình cơ sở dữ liệu

Cập nhật thông tin kết nối trong `DatabaseConnection.java`:
- **URL**: `jdbc:sqlserver://localhost:1433;databaseName=java_btth_b7;encrypt=true;trustServerCertificate=true`
- **User**: `sa`
- **Password**: `123456789`

## Chạy ứng dụng

```bash
javac -d . gui/*.java service/*.java service/impl/*.java entity/*.java dto/*.java
java gui.MainApp
```
