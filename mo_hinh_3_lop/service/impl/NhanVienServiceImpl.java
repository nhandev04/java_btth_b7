package service.impl;

import dto.DatabaseConnection;
import entity.NhanVien;
import service.NhanVienService;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NhanVienServiceImpl implements NhanVienService {

    @Override
    public List<NhanVien> getAll() {
        List<NhanVien> list = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT maNv, hoTen, chucVu FROM NhanVien";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                String maNv = rs.getString("maNv");
                String hoTen = rs.getString("hoTen");
                String chucVu = rs.getString("chucVu");
                list.add(new NhanVien(maNv, hoTen, chucVu));
            }

            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.err.println("Lỗi khi tải dữ liệu: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return list;
    }

    @Override
    public boolean them(NhanVien nhanVien) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO NhanVien (maNv, hoTen, chucVu) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, nhanVien.getMaNv());
            pstmt.setString(2, nhanVien.getHoTen());
            pstmt.setString(3, nhanVien.getChucVu());

            int result = pstmt.executeUpdate();
            pstmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm nhân viên: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    @Override
    public boolean sua(NhanVien nhanVien) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "UPDATE NhanVien SET hoTen = ?, chucVu = ? WHERE maNv = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, nhanVien.getHoTen());
            pstmt.setString(2, nhanVien.getChucVu());
            pstmt.setString(3, nhanVien.getMaNv());

            int result = pstmt.executeUpdate();
            pstmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật nhân viên: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    @Override
    public boolean xoa(String maNv) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "DELETE FROM NhanVien WHERE maNv = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, maNv);

            int result = pstmt.executeUpdate();
            pstmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa nhân viên: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }
}
