package iuh.fit.lab05_jspadvance.dao;

import iuh.fit.lab05_jspadvance.model.NhaCungCap;

import java.sql.SQLException;
import java.util.List;

public interface NhaCungCapDAO {
    public List<NhaCungCap> getAllNhaCungCap() throws SQLException;

    public NhaCungCap getNhaCungCapById(int id) throws SQLException;
}
