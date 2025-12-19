# Tao tác với cơ sở dữ liệu và chạy ứng dụng Java
1. Tạo cơ sở dữ liệu và bảng
   - Mở SQL Server Management Studio (SSMS) và kết nối đến máy chủ SQL Server của bạn.
   - Mở file `CreateDatabase.sql` và chạy toàn bộ nội dung trong SSMS để tạo các bảng cần thiết.

# Compile vào thư mục out và chạy ứng dụng

tao thu muc out neu chua co
```bash
    mkdir out
```
compile va chay
```bash
    javac -encoding UTF-8 -cp "lib/*" -d out database/*.java gui/*.java
    java -cp "out;lib/*" gui.MainApp
```