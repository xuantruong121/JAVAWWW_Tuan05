package iuh.fit.lab05_jspadvance.controller;

import iuh.fit.lab05_jspadvance.dao.Impl.DienThoaiDAOImpl;
import iuh.fit.lab05_jspadvance.dao.Impl.NhaCungCapDAOImpl;
import iuh.fit.lab05_jspadvance.model.DienThoai;
import iuh.fit.lab05_jspadvance.model.NhaCungCap;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/DanhSachDienThoaiNCCServlet")
public class DanhSachDienThoaiNCCServlet extends HttpServlet {

    private DienThoaiDAOImpl dtDao = new DienThoaiDAOImpl();
    private NhaCungCapDAOImpl nccDao = new NhaCungCapDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // Lấy danh sách điện thoại
            List<DienThoai> dsdt = dtDao.getAllDienThoai();

            // Lấy danh sách nhà cung cấp
            List<NhaCungCap> dsncc = nccDao.getAllNhaCungCap();

            // Truyền sang JSP
            request.setAttribute("listDienThoai", dsdt);
            request.setAttribute("dsncc", dsncc);

            request.getRequestDispatcher("DanhSachDienThoaiNCC.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            String manccParam = req.getParameter("mancc");
            String tenncc = req.getParameter("tenncc");
            String diachi = req.getParameter("diachi");
            String sodt = req.getParameter("sodt");

            Integer mancc = null;
            if (manccParam != null && !manccParam.isEmpty()) {
                mancc = Integer.parseInt(manccParam);
            }
            List<DienThoai> result = dtDao.search(mancc, tenncc, diachi, sodt);
            List<NhaCungCap> dsncc = nccDao.getAllNhaCungCap();
            req.setAttribute("listDienThoai", result);
            req.setAttribute("dsncc", dsncc);
            req.getRequestDispatcher("DanhSachDienThoaiNCC.jsp").forward(req, resp);
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException(e);
        }
    }
}
