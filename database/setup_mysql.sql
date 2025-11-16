-- Tạo CSDL và bảng
CREATE DATABASE IF NOT EXISTS qlnhomsv
CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE qlnhomsv;


DROP TABLE IF EXISTS PhanCong;
DROP TABLE IF EXISTS BaiTapNhom;
DROP TABLE IF EXISTS SinhVien;


CREATE TABLE SinhVien (
maSV INT AUTO_INCREMENT PRIMARY KEY, -- 5 chữ số tuỳ DB, tự tăng
hoTen VARCHAR(100) NOT NULL,
dienThoai VARCHAR(20),
lop VARCHAR(20)
);


CREATE TABLE BaiTapNhom (
maBT INT AUTO_INCREMENT PRIMARY KEY, -- 3 chữ số có thể SET AUTO_INCREMENT=100
tenBT VARCHAR(100) NOT NULL,
kieuBT ENUM('BT nhỏ','BT lớn','BT chuyên đề') NOT NULL,
tongThoiGian INT NOT NULL CHECK (tongThoiGian >= 0)
) AUTO_INCREMENT = 100; -- bắt đầu từ 100 cho cảm giác 3 chữ số


CREATE TABLE PhanCong (
id INT AUTO_INCREMENT PRIMARY KEY,
maSV INT NOT NULL,
maBT INT NOT NULL,
ngayThamGia DATE NOT NULL,
viTriCongViec VARCHAR(100) NOT NULL,
CONSTRAINT fk_pc_sv FOREIGN KEY (maSV) REFERENCES SinhVien(maSV) ON DELETE CASCADE,
CONSTRAINT fk_pc_bt FOREIGN KEY (maBT) REFERENCES BaiTapNhom(maBT) ON DELETE CASCADE,
CONSTRAINT uq_pc UNIQUE (maSV, maBT, viTriCongViec) -- Không trùng cùng bài + cùng vị trí
);


-- Dữ liệu mẫu
INSERT INTO SinhVien(hoTen, dienThoai, lop) VALUES
('Nguyễn An','0901','D23CQCN06-B'),
('Trần Bình','0902','D23CQCN06-B'),
('Lê Chi','0903','D23CQCN06-B');


INSERT INTO BaiTapNhom(tenBT, kieuBT, tongThoiGian) VALUES
('Quản lý thư viện', 'BT lớn', 30),
('Phân tích yêu cầu', 'BT nhỏ', 8),
('Đề tài chuyên đề Java', 'BT chuyên đề', 45);


INSERT INTO PhanCong(maSV, maBT, ngayThamGia, viTriCongViec) VALUES
(1, 100, '2025-11-10', 'Thiết kế DB'),
(2, 100, '2025-11-11', 'UI/UX'),
(3, 101, '2025-11-12', 'Viết tài liệu');