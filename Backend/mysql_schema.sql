-- ==========================================================
-- 1. Roles
-- ==========================================================
CREATE TABLE Roles (
    RoleID INT PRIMARY KEY AUTO_INCREMENT,
    RoleName VARCHAR(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ==========================================================
-- 2. Users
-- ==========================================================
CREATE TABLE Users (
    UserID INT PRIMARY KEY AUTO_INCREMENT,
    Username VARCHAR(50) UNIQUE NOT NULL,
    Email VARCHAR(100) UNIQUE NOT NULL,
    PasswordHash VARCHAR(255),
    GoogleID VARCHAR(100),
    RoleID INT NOT NULL,
    CreatedAt DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (RoleID) REFERENCES Roles(RoleID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ==========================================================
-- 3. UserSessions
-- ==========================================================
CREATE TABLE UserSessions (
    SessionID INT PRIMARY KEY AUTO_INCREMENT,
    UserID INT NOT NULL,
    Token VARCHAR(255) NOT NULL,
    CreatedAt DATETIME DEFAULT CURRENT_TIMESTAMP,
    ExpiredAt DATETIME,
    FOREIGN KEY (UserID) REFERENCES Users(UserID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ==========================================================
-- 4. GameGenres
-- ==========================================================
CREATE TABLE GameGenres (
    GenreID INT PRIMARY KEY AUTO_INCREMENT,
    Name VARCHAR(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ==========================================================
-- 5. Games
-- ==========================================================
CREATE TABLE Games (
    GameID INT PRIMARY KEY AUTO_INCREMENT,
    Title VARCHAR(100) NOT NULL,
    Description VARCHAR(500),
    ThumbnailUrl VARCHAR(255),
    GenreID INT NOT NULL,
    CreatedBy INT NOT NULL,
    IsApproved TINYINT(1) DEFAULT 0,
    IsVisible TINYINT(1) DEFAULT 1,
    GameUrl VARCHAR(500),
    GameType VARCHAR(50),
    CreatedAt DATETIME DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (GenreID) REFERENCES GameGenres(GenreID),
    FOREIGN KEY (CreatedBy) REFERENCES Users(UserID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ==========================================================
-- 6. GameSessions
-- ==========================================================
CREATE TABLE GameSessions (
    SessionID INT PRIMARY KEY AUTO_INCREMENT,
    UserID INT NOT NULL,
    GameID INT NOT NULL,
    Score INT NOT NULL,
    PlayedAt DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (UserID) REFERENCES Users(UserID),
    FOREIGN KEY (GameID) REFERENCES Games(GameID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ==========================================================
-- 7. ScoreBoard
-- ==========================================================
CREATE TABLE ScoreBoard (
    ScoreID INT PRIMARY KEY AUTO_INCREMENT,
    UserID INT NOT NULL,
    GameID INT NOT NULL,
    HighScore INT NOT NULL,
    lastPlayed DATETIME,
    FOREIGN KEY (UserID) REFERENCES Users(UserID),
    FOREIGN KEY (GameID) REFERENCES Games(GameID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ==========================================================
-- 8. FavoriteGames
-- ==========================================================
CREATE TABLE FavoriteGames (
    FavoriteID INT PRIMARY KEY AUTO_INCREMENT,
    UserID INT NOT NULL,
    GameID INT NOT NULL,
    CreatedAt DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (UserID) REFERENCES Users(UserID),
    FOREIGN KEY (GameID) REFERENCES Games(GameID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ==========================================================
-- 9. GameRatings
-- ==========================================================
CREATE TABLE GameRatings (
    RatingID INT PRIMARY KEY AUTO_INCREMENT,
    UserID INT NOT NULL,
    GameID INT NOT NULL,
    Rating INT CHECK (Rating BETWEEN 1 AND 5),
    Comment VARCHAR(500),
    RatedAt DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (UserID) REFERENCES Users(UserID),
    FOREIGN KEY (GameID) REFERENCES Games(GameID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ==========================================================
-- 10. ForumPosts
-- ==========================================================
CREATE TABLE ForumPosts (
    PostID INT PRIMARY KEY AUTO_INCREMENT,
    UserID INT NOT NULL,
    Title VARCHAR(200) NOT NULL,
    Content TEXT NOT NULL,
    imageUrl VARCHAR(255) NULL,
    IsApproved TINYINT(1) DEFAULT 0,
    CreatedAt DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (UserID) REFERENCES Users(UserID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ==========================================================
-- 11. ForumComments
-- ==========================================================
CREATE TABLE ForumComments (
    CommentID INT PRIMARY KEY AUTO_INCREMENT,
    PostID INT NOT NULL,
    UserID INT NOT NULL,
    Content VARCHAR(500) NOT NULL,
    CreatedAt DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (PostID) REFERENCES ForumPosts(PostID),
    FOREIGN KEY (UserID) REFERENCES Users(UserID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ==========================================================
-- 12. GameFileSubmissions
-- ==========================================================
CREATE TABLE GameFileSubmissions (
    SubmissionID INT PRIMARY KEY AUTO_INCREMENT,
    DeveloperID INT NOT NULL,
    FileUrl VARCHAR(255) NOT NULL,
    Description VARCHAR(500),
    Status VARCHAR(20) DEFAULT 'Pending', -- Pending, Approved, Rejected
    AdminNote VARCHAR(500),
    SubmittedAt DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (DeveloperID) REFERENCES Users(UserID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ==========================================================
-- 13. MonthlyStatistics
-- ==========================================================
CREATE TABLE MonthlyStatistics (
    MonthID INT PRIMARY KEY AUTO_INCREMENT,
    MonthYear VARCHAR(7), -- Ví dụ: '2025-07'
    TotalUsers INT,
    TotalGames INT,
    TotalGamePlays INT,
    TopUserID INT,
    TopUserScore INT,
    TopGameID INT,
    TopGamePlayCount INT,
    TotalForumPosts INT,
    CreatedAt DATETIME DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (TopUserID) REFERENCES Users(UserID),
    FOREIGN KEY (TopGameID) REFERENCES Games(GameID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ==========================================================
-- 14. Coin System Tables
-- ==========================================================

CREATE TABLE UserCoins (
    UserID INT PRIMARY KEY,
    CoinAmount INT DEFAULT 0, 
    UpdatedAt DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (UserID) REFERENCES Users(UserID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE Challenges (
    ChallengeID INT PRIMARY KEY AUTO_INCREMENT,
    ChallengerID INT NOT NULL,
    OpponentID INT NOT NULL,
    GameID INT NOT NULL,
    BetAmount INT NOT NULL,
    Status VARCHAR(20) DEFAULT 'pending', 
    StartTime DATETIME,
    EndTime DATETIME,
    ChallengerScore INT,
    OpponentScore INT,
    WinnerID INT,
    CreatedAt DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (ChallengerID) REFERENCES Users(UserID),
    FOREIGN KEY (OpponentID) REFERENCES Users(UserID),
    FOREIGN KEY (GameID) REFERENCES Games(GameID),
    FOREIGN KEY (WinnerID) REFERENCES Users(UserID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE ChallengeBets (
    BetID INT PRIMARY KEY AUTO_INCREMENT,
    ChallengeID INT NOT NULL,
    UserID INT NOT NULL,
    BetOnUserID INT NOT NULL,
    BetAmount INT NOT NULL,
    Won TINYINT(1),
    PayoutAmount INT,
    CreatedAt DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (ChallengeID) REFERENCES Challenges(ChallengeID),
    FOREIGN KEY (UserID) REFERENCES Users(UserID),
    FOREIGN KEY (BetOnUserID) REFERENCES Users(UserID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE CoinTransactions (
    TransactionID INT PRIMARY KEY AUTO_INCREMENT,
    UserID INT NOT NULL,
    TransactionType VARCHAR(50) NOT NULL, 
    Amount INT NOT NULL,
    BalanceAfter INT NOT NULL,
    Description VARCHAR(500),
    RelatedChallengeID INT,
    CreatedAt DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (UserID) REFERENCES Users(UserID),
    FOREIGN KEY (RelatedChallengeID) REFERENCES Challenges(ChallengeID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ==========================================================
-- 15. Stream Tables
-- ==========================================================

CREATE TABLE Streams (
    StreamID INT PRIMARY KEY AUTO_INCREMENT,
    StreamerID INT NOT NULL,
    GameID INT NOT NULL,
    Title VARCHAR(200) NOT NULL,
    Description VARCHAR(500),
    StreamKey VARCHAR(255) UNIQUE NOT NULL,
    IsLive TINYINT(1) DEFAULT 0,
    ViewerCount INT DEFAULT 0,
    StartedAt DATETIME,
    EndedAt DATETIME,
    CreatedAt DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (StreamerID) REFERENCES Users(UserID),
    FOREIGN KEY (GameID) REFERENCES Games(GameID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE StreamViewers (
    ViewerID INT PRIMARY KEY AUTO_INCREMENT,
    StreamID INT NOT NULL,
    UserID INT NOT NULL,
    JoinedAt DATETIME DEFAULT CURRENT_TIMESTAMP,
    LeftAt DATETIME,
    FOREIGN KEY (StreamID) REFERENCES Streams(StreamID),
    FOREIGN KEY (UserID) REFERENCES Users(UserID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE StreamChat (
    ChatID INT PRIMARY KEY AUTO_INCREMENT,
    StreamID INT NOT NULL,
    UserID INT NOT NULL,
    Message VARCHAR(500) NOT NULL,
    SentAt DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (StreamID) REFERENCES Streams(StreamID),
    FOREIGN KEY (UserID) REFERENCES Users(UserID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE StreamLikes (
    LikeID INT PRIMARY KEY AUTO_INCREMENT,
    StreamID INT NOT NULL,
    UserID INT NOT NULL,
    CreatedAt DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (StreamID) REFERENCES Streams(StreamID),
    FOREIGN KEY (UserID) REFERENCES Users(UserID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE DailyCheckins (
    CheckinID INT PRIMARY KEY AUTO_INCREMENT,
    UserID INT NOT NULL,
    CheckinDate DATE NOT NULL,
    DayStreak INT NOT NULL,
    CoinReward INT NOT NULL,
    CreatedAt DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (UserID) REFERENCES Users(UserID),
    UNIQUE(UserID, CheckinDate)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE CardTypes (
    CardTypeID INT PRIMARY KEY AUTO_INCREMENT,
    CardTypeName VARCHAR(50) NOT NULL, 
    Description VARCHAR(200),
    IsActive TINYINT(1) DEFAULT 1,
    CreatedAt DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE RewardCards (
    RewardCardID INT PRIMARY KEY AUTO_INCREMENT,
    UserID INT NOT NULL,
    CardTypeID INT NOT NULL,
    CardCode VARCHAR(50) NOT NULL,
    SerialCode VARCHAR(50) NOT NULL,
    Denomination INT NOT NULL,
    ExpiryDate DATE,
    Status VARCHAR(20) DEFAULT 'sent', 
    SentAt DATETIME DEFAULT CURRENT_TIMESTAMP,
    UsedAt DATETIME,
    TopRank INT,
    FOREIGN KEY (UserID) REFERENCES Users(UserID),
    FOREIGN KEY (CardTypeID) REFERENCES CardTypes(CardTypeID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ==========================================================
-- 16. DỮ LIỆU MẪU TOÀN DIỆN (COMPREHENSIVE SEED DATA)
-- ==========================================================

-- 1. Thêm Roles (Quan trọng: Viết thường để khớp code Backend)
INSERT INTO Roles (RoleName) VALUES ('admin'), ('user'), ('developer');

-- 2. Thêm Game Genres (Thể loại game khớp với sidebar frontend)
INSERT INTO GameGenres (Name) VALUES 
('Action'), ('Puzzle'), ('Adventure'), ('Sports'), ('Racing'), ('Others');

-- 3. Thêm Users mẫu (Mật khẩu: password)
-- Hash bcrypt của 'password': $2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi
INSERT INTO Users (Username, Email, PasswordHash, RoleID) VALUES 
('admin', 'admin@example.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 1),
('user1', 'user1@example.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 2),
('user2', 'user2@example.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 2);

-- 4. Thêm Coin cho Users
INSERT INTO UserCoins (UserID, CoinAmount, UpdatedAt) VALUES 
(1, 10000, CURRENT_TIMESTAMP),
(2, 5000, CURRENT_TIMESTAMP),
(3, 5000, CURRENT_TIMESTAMP);

-- 5. Thêm Games mẫu (Mỗi genre ít nhất vài game để test scroll/filter)
-- GenreID: 1=Action, 2=Puzzle, 3=Adventure, 4=Sports, 5=Racing
INSERT INTO Games (Title, Description, ThumbnailUrl, GenreID, CreatedBy, IsApproved, IsVisible, GameUrl, GameType) VALUES 
('Snake Game', 'Trò chơi rắn săn mồi cổ điển.', '/uploads/snake_thumb.png', 1, 1, 1, 1, '/games/snake', 'snake'),
('Flappy Bird', 'Bay qua những đường ống khó nhằn.', '/uploads/flappy_thumb.png', 1, 1, 1, 1, '/games/flappybird', 'flappybird'),
('Caro Game', 'Trò chơi cờ caro đấu trí 1 vs 1.', '/uploads/caro_thumb.png', 2, 1, 1, 1, '/games/caro', 'caro'),
('Tetris', 'Xếp hình cổ điển - Càng chơi càng nghiện.', '/uploads/tetris_thumb.png', 2, 1, 1, 1, '/games/tetris', 'tetris'),
('2048', 'Kết hợp các con số để đạt đến 2048.', '/uploads/2048_thumb.png', 2, 1, 1, 1, '/games/2048', '2048'),
('Dinosaur', 'Game khủng long vượt rào khi mất mạng.', '/uploads/dinosaur_thumb.png', 1, 1, 1, 1, '/games/dinosaur', 'dinosaur'),
('Chicken Invaders', 'Game bắn gà vũ trụ huyền thoại.', '/uploads/chicken_invaders_thumb.png', 1, 1, 1, 1, '/games/chickeninvaders', 'chickeninvaders'),
('Pikachu', 'Game xếp hình Pikachu cổ điển.', '/uploads/pikachu_thumb.png', 2, 1, 1, 1, '/games/pikachu', 'pikachu'),
('Street Fighter', 'Trận chiến đối kháng nảy lửa.', '/uploads/street_fighter_thumb.png', 1, 1, 1, 1, '/games/streetfighter', 'streetfighter'),
('Gold Miner', 'Hành trình đào vàng đầy thử thách.', '/uploads/gold_miner_thumb.png', 3, 1, 1, 1, '/games/goldminer', 'goldminer'),
('Duck Hunt', 'Game bắn vịt kinh điển.', '/uploads/duck_hunt_thumb.png', 1, 1, 1, 1, '/games/duckhunt', 'duckhunt'),
('Pong Game', 'Trò chơi đối kháng đơn giản mà lôi cuốn.', '/uploads/pong_thumb.png', 4, 1, 1, 1, '/games/pong', 'pong'),
('Talking Tom', 'Chăm sóc chú mèo Tom đáng yêu.', '/uploads/talking_tom_thumb.png', 6, 1, 1, 1, '/games/mytalkingtom', 'mytalkingtom'),
('Gem Jewel', 'Kết hợp những viên kim cương lấp lánh.', '/uploads/gem_jewel_thumb.png', 2, 1, 1, 1, '/games/gemjewel', 'gemjewel'),
('Dino Eggs', 'Bắn bóng trứng khủng long cực vui.', '/uploads/dino_eggs_thumb.png', 2, 1, 1, 1, '/games/dinoeggs', 'dinoeggs'),
('Ball Catcher', 'Hứng những quả bóng rực rỡ sắc màu.', '/uploads/ball_catcher_thumb.png', 1, 1, 1, 1, '/games/ballcatcher', 'ballcatcher');

-- 6. Thêm Stream mẫu
INSERT INTO Streams (StreamerID, GameID, Title, Description, StreamKey, IsLive, ViewerCount, StartedAt) VALUES 
(2, 1, 'Cao thủ Rắn săn mồi - Leo rank cực căng', 'Vào xem mình phá kỷ lục thế giới nhé mọi người!', 'stream_key_user1', 1, 150, CURRENT_TIMESTAMP);

-- 7. Thêm loại thẻ cào Zing, Carrot, Mobi, Vina, Viettel, Garena
INSERT INTO CardTypes (CardTypeName, Description) VALUES
('Zing', 'Thẻ cào Zing'),
('Carrot', 'Thẻ cào Carrot'),
('Mobi', 'Thẻ cào Mobi'),
('Vina', 'Thẻ cào Vina'),
('Viettel', 'Thẻ cào Viettel'),
('Garena', 'Thẻ cào Garena');

-- 8. Thống kê tháng (MonthlyStatistics)
INSERT INTO MonthlyStatistics (MonthYear, TotalUsers, TotalGames, TotalGamePlays, TopUserID, TopUserScore, TopGameID, TopGamePlayCount, TotalForumPosts)
VALUES ('2025-03', 4, 6, 1200, 2, 9999, 1, 450, 25);
