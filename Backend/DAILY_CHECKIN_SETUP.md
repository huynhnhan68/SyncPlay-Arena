# Hướng dẫn Setup Chức năng Điểm danh Hàng ngày

## 1. Database Setup

Chạy SQL script sau để tạo bảng DailyCheckins:

```sql
-- ========================
-- Daily Check-in System
-- ========================

-- Bảng DailyCheckins để lưu lịch sử điểm danh hàng ngày
CREATE TABLE DailyCheckins (
    CheckinID INT PRIMARY KEY IDENTITY,
    UserID INT NOT NULL,
    CheckinDate DATE NOT NULL,
    DayStreak INT NOT NULL, -- Số ngày liên tiếp điểm danh
    CoinReward INT NOT NULL, -- Số coin nhận được
    CreatedAt DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (UserID) REFERENCES Users(UserID),
    UNIQUE(UserID, CheckinDate) -- Mỗi user chỉ có thể điểm danh 1 lần/ngày
);

-- Index để tối ưu query
CREATE INDEX IX_DailyCheckins_UserID_CheckinDate ON DailyCheckins(UserID, CheckinDate);
CREATE INDEX IX_DailyCheckins_CheckinDate ON DailyCheckins(CheckinDate);
```

## 2. Features

### Chức năng chính:
- **Điểm danh hàng ngày**: User có thể điểm danh 1 lần/ngày
- **Coin reward tăng dần**: 
  - Ngày 1: 1,000 coin
  - Ngày 2: 2,000 coin
  - Ngày 3: 3,000 coin
  - ...
  - Ngày 7: 7,000 coin
  - Từ ngày 8 trở đi: 7,000 coin (không tăng nữa)

### UI/UX:
- Nút điểm danh trên header (icon calendar)
- Dialog hiển thị:
  - Thông tin điểm danh hiện tại
  - Bảng điểm danh 7 ngày
  - Lịch sử điểm danh
  - Nút điểm danh

### Backend APIs:
- `POST /api/user/daily-checkin/checkin?userID={id}` - Điểm danh
- `GET /api/user/daily-checkin/info?userID={id}` - Thông tin điểm danh
- `GET /api/user/daily-checkin/history?userID={id}` - Lịch sử điểm danh
- `GET /api/user/daily-checkin/can-checkin?userID={id}` - Kiểm tra có thể điểm danh không
- `GET /api/user/daily-checkin/current-streak?userID={id}` - Số ngày liên tiếp hiện tại
- `GET /api/user/daily-checkin/next-reward?userID={id}` - Coin reward ngày tiếp theo

## 3. Files đã tạo/cập nhật

### Backend:
- `src/main/java/com/WebSiteChoiGame/DoAnJ2EE/entity/DailyCheckin.java`
- `src/main/java/com/WebSiteChoiGame/DoAnJ2EE/repository/DailyCheckinRepository.java`
- `src/main/java/com/WebSiteChoiGame/DoAnJ2EE/dto/DailyCheckinDTO.java`
- `src/main/java/com/WebSiteChoiGame/DoAnJ2EE/service/DailyCheckinService.java`
- `src/main/java/com/WebSiteChoiGame/DoAnJ2EE/service/DailyCheckinServiceImpl.java`
- `src/main/java/com/WebSiteChoiGame/DoAnJ2EE/controller/DailyCheckinController.java`
- `src/main/java/com/WebSiteChoiGame/DoAnJ2EE/entity/User.java` (cập nhật)

### Frontend:
- `frontend/src/components/DailyCheckinDialog.jsx`
- `frontend/src/pages/Header.jsx` (cập nhật)

## 4. Cách sử dụng

1. Chạy SQL script để tạo bảng
2. Restart Spring Boot application
3. Đăng nhập vào hệ thống
4. Click vào icon calendar trên header để mở dialog điểm danh
5. Click "Điểm danh ngay" để nhận coin

## 5. Lưu ý

- Mỗi user chỉ có thể điểm danh 1 lần/ngày
- Streak sẽ reset nếu bỏ lỡ 1 ngày
- Coin reward sẽ được lưu vào lịch sử giao dịch
- Dialog sẽ tự động refresh sau khi điểm danh thành công 