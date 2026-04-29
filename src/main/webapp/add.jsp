<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Thêm mới mặt bằng</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="card shadow">
                <div class="card-header bg-success text-white">
                    <h4 class="mb-0">Thêm mới mặt bằng cho thuê</h4>
                </div>
                <div class="card-body">
                    <c:if test="${not empty error}">
                        <div class="alert alert-danger">${error}</div>
                    </c:if>

                    <form action="matbang" method="post" class="row g-3">
                        <input type="hidden" name="action" value="add">

                        <div class="col-md-6">
                            <label class="form-label">Mã mặt bằng (*)</label>
                            <input type="text" name="maMatBang" class="form-control" required
                                   pattern="[A-Z0-9]{3}-[A-Z0-9]{2}-[A-Z0-9]{2}"
                                   title="Định dạng đúng: XXX-XX-XX" placeholder="Ví dụ: MB1-01-01">
                        </div>

                        <div class="col-md-6">
                            <label class="form-label">Diện tích (m2) (*)</label>
                            <input type="number" name="dienTich" class="form-control" required min="21">
                        </div>

                        <div class="col-md-6">
                            <label class="form-label">Trạng thái (*)</label>
                            <select name="trangThai" class="form-select" required>
                                <option value="Trống">Trống</option>
                                <option value="Hạ tầng">Hạ tầng</option>
                                <option value="Đầy đủ">Đầy đủ</option>
                            </select>
                        </div>

                        <div class="col-md-6">
                            <label class="form-label">Tầng (*)</label>
                            <input type="number" name="tang" class="form-control" required min="1" max="15">
                        </div>

                        <div class="col-md-6">
                            <label class="form-label">Loại mặt bằng (*)</label>
                            <select name="loaiMatBang" class="form-select" required>
                                <option value="Văn phòng chia sẻ">Văn phòng chia sẻ</option>
                                <option value="Văn phòng trọn gói">Văn phòng trọn gói</option>
                            </select>
                        </div>

                        <div class="col-md-6">
                            <label class="form-label">Giá cho thuê (VNĐ) (*)</label>
                            <input type="number" name="giaChoThue" class="form-control" required min="1000001">
                        </div>

                        <div class="col-md-6">
                            <label class="form-label">Ngày bắt đầu (*)</label>
                            <input type="date" name="ngayBatDau" class="form-control" required>
                        </div>

                        <div class="col-md-6">
                            <label class="form-label">Ngày kết thúc (*)</label>
                            <input type="date" name="ngayKetThuc" class="form-control" required>
                        </div>

                        <div class="col-12">
                            <label class="form-label">Mô tả chi tiết</label>
                            <textarea name="moTaChiTiet" class="form-control" rows="3"></textarea>
                        </div>

                        <div class="col-12 text-center mt-4">
                            <button type="submit" class="btn btn-success px-4">Lưu</button>
                            <a href="matbang?action=list" class="btn btn-secondary px-4">Hủy</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>