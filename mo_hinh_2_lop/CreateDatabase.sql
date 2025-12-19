-- Script tạo database và bảng cho SQL Server
-- Database: java_btth_b7

-- Tạo database
CREATE DATABASE java_btth_b7;
GO

-- Sử dụng database
USE java_btth_b7;
GO

-- Tạo bảng PhongBan
CREATE TABLE PhongBan (
    maPb NVARCHAR (50) PRIMARY KEY,
    tenPb NVARCHAR (255) NOT NULL
);
GO

-- Tạo bảng NhanVien
CREATE TABLE NhanVien (
    maNv NVARCHAR (50) PRIMARY KEY,
    hoTen NVARCHAR (255) NOT NULL,
    chucVu NVARCHAR (255) NOT NULL
);
GO

-- Thêm dữ liệu mẫu cho PhongBan
INSERT INTO
    PhongBan (maPb, tenPb)
VALUES ('PB01', N'Phòng Kế toán'),
    ('PB02', N'Phòng Nhân sự'),
    ('PB03', N'Phòng Kinh doanh'),
    ('PB04', N'Phòng Kỹ thuật'),
    ('PB05', N'Phòng Hành chính');
GO

-- Thêm dữ liệu mẫu cho NhanVien
INSERT INTO
    NhanVien (maNv, hoTen, chucVu)
VALUES (
        'NV001',
        N'Nguyễn Văn A',
        N'Trưởng phòng'
    ),
    (
        'NV002',
        N'Trần Thị B',
        N'Nhân viên'
    ),
    (
        'NV003',
        N'Lê Văn C',
        N'Phó phòng'
    ),
    (
        'NV004',
        N'Phạm Thị D',
        N'Nhân viên'
    ),
    (
        'NV005',
        N'Hoàng Văn E',
        N'Nhân viên'
    );
GO