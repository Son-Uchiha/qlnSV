package dao;

import model.PhanCong;
import model.SinhVien;
import model.BaiTapNhom;
import java.sql.*;
import java.time.LocalDate;
import java.util.*;

public class PhanCongDAO {
    public static void insert(PhanCong pc) throws SQLException {
        String sql = "INSERT INTO PhanCong(maSV, maBT, ngayThamGia, viTriCongViec) VALUES (?,?,?,?)";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, pc.getMaSV());
            ps.setInt(2, pc.getMaBT());
            ps.setDate(3, java.sql.Date.valueOf(pc.getNgayThamGia()));
            ps.setString(4, pc.getViTriCongViec());
            ps.executeUpdate();
        }
    }

    public static List<String[]> findAllJoined() {
        String sql = "SELECT pc.id, sv.hoTen, bt.tenBT, pc.ngayThamGia, pc.viTriCongViec " +
                "FROM PhanCong pc JOIN SinhVien sv ON pc.maSV=sv.maSV " +
                "JOIN BaiTapNhom bt ON pc.maBT=bt.maBT ORDER BY pc.id DESC";
        List<String[]> out = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
                Statement st = c.createStatement();
                ResultSet rs = st.executeQuery(sql)) {
            while (rs.next())
                out.add(new String[] {
                        String.valueOf(rs.getInt(1)), rs.getString(2), rs.getString(3), String.valueOf(rs.getDate(4)),
                        rs.getString(5)
                });
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return out;
    }

    public static List<String[]> searchByNameOrDate(String hoTenLike, LocalDate ngay) {
        String sql = "SELECT pc.id, sv.hoTen, bt.tenBT, pc.ngayThamGia, pc.viTriCongViec " +
                "FROM PhanCong pc JOIN SinhVien sv ON pc.maSV=sv.maSV " +
                "JOIN BaiTapNhom bt ON pc.maBT=bt.maBT " +
                "WHERE (? IS NULL OR sv.hoTen LIKE ?) AND (? IS NULL OR pc.ngayThamGia = ?) ORDER BY pc.id DESC";
        List<String[]> out = new ArrayList<>();
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            String like = (hoTenLike == null || hoTenLike.isBlank()) ? null : "%" + hoTenLike.trim() + "%";
            java.sql.Date d = (ngay == null) ? null : java.sql.Date.valueOf(ngay);
            ps.setObject(1, like);
            ps.setObject(2, like);
            ps.setObject(3, d);
            ps.setObject(4, d);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next())
                    out.add(new String[] {
                            String.valueOf(rs.getInt(1)), rs.getString(2), rs.getString(3),
                            String.valueOf(rs.getDate(4)), rs.getString(5)
                    });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return out;
    }

    public static List<String[]> filterByTaskAndStudent(Integer maBT, Integer maSV) {
        String sql = "SELECT pc.id, sv.hoTen, bt.tenBT, pc.ngayThamGia, pc.viTriCongViec " +
                "FROM PhanCong pc JOIN SinhVien sv ON pc.maSV=sv.maSV " +
                "JOIN BaiTapNhom bt ON pc.maBT=bt.maBT " +
                "WHERE (? IS NULL OR pc.maBT = ?) AND (? IS NULL OR pc.maSV = ?) ORDER BY pc.id DESC";
        List<String[]> out = new ArrayList<>();
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setObject(1, maBT);
            ps.setObject(2, maBT);
            ps.setObject(3, maSV);
            ps.setObject(4, maSV);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next())
                    out.add(new String[] {
                            String.valueOf(rs.getInt(1)), rs.getString(2), rs.getString(3),
                            String.valueOf(rs.getDate(4)), rs.getString(5)
                    });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return out;
    }
}