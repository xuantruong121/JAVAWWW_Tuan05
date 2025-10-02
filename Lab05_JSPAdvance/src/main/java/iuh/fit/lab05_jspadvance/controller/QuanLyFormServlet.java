package iuh.fit.lab05_jspadvance.controller;

import iuh.fit.lab05_jspadvance.dao.Impl.DienThoaiDAOImpl;
import iuh.fit.lab05_jspadvance.dao.Impl.NhaCungCapDAOImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/QuanLyFormServlet")
public class QuanLyFormServlet extends HttpServlet {

    private DienThoaiDAOImpl dtDao = new DienThoaiDAOImpl();
    private NhaCungCapDAOImpl nccDao = new NhaCungCapDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            // Lấy danh sách NCC
            req.setAttribute("dsdt", dtDao.getAllDienThoai());
            // Forward tới trang thêm điện thoại
            req.getRequestDispatcher("QuanLyForm.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            dtDao.deleteDienThoai(id);
            // Sau khi xóa xong, quay lại danh sách
            resp.sendRedirect("QuanLyFormServlet");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
