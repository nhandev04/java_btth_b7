package database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PhongBan {
    private String maPb;
    private String tenPb;

    public PhongBan() {
    }

    public PhongBan(String maPb, String tenPb) {
        this.maPb = maPb;
        this.tenPb = tenPb;
    }

    public String getMaPb() {
        return maPb;
    }

    public void setMaPb(String maPb) {
        this.maPb = maPb;
    }

    public String getTenPb() {
        return tenPb;
    }

    public void setTenPb(String tenPb) {
        this.tenPb = tenPb;
    }

    @Override
    public String toString() {
        return "PhongBan{" +
                "maPb='" + maPb + '\'' +
                ", tenPb='" + tenPb + '\'' +
                '}';
    }

    public static List<PhongBan> getAll() {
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

    public boolean them() {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO PhongBan (maPb, tenPb) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, this.maPb);
            pstmt.setString(2, this.tenPb);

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

    public boolean sua() {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "UPDATE PhongBan SET tenPb = ? WHERE maPb = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, this.tenPb);
            pstmt.setString(2, this.maPb);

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

    public static boolean xoa(String maPb) {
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
