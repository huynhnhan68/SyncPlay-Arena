-- ========================
-- Reward Cards Tables
-- ========================

-- Bảng CardTypes để lưu loại thẻ cào
CREATE TABLE CardTypes (
    CardTypeID INT PRIMARY KEY IDENTITY,
    CardTypeName NVARCHAR(50) NOT NULL, -- Zing, Carrot, Mobi, Vina, Viettel, etc.
    Description NVARCHAR(200),
    IsActive BIT DEFAULT 1,
    CreatedAt DATETIME DEFAULT GETDATE()
);

-- Bảng RewardCards để lưu thông tin thẻ cào đã phát
CREATE TABLE RewardCards (
    RewardCardID INT PRIMARY KEY IDENTITY,
    UserID INT NOT NULL,
    CardTypeID INT NOT NULL,
    CardCode NVARCHAR(50) NOT NULL, -- Mã thẻ
    SerialCode NVARCHAR(50) NOT NULL, -- Mã seri
    Denomination INT NOT NULL, -- Mệnh giá thẻ
    ExpiryDate DATE, -- Hạn sử dụng
    Status NVARCHAR(20) DEFAULT 'sent', -- sent, used, expired
    SentAt DATETIME DEFAULT GETDATE(),
    UsedAt DATETIME,
    TopRank INT, -- Top 1, 2, 3
    FOREIGN KEY (UserID) REFERENCES Users(UserID),
    FOREIGN KEY (CardTypeID) REFERENCES CardTypes(CardTypeID)
);

-- Insert dữ liệu mẫu cho CardTypes
INSERT INTO CardTypes (CardTypeName, Description) VALUES
('Zing', 'Thẻ cào Zing'),
('Carrot', 'Thẻ cào Carrot'),
('Mobi', 'Thẻ cào Mobi'),
('Vina', 'Thẻ cào Vina'),
('Viettel', 'Thẻ cào Viettel'),
('Garena', 'Thẻ cào Garena');

-- Index để tối ưu query
CREATE INDEX IX_RewardCards_UserID ON RewardCards(UserID);
CREATE INDEX IX_RewardCards_Status ON RewardCards(Status);
CREATE INDEX IX_RewardCards_SentAt ON RewardCards(SentAt);
CREATE INDEX IX_RewardCards_TopRank ON RewardCards(TopRank);
