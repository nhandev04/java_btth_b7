package service.impl;

import dto.DatabaseConnection;
import entity.PhongBan;
import service.PhongBanService;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PhongBanServiceImpl implements PhongBanService {

    @Override
    public List<PhongBan> getAll() {
        List<PhongBan> list = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT maPb, tenPb FROM PhongBan";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                String maPb = rs.getString("maPb");
                String tenPb = rs.getString("tenPb");
                list.add(new PhongBan(maPb, tenPb));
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
    public boolean them(PhongBan phongBan) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO PhongBan (maPb, tenPb) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, phongBan.getMaPb());
            pstmt.setString(2, phongBan.getTenPb());

            int result = pstmt.executeUpdate();
            pstmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm phòng ban: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    @Override
    public boolean sua(PhongBan phongBan) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "UPDATE PhongBan SET tenPb = ? WHERE maPb = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, phongBan.getTenPb());
            pstmt.setString(2, phongBan.getMaPb());

            int result = pstmt.executeUpdate();
            pstmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật phòng ban: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    @Override
    public boolean xoa(String maPb) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "DELETE FROM PhongBan WHERE maPb = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, maPb);

            int result = pstmt.executeUpdate();
            pstmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa phòng ban: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }
}
