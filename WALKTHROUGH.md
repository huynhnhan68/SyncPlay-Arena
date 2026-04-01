# Hướng dẫn Cài đặt & Sử dụng Dự án (WALKTHROUGH)

Dự án đã được chuyển đổi từ SQL Server sang MySQL (Laragon) và tích hợp bộ dữ liệu mẫu đầy đủ cùng ảnh minh họa cao cấp.

## 1. Thành phần Dự án
- **Backend**: Spring Boot (Java 17+, Maven).
- **Frontend**: React + Vite (Node.js).
- **Database**: MySQL (Laragon / phpMyAdmin).
- **Assets**: 
    - `Resources/GameImages/`: Thư mục lưu trữ gốc các ảnh bìa game.
    - `Backend/src/main/resources/static/uploads/`: Thư mục chứa ảnh để Server hiển thị lên Web.

## 2. Các bước Thiết lập (Setup Steps)

### Bước 1: Thiết lập Database trên phpMyAdmin
1. **Khởi động Laragon**: Đảm bảo Apache và MySQL đã ở trạng thái **Started**.
2. **Tạo Database**: 
   - Truy cập `http://localhost/phpmyadmin`.
   - Tạo database mới tên là: `StreamTest` (Collation: `utf8mb4_unicode_ci`).
3. **Nhập dữ liệu (Import SQL)**:
   - Nhấn vào database `StreamTest` vừa tạo.
   - Chọn tab **SQL**.
   - Mở file `Backend/mysql_schema.sql` trong dự án, copy toàn bộ nội dung và dán vào ô SQL trong phpMyAdmin.
   - Nhấn **Go** để thực thi. 
   - *Lưu ý: Bộ dữ liệu này đã bao gồm Roles, Users (admin, user1), Games, Genres (English) và Coins.*

### Bước 2: Chạy Backend (Spring Boot)
1. Mở Terminal (CMD hoặc PowerShell) tại thư mục: `Backend`.
2. Chạy lệnh:
   ```powershell
   .\mvnw.cmd spring-boot:run
   ```
3. Đợi cho đến khi thấy dòng chữ `Started DoAnJ2EEApplication`.
   - **Tài khoản test**: 
     - Email: `admin@example.com` (hoặc `user1@example.com`).
     - Mật khẩu: `password`.

### Bước 3: Chạy Frontend (React)
1. Mở một Terminal mới tại thư mục: `frontend-projectj2ee`.
2. Chạy lệnh cài đặt (chỉ cần làm 1 lần):
   ```powershell
   npm install
   ```
3. Chạy lệnh khởi động:
   ```powershell
   npm run dev
   ```
4. Truy cập Web tại địa chỉ: `http://localhost:5173`.

## 3. Quản lý Ảnh Game (Assets Management)
- Nếu bạn muốn thay đổi ảnh game, hãy paste ảnh vào `Backend/src/main/resources/static/uploads/`.
- Sau đó cập nhật đường dẫn trong database (cột `ThumbnailUrl`).
- **Quan trọng**: Mỗi khi thêm ảnh mới vào thư mục `static`, bạn cần **Restart Backend** để Spring Boot nhận diện file mới.

## 4. Tài khoản Đăng nhập mẫu
| Role | Email | Password |
| :--- | :--- | :--- |
| **Admin** | `admin@example.com` | `password` |
| **User** | `user1@example.com` | `password` |

---
