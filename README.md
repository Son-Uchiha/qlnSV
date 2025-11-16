# 📘 **QUẢN LÝ NHÓM SINH VIÊN – Java Swing + MySQL**

Dự án này hiện thực bài toán _Quản lý Nhóm Sinh viên_ bằng **Java Swing (JFrame)** và **MySQL**, bao gồm 3 phần chính:

- **Quản lý Sinh viên**
- **Quản lý Bài tập nhóm**
- **Quản lý Phân công** (gán sinh viên vào bài tập, tìm kiếm & lọc)

---

# 📁 **1. Cấu trúc thư mục**

```
project/
│
├── database/
│   └── setup_mysql.sql
│
├── lib/
│   └── mysql-connector-j-9.5.0.jar
│
├── src/
│   ├── dao/
│   │   ├── BaiTapNhomDAO.java
│   │   ├── DBConnection.java
│   │   ├── PhanCongDAO.java
│   │   └── SinhVienDAO.java
│   │
│   ├── model/
│   │   ├── BaiTapNhom.java
│   │   ├── PhanCong.java
│   │   └── SinhVien.java
│   │
│   ├── ui/
│   │   ├── BaiTapNhomPanel.java
│   │   ├── PhanCongPanel.java
│   │   ├── SinhVienPanel.java
│   │   └── MainFrame.java
│
└── README.md
```

---

# 🗄️ **2. Cơ sở dữ liệu**

File SQL: `database/setup_mysql.sql`

Gồm 3 bảng:

### **SinhVien**

| Cột       | Kiểu               | Ghi chú                 |
| --------- | ------------------ | ----------------------- |
| maSV      | INT AUTO_INCREMENT | Mã sinh viên (5 chữ số) |
| hoTen     | VARCHAR(100)       |                         |
| dienThoai | VARCHAR(20)        |                         |
| lop       | VARCHAR(20)        |                         |

---

### **BaiTapNhom**

| Cột          | Kiểu                                   | Ghi chú               |
| ------------ | -------------------------------------- | --------------------- |
| maBT         | INT AUTO_INCREMENT                     | Mã bài tập (3 chữ số) |
| tenBT        | VARCHAR(100)                           | Tên bài tập           |
| kieuBT       | ENUM('BT nhỏ','BT lớn','BT chuyên đề') | Kiểu bài tập          |
| tongThoiGian | INT                                    | Số ngày thực hiện     |

---

### **PhanCong**

| Cột           | Kiểu               | Ghi chú         |
| ------------- | ------------------ | --------------- |
| id            | INT AUTO_INCREMENT | ID phân công    |
| maSV          | INT                | FK → SinhVien   |
| maBT          | INT                | FK → BaiTapNhom |
| ngayThamGia   | DATE               |                 |
| viTriCongViec | VARCHAR(100)       |                 |

**Ràng buộc:**

- Một sinh viên **không được trùng phân công** với cùng bài tập + cùng vị trí.

---

# 🧩 **3. Chức năng của ứng dụng**

### ✔ **1. Bài tập nhóm**

- Thêm bài tập
- Xoá bài tập
- Hiển thị danh sách bài tập
- Các trường: tên bài tập, kiểu BT, tổng thời gian

---

### ✔ **2. Sinh viên**

- Thêm sinh viên
- Sửa sinh viên
- Tìm kiếm theo tên
- Hiển thị danh sách sinh viên

---

### ✔ **3. Phân công**

- Chọn **Sinh viên**, **Bài tập**, **Ngày tham gia**, **Vị trí**
- Thêm phân công
- Tìm theo:

  - Họ tên (LIKE)
  - Ngày tham gia

- Lọc theo:

  - Bài tập (JComboBox)
  - Sinh viên (JComboBox)

- Hiển thị danh sách phân công (JOIN 3 bảng)

---

# 🖥️ **4. Cách chạy**

### **Bước 1 — Cài đặt MySQL**

Chạy file:

```
database/setup_mysql.sql
```

### **Bước 2 — Thêm thư viện JDBC**

Import file:

```
lib/mysql-connector-j-9.5.0.jar
```

vào classpath của Java.

### **Bước 3 — Cấu hình DBConnection.java**

Sửa theo MySQL máy bạn:

```java
private static final String URL = "jdbc:mysql://localhost:3306/qlnhomsv";
private static final String USER = "root";
private static final String PASS = "";
```

---

# 🎬 **5. Chạy chương trình**

Chạy file:

```
src/ui/MainFrame.java
```

Ứng dụng sẽ bật lên giao diện gồm 3 tab:

```
[ Bài tập nhóm ] [ Sinh viên ] [ Phân công ]
```

---

# 🛠️ **6. Công nghệ sử dụng**

- Java Swing (JPanel, JTable, JComboBox…)
- JDBC + MySQL
- Mô hình tách lớp:

  - `model/`
  - `dao/`
  - `ui/`

---

# 📌 **7. Ghi chú**

- Tất cả file Java đều có package tương ứng (`dao`, `model`, `ui`).
- Bắt buộc đặt đúng thư mục y như cấu trúc.
- Nếu báo lỗi package mismatch → do file đặt sai folder.

---

# 💬 **8. Tác giả**

Sinh viên thực hiện: **Nguyễn Duy Sơn – PTIT**
Bài tập môn: _Lập trình Java – Quản lý nhóm sinh viên_

---
