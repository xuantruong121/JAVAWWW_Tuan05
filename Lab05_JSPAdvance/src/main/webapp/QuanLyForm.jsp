<%@ page import="iuh.fit.lab05_jspadvance.model.DienThoai" %>
<%@ page import="java.util.List" %><%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 10/1/2025
  Time: 11:58 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Quan ly DS Dien Thoai (Xoa)</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
        }

        h3 {
            margin-bottom: 10px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }

        table, th, td {
            border: 1px solid #ddd;
        }

        th, td {
            padding: 8px;
            text-align: left;
        }

        th {
            background-color: #f2f2f2;
        }

        img {
            max-width: 100px;
            height: auto;
        }

        button {
            background-color: #dc3545;
            color: white;
            border: none;
            padding: 6px 12px;
            cursor: pointer;
            border-radius: 4px;
        }

        button:hover {
            background-color: #c82333;
        }
    </style>
</head>
<body>
<div>
    <h3>Quan ly danh sach dien thoai</h3>
    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Ten dien thoai</th>
            <th>Nam san xuat</th>
            <th>Cau hinh</th>
            <th>Nha cung cap</th>
            <th>Hinh anh</th>
            <th>Hanh dong</th>
        </tr>
        </thead>
        <tbody>
        <% List<DienThoai> dsdt = (List<DienThoai>) request.getAttribute("dsdt");
            if (dsdt != null) {
                for (DienThoai dt : dsdt) { %>
        <tr>
            <td><%= dt.getMadt() %>
            </td>
            <td><%= dt.getTendt() %>
            </td>
            <td><%= dt.getNamsanxuat() %>
            </td>
            <td><%= dt.getCauhinh() %>
            </td>
            <td><%= dt.getNcc().getTennhacc() %>
            </td>
            <td><img src="<%= dt.getHinhanh() %>" width="120" alt="">
            </td>
            <td>
                <form action="QuanLyFormServlet" method="post" style="display:inline;">
                    <input type="hidden" name="id" value="<%= dt.getMadt() %>"/>
                    <button type="submit" onclick="return confirm('Bạn có chắc muốn xóa điện thoại này?')">Xóa</button>
                </form>
            </td>
        </tr>
        <% }
        } else { %>
        <tr>
            <td colspan="4">Không có điện thoại nào.</td>
        </tr>
        <% } %>
        </tbody>
    </table>
    <a href="DanhSachDienThoaiNCCServlet">Quay Lại</a>
</div>
</body>
</html>
