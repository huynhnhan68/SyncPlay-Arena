-- Tạo user test cho daily checkin
INSERT INTO Users (Username, Email, Password, RoleID, CreatedAt) 
VALUES ('hustlyly', 'hustlyly@test.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 2, GETDATE());

-- Kiểm tra user đã được tạo
SELECT UserID, Username, Email FROM Users WHERE Username = 'hustlyly'; 