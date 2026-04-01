# Hướng dẫn Thêm Game mới vào Website

Tài liệu này hướng dẫn bạn các bước để thêm một trò chơi (Game) hoàn toàn mới vào hệ thống, từ phần Code đến Database.

## Quy trình 3 bước chính:

### Bước 1: Tạo Component Game (Frontend)
1. Vào thư mục `frontend-projectj2ee/src/games/`.
2. Tạo file `.jsx` mới cho game của bạn. 
3. *Gợi ý: Bạn có thể copy code từ `SnakeGame.jsx` hoặc `CaroGame.jsx` để tham khảo cách xử lý điểm số (score) và kết thúc game.*

### Bước 2: Đăng ký Game trong hệ thống
Mở file `frontend-projectj2ee/src/pages/GamePage.jsx`:
1. **Import** game mới ở đầu file:
   ```javascript
   import MyNewGame from "../games/MyNewGame";
   ```
2. **Khai báo** trong hàm `renderGame()`:
   ```javascript
   if (game.gameType === 'ten_loai_game') {
     return <MyNewGame onGameEnd={handleGameEnd} />;
   }
   ```

### Bước 3: Thêm dữ liệu vào Database
Chạy lệnh SQL trong phpMyAdmin hoặc thêm vào file `mysql_schema.sql`:
```sql
INSERT INTO Games (Title, Description, ThumbnailUrl, GenreID, CreatedBy, IsApproved, IsVisible, GameUrl, GameType) 
VALUES ('Tên Game', 'Mô tả...', '/uploads/anh_bia.png', 1, 1, 1, 1, '/games/duong-dan', 'ten_loai_game');
```
*Lưu ý: `ten_loai_game` phải trùng khớp với cái bạn đã viết ở Bước 2.*

---

## Ví dụ thực tế: Thêm game "Chicken Invaders"
Dự án của bạn **đã có sẵn** code cho game Bắn Gà, bạn chỉ cần kích hoạt nó bằng các bước:

1. **Ảnh đại diện**: Copy file `chicken_invaders_thumb.png` vào `Backend/src/main/resources/static/uploads/`.
2. **SQL**: Chạy lệnh này:
   ```sql
   INSERT INTO Games (Title, Description, ThumbnailUrl, GenreID, CreatedBy, IsApproved, IsVisible, GameUrl, GameType) 
   VALUES ('Chicken Invaders', 'Game bắn gà vũ trụ huyền thoại.', '/uploads/chicken_invaders_thumb.png', 1, 1, 1, 1, '/games/chickeninvaders', 'chickeninvaders');
   ```
3. **Restart Backend**: Khởi động lại Spring Boot để nhận ảnh mới.

Bây giờ game Bắn Gà sẽ xuất hiện trên trang chủ!
