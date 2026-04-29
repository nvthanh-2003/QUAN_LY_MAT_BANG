CREATE DATABASE tcomplex_db;
USE tcomplex_db;

CREATE TABLE mat_bang (
                          ma_mat_bang VARCHAR(10) PRIMARY KEY,
                          dien_tich DOUBLE NOT NULL,
                          trang_thai VARCHAR(20) NOT NULL,
                          tang INT NOT NULL,
                          loai_mat_bang VARCHAR(50) NOT NULL,
                          gia_cho_thue DOUBLE NOT NULL,
                          ngay_bat_dau DATE NOT NULL,
                          ngay_ket_thuc DATE NOT NULL,
                          mo_ta_chi_tiet TEXT
);

INSERT INTO mat_bang (ma_mat_bang, dien_tich, trang_thai, tang, loai_mat_bang, gia_cho_thue, ngay_bat_dau, ngay_ket_thuc, mo_ta_chi_tiet)
VALUES
    ('MB1-01-01', 50.5, 'Trống', 1, 'Văn phòng trọn gói', 15000000, '2026-01-01', '2027-01-01', 'Mặt bằng tầng trệt, gần cửa ra vào'),
    ('MB2-05-12', 25.0, 'Hạ tầng', 5, 'Văn phòng chia sẻ', 5000000, '2026-02-15', '2026-12-31', 'Không gian yên tĩnh cho startup'),
    ('MB3-10-05', 120.0, 'Đầy đủ', 10, 'Văn phòng trọn gói', 45000000, '2026-03-01', '2027-09-01', 'View toàn thành phố, đầy đủ nội thất'),
    ('MB1-02-08', 35.0, 'Trống', 2, 'Văn phòng chia sẻ', 8000000, '2026-01-10', '2026-08-10', 'Phòng họp chung hiện đại'),
    ('MB5-15-01', 200.0, 'Hạ tầng', 15, 'Văn phòng trọn gói', 70000000, '2026-05-01', '2028-05-01', 'Tầng thượng, không gian mở');