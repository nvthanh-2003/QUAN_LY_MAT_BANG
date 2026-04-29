package org.example.quan_ly_mat_bang.DAO;

import org.example.quan_ly_mat_bang.Model.MatBang;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatBangDAO {
    private String jdbcURL = "jdbc:mysql://localhost:3306/tcomplex_db";
    private String jdbcUsername = "root";
    private String jdbcPassword = "123456";

    protected Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }

    public List<MatBang> getAll() {
        List<MatBang> list = new ArrayList<>();
        String sql = "SELECT * FROM mat_bang ORDER BY dien_tich ASC";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new MatBang(
                        rs.getString("ma_mat_bang"),
                        rs.getDouble("dien_tich"),
                        rs.getString("trang_thai"),
                        rs.getInt("tang"),
                        rs.getString("loai_mat_bang"),
                        rs.getDouble("gia_cho_thue"),
                        rs.getDate("ngay_bat_dau").toLocalDate(),
                        rs.getDate("ngay_ket_thuc").toLocalDate(),
                        rs.getString("mo_ta_chi_tiet")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void insert(MatBang mb) throws SQLException {
        String sql = "INSERT INTO mat_bang VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mb.getMaMatBang());
            ps.setDouble(2, mb.getDienTich());
            ps.setString(3, mb.getTrangThai());
            ps.setInt(4, mb.getTang());
            ps.setString(5, mb.getLoaiMatBang());
            ps.setDouble(6, mb.getGiaChoThue());
            ps.setDate(7, Date.valueOf(mb.getNgayBatDau()));
            ps.setDate(8, Date.valueOf(mb.getNgayKetThuc()));
            ps.setString(9, mb.getMoTaChiTiet());
            ps.executeUpdate();
        }
    }

    public void delete(String id) throws SQLException {
        String sql = "DELETE FROM mat_bang WHERE ma_mat_bang = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            ps.executeUpdate();
        }
    }

    public List<MatBang> search(String loai, String tang, String gia) {
        List<MatBang> list = new ArrayList<>();
        String sql = "SELECT * FROM mat_bang WHERE 1=1 ";

        if (loai != null && !loai.isEmpty()) sql += " AND loai_mat_bang LIKE ? ";
        if (tang != null && !tang.isEmpty()) sql += " AND tang = ? ";
        if (gia != null && !gia.isEmpty()) sql += " AND gia_cho_thue <= ? ";

        sql += " ORDER BY dien_tich ASC";

        try (Connection conn = getConnection()) {
            if (conn == null) {
                System.err.println("Kết nối CSDL thất bại!");
                return list;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                int index = 1;
                if (loai != null && !loai.isEmpty()) ps.setString(index++, "%" + loai + "%");
                if (tang != null && !tang.isEmpty()) ps.setInt(index++, Integer.parseInt(tang));
                if (gia != null && !gia.isEmpty()) ps.setDouble(index++, Double.parseDouble(gia));

                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    list.add(new MatBang(
                            rs.getString("ma_mat_bang"), rs.getDouble("dien_tich"),
                            rs.getString("trang_thai"), rs.getInt("tang"),
                            rs.getString("loai_mat_bang"), rs.getDouble("gia_cho_thue"),
                            rs.getDate("ngay_bat_dau").toLocalDate(),
                            rs.getDate("ngay_ket_thuc").toLocalDate(),
                            rs.getString("mo_ta_chi_tiet")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean exists(String maMatBang) {
        String sql = "SELECT 1 FROM mat_bang WHERE ma_mat_bang = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maMatBang);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }
}