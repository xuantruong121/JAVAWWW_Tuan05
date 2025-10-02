package iuh.fit.lab05_jspadvance.dao.Impl;

import iuh.fit.lab05_jspadvance.dao.DienThoaiDAO;
import iuh.fit.lab05_jspadvance.model.DienThoai;
import iuh.fit.lab05_jspadvance.model.NhaCungCap;
import iuh.fit.lab05_jspadvance.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DienThoaiDAOImpl implements DienThoaiDAO {

    @Override
    public List<DienThoai> getAllDienThoai() throws SQLException {
        List<DienThoai> list = new ArrayList<>();
        String sql = "SELECT d.madt, d.tendt, d.namsanxuat, d.cauhinh, d.hinhanh, " +
                "n.mancc, n.tennhacc, n.diachi, n.sodienthoai " +
                "FROM DienThoai d " +
                "JOIN NhaCungCap n ON d.mancc = n.mancc";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                NhaCungCap ncc = new NhaCungCap(
                        rs.getInt("mancc"),
                        rs.getString("tennhacc"),
                        rs.getString("diachi"),
                        rs.getString("sodienthoai")
                );

                DienThoai dt = new DienThoai(
                        rs.getInt("madt"),
                        rs.getString("tendt"),
                        rs.getString("namsanxuat"),
                        rs.getString("cauhinh"),
                        ncc,
                        rs.getString("hinhanh")
                );
                list.add(dt);
            }
        }
        return list;
    }

    @Override
    public boolean addDienThoai(DienThoai dt) throws SQLException {
        String sql = "INSERT INTO DienThoai(tendt, namsanxuat, cauhinh, mancc, hinhanh) " +
                "VALUES(?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dt.getTendt());
            ps.setString(2, dt.getNamsanxuat());
            ps.setString(3, dt.getCauhinh());
            ps.setInt(4, dt.getNcc().getMancc());
            ps.setString(5, dt.getHinhanh());
            int rowsInserted = ps.executeUpdate();
            return rowsInserted > 0;
        }
    }

    @Override
    public boolean deleteDienThoai(int id) throws SQLException {
        String sql = "DELETE FROM DienThoai WHERE madt = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rowsDeleted = ps.executeUpdate();
            return rowsDeleted > 0;
        }
    }

    @Override
    public List<DienThoai> search(Integer mancc, String tenncc, String diachi, String sodt) throws SQLException {
        List<DienThoai> list = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
                "SELECT d.madt, d.tendt, d.namsanxuat, d.cauhinh, d.hinhanh, " +
                        "n.mancc, n.tennhacc, n.diachi, n.sodienthoai " +
                        "FROM DienThoai d " +
                        "JOIN NhaCungCap n ON d.mancc = n.mancc " +
                        "WHERE 1=1"
        );

        List<Object> params = new ArrayList<>();

        if (mancc != null) {
            sql.append(" AND n.mancc = ?");
            params.add(mancc);
        }
        if (tenncc != null && !tenncc.trim().isEmpty()) {
            sql.append(" AND n.tennhacc LIKE ?");
            params.add("%" + tenncc.trim() + "%");
        }
        if (diachi != null && !diachi.trim().isEmpty()) {
            sql.append(" AND n.diachi LIKE ?");
            params.add("%" + diachi.trim() + "%");
        }
        if (sodt != null && !sodt.trim().isEmpty()) {
            sql.append(" AND n.sodienthoai LIKE ?");
            params.add("%" + sodt.trim() + "%");
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                NhaCungCap ncc = new NhaCungCap(
                        rs.getInt("mancc"),
                        rs.getString("tennhacc"),
                        rs.getString("diachi"),
                        rs.getString("sodienthoai")
                );

                DienThoai dt = new DienThoai(
                        rs.getInt("madt"),
                        rs.getString("tendt"),
                        rs.getString("namsanxuat"),
                        rs.getString("cauhinh"),
                        ncc,
                        rs.getString("hinhanh")
                );

                list.add(dt);
            }
        }

        return list;
    }
}
