# Sơ đồ Kiến trúc Mô hình 3 Lớp

## Cấu trúc tổng quát

```
┌─────────────────────────────────────────────────────────┐
│                    Presentation Layer                    │
│                    (GUI Layer)                           │
│  ┌────────────────┐    ┌──────────────────┐             │
│  │   MainApp      │    │  NhanVienGUI     │  PhongBanGUI│
│  └────────────────┘    └──────────────────┘             │
└─────────────────────────────────────────────────────────┘
                           ↓ (sử dụng)
┌─────────────────────────────────────────────────────────┐
│                   Business Logic Layer                    │
│                   (Service Layer)                        │
│  ┌──────────────────────┐  ┌──────────────────────┐    │
│  │ NhanVienService      │  │ PhongBanService      │    │
│  │ (Interface)          │  │ (Interface)          │    │
│  └──────────────────────┘  └──────────────────────┘    │
│              ↓                        ↓                   │
│  ┌──────────────────────┐  ┌──────────────────────┐    │
│  │ NhanVienServiceImpl   │  │ PhongBanServiceImpl   │    │
│  │ (Implementation)     │  │ (Implementation)     │    │
│  └──────────────────────┘  └──────────────────────┘    │
└─────────────────────────────────────────────────────────┘
                           ↓ (sử dụng)
┌─────────────────────────────────────────────────────────┐
│                   Data Access Layer                       │
│                   (DTO Layer)                            │
│         ┌─────────────────────────────────┐             │
│         │  DatabaseConnection              │            │
│         │  (Quản lý kết nối CSDL)         │            │
│         └─────────────────────────────────┘             │
└─────────────────────────────────────────────────────────┘
                           ↓ (kết nối)
┌─────────────────────────────────────────────────────────┐
│                   Data Base                              │
│         (SQL Server - java_btth_b7)                     │
│         ┌──────────────┐    ┌──────────────┐           │
│         │  NhanVien    │    │  PhongBan    │           │
│         └──────────────┘    └──────────────┘           │
└─────────────────────────────────────────────────────────┘
```

## Entity Layer (entity/)
Chứa các đối tượng dữ liệu:
- `NhanVien.java` - Entity Nhân Viên
- `PhongBan.java` - Entity Phòng Ban

## DTO/Data Access Layer (dto/)
Quản lý kết nối CSDL:
- `DatabaseConnection.java` - Kết nối SQL Server

## Service Layer (service/ + service/impl/)
Logic nghiệp vụ với Interface + Implementation:

### Interfaces (service/)
- `NhanVienService.java` - Định nghĩa các thao tác với NV
- `PhongBanService.java` - Định nghĩa các thao tác với PB

### Implementations (service/impl/)
- `NhanVienServiceImpl.java` - Cài đặt CRUD cho NV
- `PhongBanServiceImpl.java` - Cài đặt CRUD cho PB

### Các phương thức Service
```java
// NhanVienService
List<NhanVien> getAll();              // Lấy danh sách
boolean them(NhanVien nhanVien);      // Thêm
boolean sua(NhanVien nhanVien);       // Cập nhật
boolean xoa(String maNv);             // Xóa

// PhongBanService
List<PhongBan> getAll();              // Lấy danh sách
boolean them(PhongBan phongBan);      // Thêm
boolean sua(PhongBan phongBan);       // Cập nhật
boolean xoa(String maPb);             // Xóa
```

## GUI Layer (gui/)
Giao diện người dùng:
- `MainApp.java` - Cửa sổ chính
- `NhanVienGUI.java` - Quản lý Nhân Viên
- `PhongBanGUI.java` - Quản lý Phòng Ban

## Luồng Hoạt động

```
GUI (NhanVienGUI)
    ↓
Gọi Service (NhanVienService)
    ↓
NhanVienServiceImpl xử lý logic
    ↓
DatabaseConnection kết nối CSDL
    ↓
SQL Server trả về dữ liệu
    ↓
Hiển thị kết quả trên GUI
```

## Ưu điểm của mô hình 3 lớp

✅ **Tách biệt trách nhiệm** - Mỗi lớp có một chức năng rõ ràng
✅ **Dễ bảo trì** - Thay đổi code DB không ảnh hưởng GUI
✅ **Dễ kiểm thử** - Có thể test Service độc lập
✅ **Tái sử dụng** - Service dùng cho nhiều GUI
✅ **Mở rộng dễ** - Thêm tính năng mà không ảnh hưởng code cũ
✅ **Interface** - Dễ thay đổi implement mà không đổi interface
