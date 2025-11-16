package dao;

import model.BaiTapNhom;
import java.sql.*;
import java.util.*;

public class BaiTapNhomDAO {
    public static List<BaiTapNhom> findAll() {
        List<BaiTapNhom> list = new ArrayList<>();
        String sql = "SELECT * FROM BaiTapNhom ORDER BY maBT";
        try (Connection c = DBConnection.getConnection();
                Statement st = c.createStatement();
                ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new BaiTapNhom(rs.getInt("maBT"), rs.getString("tenBT"), rs.getString("kieuBT"),
                        rs.getInt("tongThoiGian")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void insert(BaiTapNhom bt) {
        String sql = "INSERT INTO BaiTapNhom(tenBT, kieuBT, tongThoiGian) VALUES (?,?,?)";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, bt.getTenBT());
            ps.setString(2, bt.getKieuBT());
            ps.setInt(3, bt.getTongThoiGian());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void delete(int maBT) {
        String sql = "DELETE FROM BaiTapNhom WHERE maBT=?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, maBT);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}