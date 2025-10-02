package iuh.fit.lab05_jspadvance.controller;

import iuh.fit.lab05_jspadvance.dao.Impl.DienThoaiDAOImpl;
import iuh.fit.lab05_jspadvance.dao.Impl.NhaCungCapDAOImpl;
import iuh.fit.lab05_jspadvance.model.DienThoai;
import iuh.fit.lab05_jspadvance.model.NhaCungCap;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/DienThoaiFormServlet")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024, // 1MB
        maxFileSize = 1024 * 1024 * 5,   // 5MB
        maxRequestSize = 1024 * 1024 * 10 // 10MB
)
public class DienThoaiFormServlet extends HttpServlet {

    private DienThoaiDAOImpl dtDao = new DienThoaiDAOImpl();
    private NhaCungCapDAOImpl nccDao = new NhaCungCapDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            // Lấy danh sách NCC
            List<NhaCungCap> nhaCungCapList = nccDao.getAllNhaCungCap();

            // Gửi danh sách sang JSP
            req.setAttribute("nhaCungCapList", nhaCungCapList);

            // Forward tới trang thêm điện thoại
            req.getRequestDispatcher("DienThoaiForm.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String action = req.getParameter("action");
            if ("add".equals(action)) {
                String tendt = req.getParameter("tendt");
                String namsx = req.getParameter("namsanxuat");
                String cauhinh = req.getParameter("cauhinh");
                int nccId = Integer.parseInt(req.getParameter("nhacungcap"));
                NhaCungCap ncc = nccDao.getNhaCungCapById(nccId);

                // Lấy file upload
                Part filePart = req.getPart("hinhanh");
                String fileName = filePart.getSubmittedFileName();

                // Kiểm tra định dạng
                if (!fileName.endsWith(".png") && !fileName.endsWith(".jpg") && !fileName.endsWith(".jpeg")) {
                    throw new ServletException("File không hợp lệ. Chỉ chấp nhận PNG, JPG, JPEG");
                }

                // Lưu file vào thư mục server (ví dụ: /uploads)
                String uploadPath = getServletContext().getRealPath("") + "uploads";
                java.io.File uploadDir = new java.io.File(uploadPath);
                if (!uploadDir.exists()) uploadDir.mkdir();

                filePart.write(uploadPath + java.io.File.separator + fileName);

                // Lưu đường dẫn vào DB
                String hinhanh = "uploads/" + fileName;

                DienThoai dt = new DienThoai(tendt, namsx, cauhinh, ncc, hinhanh);
                dtDao.addDienThoai(dt);
            }
            resp.sendRedirect("DanhSachDienThoaiNCCServlet");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
