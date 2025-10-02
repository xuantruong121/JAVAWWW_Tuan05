<%@ page import="iuh.fit.lab05_jspadvance.model.DienThoai" %>
<%@ page import="java.util.List" %>
<%@ page import="iuh.fit.lab05_jspadvance.model.NhaCungCap" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Danh Sách Điện Thoại</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
        }

        h3, h4 {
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

        /* Style form */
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

        form button[type="submit"]:hover {
            background-color: #218838;
        }

        /* Style table */
        table {
            border-collapse: collapse;
            width: 100%;
            margin-top: 10px;
            font-size: 14px;
        }

        table th, table td {
            border: 1px solid #ddd;
            padding: 8px;
            text-align: left;
        }

        table th {
            background-color: #f2f2f2;
            font-weight: bold;
        }

        table tr:nth-child(even) {
            background-color: #fafafa;
        }

        table tr:hover {
            background-color: #f1f1f1;
        }
    </style>
</head>
<body>
<div style="text-align: center">
    <h3>FONGO HOMEPHONE</h3>
    <a href="DanhSachDienThoaiNCCServlet">Danh sách sản phẩm</a> |
    <a href="DienThoaiFormServlet">Thêm mới sản phẩm</a> |
    <a href="QuanLyFormServlet">Chức năng quản lý</a>
</div>
<hr/>
<div>
    <div>
        <h4>Tìm kiếm</h4>
        <form action="DanhSachDienThoaiNCCServlet" method="post">
            <label>Nhà cung cấp:</label>
            <select name="mancc">
                <option value="">--Chọn nhà cung cấp--</option>
                <%
                    List<NhaCungCap> dsncc = (List<NhaCungCap>) request.getAttribute("dsncc");
                    if (dsncc != null) {
                        for (NhaCungCap ncc : dsncc) {
                %>
                <option value="<%= ncc.getMancc() %>"><%= ncc.getTennhacc() %>
                </option>
                <% }
                } %>
            </select><br/>

            <label>Tên NCC:</label>
            <input type="text" name="tenncc"/><br/>

            <label>Địa chỉ:</label>
            <input type="text" name="diachi"/><br/>

            <label>Số điện thoại:</label>
            <input type="text" name="sodt"/><br/>

            <button type="submit">Tìm kiếm</button>
            <a href="DanhSachDienThoaiNCCServlet" style="margin-left: 10px">Reset</a>
        </form>
    </div>

    <table>
        <tbody>
        <%
            List<DienThoai> list = (List<DienThoai>) request.getAttribute("listDienThoai");
            if (list != null && !list.isEmpty()) {
                // Lấy danh sách NCC duy nhất
                java.util.Map<Integer, List<DienThoai>> map = new java.util.LinkedHashMap<>();
                for (DienThoai dt : list) {
                    int mancc = dt.getNcc().getMancc();
                    map.computeIfAbsent(mancc, k -> new java.util.ArrayList<>()).add(dt);
                }

                for (java.util.Map.Entry<Integer, List<DienThoai>> entry : map.entrySet()) {
                    NhaCungCap ncc = entry.getValue().get(0).getNcc();
        %>
        <h3>Nhà cung cấp: <%= ncc.getTennhacc() %> (Mã: <%= ncc.getMancc() %>)</h3>
        <p>Địa chỉ: <%= ncc.getDiachi() %>, SĐT: <%= ncc.getSodienthoai() %>
        </p>
        <table border="1" cellpadding="5" cellspacing="0" width="80%">
            <thead>
            <tr style="background:#f0f0f0;">
                <th>Mã ĐT</th>
                <th>Tên ĐT</th>
                <th>Năm SX</th>
                <th>Cấu hình</th>
                <th>Hình ảnh</th>
            </tr>
            </thead>
            <tbody>
            <%
                for (DienThoai dt : entry.getValue()) {
            %>
            <tr>
                <td><%= dt.getMadt() %>
                </td>
                <td><%= dt.getTendt() %>
                </td>
                <td><%= dt.getNamsanxuat() %>
                </td>
                <td><%= dt.getCauhinh() %>
                </td>
                <td><img src="<%= dt.getHinhanh() %>" width="120" alt="">
                </td>
            </tr>
            <%
                }
            %>
            </tbody>
        </table>
        <hr/>
        <%
                }
            }
        %>
        </tbody>
    </table>
</div>
</body>
</html>
