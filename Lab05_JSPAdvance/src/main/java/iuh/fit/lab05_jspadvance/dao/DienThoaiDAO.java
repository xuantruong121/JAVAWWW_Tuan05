package iuh.fit.lab05_jspadvance.dao;

import iuh.fit.lab05_jspadvance.model.DienThoai;

import java.sql.SQLException;
import java.util.List;

public interface DienThoaiDAO {
    public List<DienThoai> getAllDienThoai() throws SQLException;

    public boolean addDienThoai(DienThoai dt) throws SQLException;

    public boolean deleteDienThoai(int id) throws SQLException;

    public List<DienThoai> search(Integer mancc, String tenncc, String diachi, String sodt) throws SQLException;

}
