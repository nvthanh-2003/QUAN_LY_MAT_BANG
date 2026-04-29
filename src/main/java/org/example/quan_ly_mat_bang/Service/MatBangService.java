package org.example.quan_ly_mat_bang.Service;

import org.example.quan_ly_mat_bang.DAO.MatBangDAO;
import org.example.quan_ly_mat_bang.Model.MatBang;
import java.time.temporal.ChronoUnit;
import java.sql.SQLException;

public class MatBangService {
    private MatBangDAO dao = new MatBangDAO();

    public String save(MatBang mb) {
        if (dao.exists(mb.getMaMatBang())) {
            return "Mã mặt bằng vừa thêm đã tồn tại";
        }

        // 2. Kiểm tra khoảng cách ngày (Ít nhất 6 tháng)
        long months = ChronoUnit.MONTHS.between(mb.getNgayBatDau(), mb.getNgayKetThuc());
        if (months < 6) {
            return "Ngày bắt đầu phải nhỏ hơn ngày kết thúc ít nhất là 6 tháng";
        }

        try {
            dao.insert(mb);
            return "success";
        } catch (SQLException e) {
            e.printStackTrace();
            return "Lỗi hệ thống khi thêm dữ liệu";
        }
    }
}