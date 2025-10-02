<%@ page import="java.util.List" %>
<%@ page import="iuh.fit.lab05_jspadvance.model.NhaCungCap" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Them Dien Thoai</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
        }

        h3 {
            margin-bottom: 10px;
        }

        a {
            text-decoration: none;
            color: #007bff;
            margin-right: 10px;
        }

        a:hover {
            text-decoration: underline;
        }

        form {
            margin-bottom: 20px;
            padding: 15px;
            background: #f9f9f9;
            border: 1px solid #ddd;
            border-radius: 6px;
            width: 400px;
        }

        form label {
            display: inline-block;
            width: 120px;
            font-weight: bold;
            margin-bottom: 5px;
        }

        form input[type="text"], form select {
            width: 220px;
            padding: 5px;
            margin-bottom: 10px;
            border: 1px solid #ccc;
            border-radius: 4px;
        }

        form button[type="submit"] {
            background-color: #28a745;
            color: #fff;
            padding: 6px 12px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<div>
    <h3>Thêm Điện Thoại</h3>
    <form action="DienThoaiFormServlet" method="post" enctype="multipart/form-data">
        <input type="hidden" name="action" value="add"/>

        <label for="tendt">Tên điện thoại:</label>
        <input type="text" id="tendt" name="tendt" required/><br/>

        <label for="namsanxuat">Năm sản xuất:</label>
        <input type="text" id="namsanxuat" name="namsanxuat"
               pattern="\d{4}" title="Vui lòng nhập năm gồm 4 chữ số" required/><br/>

        <label for="cauhinh">Cấu hình:</label>
        <input type="text" id="cauhinh" name="cauhinh"
               pattern=".{1,255}"
               title="Cấu hình không được vượt quá 255 ký tự"
               required/><br/>

        <label for="nhacungcap">Nhà cung cấp:</label>
        <%
            List<NhaCungCap> nhaCungCapList = (List<NhaCungCap>) request.getAttribute("nhaCungCapList");
            if (nhaCungCapList != null) {
        %>
        <select id="nhacungcap" name="nhacungcap" required>
            <% for (NhaCungCap ncc : nhaCungCapList) { %>
            <option value="<%= ncc.getMancc() %>"><%= ncc.getTennhacc() %>
            </option>
            <% } %>
        </select><br/>
        <% } %>

        <label for="hinhanh">Hình ảnh:</label>
        <input type="file" id="hinhanh" name="hinhanh" accept=".png, .jpg, .jpeg" required/><br/>

        <button type="submit">Thêm</button>
    </form>
    <a href="DanhSachDienThoaiNCCServlet">Quay Lại</a>
</div>
</body>
</html>
