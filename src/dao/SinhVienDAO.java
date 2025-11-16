package dao;

import model.SinhVien;
import java.sql.*;
import java.util.*;
import java.util.stream.*;

public class SinhVienDAO {
    public static List<SinhVien> findAll() {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SinhVien ORDER BY maSV";
        try (Connection c = DBConnection.getConnection();
                Statement st = c.createStatement();
                ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new SinhVien(rs.getInt("maSV"), rs.getString("hoTen"), rs.getString("dienThoai"),
                        rs.getString("lop")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void insert(SinhVien sv) {
        String sql = "INSERT INTO SinhVien(hoTen, dienThoai, lop) VALUES (?,?,?)";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, sv.getHoTen());
            ps.setString(2, sv.getDienThoai());
            ps.setString(3, sv.getLop());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void update(SinhVien sv) {
        String sql = "UPDATE SinhVien SET hoTen=?, dienThoai=?, lop=? WHERE maSV=?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, sv.getHoTen());
            ps.setString(2, sv.getDienThoai());
            ps.setString(3, sv.getLop());
            ps.setInt(4, sv.getMaSV());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<SinhVien> searchByName(String keyword) {
        String k = "%" + keyword.trim() + "%";
        String sql = "SELECT * FROM SinhVien WHERE hoTen LIKE ? ORDER BY hoTen";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, k);
            try (ResultSet rs = ps.executeQuery()) {
                List<SinhVien> out = new ArrayList<>();
                while (rs.next())
                    out.add(new SinhVien(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4)));
                return out;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
}