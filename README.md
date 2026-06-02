# [Bài tập tổng hợp 2] - Hệ thống đặt vé máy bay (Flight Booking System)

## REST API
### Đặt vé
`POST /api/tickets/book`
```json
{ "flightNumber": "VN123", "passengerName": " john doe " }
```
Aspect sẽ tự động chuẩn hóa `passengerName` thành `trim()` + `UPPERCASE`.

### Hủy vé
`POST /api/tickets/cancel/{ticketId}`
- Bị chặn nếu thời gian đến giờ bay `< 24h`.

## AOP
- `@Around`: chuẩn hóa dữ liệu (sửa mảng `Object[] args` và `proceed(args)`).
- `@Before`: chặn hủy vé sát giờ bay.
- `@AfterThrowing`: lưu lỗi vào bảng `error_logs` trước khi throw ra ngoài.

## Chạy dự án
- Cấu hình MySQL qua `DB_URL`, `DB_USER`, `DB_PASS` (xem `src/main/resources/application.yml`)
- Run: `mvn spring-boot:run`

