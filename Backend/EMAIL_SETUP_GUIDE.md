# Hướng dẫn cấu hình Email cho chức năng Phát thưởng

## Bước 1: Tạo App Password cho Gmail

1. **Đăng nhập vào Google Account**
   - Truy cập https://myaccount.google.com/
   - Đăng nhập bằng tài khoản Gmail của bạn

2. **Bật 2-Step Verification** (nếu chưa bật)
   - Vào "Security" > "2-Step Verification"
   - Bật tính năng này nếu chưa có

3. **Tạo App Password**
   - Vào "Security" > "2-Step Verification" > "App passwords"
   - Chọn "Mail" và "Other (Custom name)"
   - Đặt tên: "Spring Boot App"
   - Nhấn "Generate"
   - **Lưu lại mật khẩu 16 ký tự** (ví dụ: `abcd efgh ijkl mnop`)

## Bước 2: Cấu hình trong application.properties

Thay đổi thông tin trong file `src/main/resources/application.properties`:

```properties
# Email Configuration (Gmail)
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

**Thay thế:**
- `your-email@gmail.com` = Gmail của bạn
- `your-app-password` = App password 16 ký tự (bỏ dấu cách)

**Ví dụ:**
```properties
spring.mail.username=example@gmail.com
spring.mail.password=abcdefghijklmnop
```

## Bước 3: Test chức năng

1. **Khởi động ứng dụng**
2. **Vào trang Admin > Phát thưởng**
3. **Chọn user và điền thông tin thẻ cào**
4. **Nhấn "Gửi thẻ cào"**
5. **Kiểm tra email của user**

## Lưu ý quan trọng:

⚠️ **Bảo mật:**
- Không commit app password vào Git
- Sử dụng environment variables hoặc external configuration
- App password chỉ dùng cho ứng dụng này

⚠️ **Gmail Limits:**
- Gmail miễn phí: 500 emails/ngày
- Gmail Business: 2000 emails/ngày

⚠️ **Troubleshooting:**
- Nếu lỗi "Authentication failed": Kiểm tra lại app password
- Nếu lỗi "Connection timeout": Kiểm tra firewall/network
- Nếu lỗi "Invalid username": Kiểm tra email address

## Cấu hình Environment Variables (Khuyến nghị)

Thay vì hardcode trong application.properties, bạn có thể sử dụng environment variables:

```properties
spring.mail.username=${GMAIL_USERNAME}
spring.mail.password=${GMAIL_APP_PASSWORD}
```

Sau đó set environment variables:
```bash
# Windows
set GMAIL_USERNAME=your-email@gmail.com
set GMAIL_APP_PASSWORD=your-app-password

# Linux/Mac
export GMAIL_USERNAME=your-email@gmail.com
export GMAIL_APP_PASSWORD=your-app-password
```
