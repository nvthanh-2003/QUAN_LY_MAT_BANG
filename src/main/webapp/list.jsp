<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<fmt:formatDate value="${mb.ngayBatDau}" pattern="dd/MM/yyyy" />
<!DOCTYPE html>
<html>
<head>
    <title>Danh sách mặt bằng - TComplex</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-4">
    <h2 class="text-center mb-4">Quản lý mặt bằng cho thuê TComplex</h2>

    <div class="card mb-4 shadow-sm">
        <div class="card-body">
            <form action="matbang" method="get" class="row g-3">
                <input type="hidden" name="action" value="search">
                <div class="col-md-3">
                    <label class="form-label">Loại mặt bằng</label>
                    <select name="loaiMatBang" class="form-select">
                        <option value="">-- Tất cả --</option>
                        <option value="Văn phòng chia sẻ">Văn phòng chia sẻ</option>
                        <option value="Văn phòng trọn gói">Văn phòng trọn gói</option>
                    </select>
                </div>
                <div class="col-md-2">
                    <label class="form-label">Tầng</label>
                    <input type="number" name="tang" class="form-control" placeholder="Ví dụ: 5">
                </div>
                <div class="col-md-3">
                    <label class="form-label">Giá cho thuê tối đa</label>
                    <input type="number" name="gia" class="form-control" placeholder="VNĐ">
                </div>
                <div class="col-md-4 d-flex align-items-end">
                    <button type="submit" class="btn btn-primary me-2">Tìm kiếm</button>
                    <a href="matbang?action=add_form" class="btn btn-success">Thêm mới mặt bằng</a>
                </div>
            </form>
        </div>
    </div>

    <div class="table-responsive">
        <table class="table table-bordered table-striped align-middle bg-white">
            <thead class="table-dark">
            <tr>
                <th>Mã MB</th>
                <th>Diện tích (m2)</th>
                <th>Trạng thái</th>
                <th>Tầng</th>
                <th>Loại văn phòng</th>
                <th>Giá cho thuê (VNĐ)</th>
                <th>Ngày bắt đầu</th>
                <th>Ngày kết thúc</th>
                <th>Thao tác</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="mb" items="${list}">
                <tr>
                    <td>${mb.maMatBang}</td>
                    <td>${mb.dienTich}</td>
                    <td><span class="badge ${mb.trangThai == 'Trống' ? 'bg-success' : 'bg-warning text-dark'}">${mb.trangThai}</span></td>
                    <td>${mb.tang}</td>
                    <td>${mb.loaiMatBang}</td>
                    <td>
                        <fmt:formatNumber value="${mb.giaChoThue}" type="number" groupingUsed="true" /> VNĐ
                    </td>
                    <td>${mb.ngayBatDau}</td>
                    <td>${mb.ngayKetThuc}</td>
                    <td>
                        <button onclick="confirmDelete('${mb.maMatBang}')" class="btn btn-danger btn-sm">Xóa</button>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<script>
    function confirmDelete(id) {
        if (confirm("Bạn có chắc chắn muốn xóa mặt bằng với mã số " + id + " không?")) {
            window.location.href = "matbang?action=delete&id=" + id;
        }
    }
</script>
</body>
</html>