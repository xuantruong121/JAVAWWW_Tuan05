package iuh.fit.lab05_jspadvance.dao.Impl;

import iuh.fit.lab05_jspadvance.dao.NhaCungCapDAO;
import iuh.fit.lab05_jspadvance.model.NhaCungCap;
import iuh.fit.lab05_jspadvance.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NhaCungCapDAOImpl implements NhaCungCapDAO {

    @Override
    public List<NhaCungCap> getAllNhaCungCap() throws SQLException {
        List<NhaCungCap> list = new ArrayList<>();
        String sql = "SELECT * FROM NhaCungCap";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                NhaCungCap ncc = new NhaCungCap(rs.getInt("mancc"), rs.getString("tennhacc"),
                        rs.getString("diachi"), rs.getString("sodienthoai"));
                list.add(ncc);
            }
        }
        return list;
    }

    @Override
    public NhaCungCap getNhaCungCapById(int id) throws SQLException {
        String sql = "SELECT * FROM NhaCungCap WHERE mancc = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    NhaCungCap ncc = new NhaCungCap(rs.getInt("mancc"), rs.getString("tennhacc"),
                            rs.getString("diachi"), rs.getString("sodienthoai"));
                    return ncc;
                }
            }
        }
        return null;
    }

}
