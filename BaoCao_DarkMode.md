# Phần 1 - Báo cáo phân tích (I/O) và Thiết kế giải pháp

## 1. Xác định công cụ cần dùng: Cookie hay Session?
- **Công cụ được chọn:** **Cookie**
- **Giải thích tại sao không dùng Session:**
  - `Session` lưu trữ dữ liệu ở phía Server và thường dùng một Cookie tạm thời (như `JSESSIONID`) để nhận diện người dùng. Mặc định, `Session` sẽ bị hủy (hết hạn) khi người dùng đóng trình duyệt hoặc sau một khoảng thời gian ngắn không hoạt động.
  - Theo yêu cầu nghiệp vụ, hệ thống cần "nhớ thiết lập này ít nhất 30 ngày, kể cả khi họ tắt máy tính đi ngủ". Việc sử dụng `Session` không thể đáp ứng được điều này vì nó không tồn tại lâu dài trên máy của người dùng.
  - `Cookie` ngược lại, cho phép thiết lập thời gian sống (Max-Age) và được lưu trữ trực tiếp ở phía trình duyệt (Client). Nhờ đó, nó có thể duy trì dữ liệu qua các lần khởi động lại trình duyệt, hoàn toàn đáp ứng được yêu cầu nhớ "Chế độ ban đêm" trong vòng 30 ngày.

## 2. Làm thế nào để chặn bẫy dữ liệu XSS do Hacker nhòm ngó thông qua JavaScript?
- Khi lưu trữ dữ liệu bằng Cookie, rủi ro lớn nhất là Hacker có thể sử dụng các đoạn mã độc JavaScript (thông qua lỗ hổng XSS) gọi đến `document.cookie` để lấy cắp hoặc thay đổi cấu hình.
- **Cách phòng chống:** 
  - Kích hoạt cờ **`HttpOnly`** cho Cookie lưu trữ thiết lập giao diện (ví dụ: `cookie.setHttpOnly(true)` trong Java).
  - Khi cờ này được bật, trình duyệt sẽ khóa quyền truy cập Cookie từ bất kỳ đoạn mã JavaScript nào ở phía Client. Cookie lúc này chỉ được đính kèm tự động vào Header của các Request gửi lên Server, giúp bảo vệ dữ liệu an toàn trước các cuộc tấn công XSS nhắm vào `document.cookie`.
