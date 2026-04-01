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