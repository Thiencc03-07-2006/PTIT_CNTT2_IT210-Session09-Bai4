## 1. Các giải pháp kỹ thuật

### Giải pháp 1: `<input type="hidden">` (Client-side roundtrip)

**Cách hoạt động:**

* **Bước 1 → submit → sang Bước 2:** Dữ liệu bước 1 được server trả về và nhét vào các hidden input trong form của Bước 2.
* **Bước 2 → submit → sang Bước 3:** Toàn bộ dữ liệu (của cả Bước 1 và Bước 2) lại được gửi lên server, sau đó lại được "chuyền tay" qua các request tiếp theo.
* **Cơ chế:** Dữ liệu liên tục đi theo vòng lặp: *Client → Server → Client → Server*.

**Ví dụ (Minh họa Step 2 nhận data từ Step 1):**

### Giải pháp 2: @SessionAttributes (Server-side state)

**Cách hoạt động**
Thay vì gửi dữ liệu qua lại giữa Client và Server, dữ liệu được lưu trữ tập trung tại bộ nhớ của Server.
* **Lưu trữ:** Dữ liệu được giữ trong Session (Server Memory).
*  **Cập nhật:** Qua mỗi bước, Server chỉ cập nhật thêm các thuộc tính mới vào Object đã tồn tại trong Session.
* **Hoàn tất:** Sau khi lưu vào Database ở bước cuối cùng, tiến hành xóa Session.


## Phần 2: So sánh chi tiết

| Tiêu chí | Hidden Input                               | @SessionAttributes                     |
| :--- |:-------------------------------------------|:---------------------------------------|
| **Bảo mật** | **Kém** (Dễ bị F12 sửa dữ liệu)            | **Tốt** (Dữ liệu nằm an toàn ở Server) |
| **Độ phức tạp** | **Trung bình** (Phải truyền data liên tục) | **Gọn** (Spring tự quản lý State)      |
| **Hiệu năng** | **Không tốn RAM server**                   | **Có tốn RAM** (Lưu trữ theo phiên)    |
| **Rủi ro RAM** | Không                                      | Có nếu không được cleanup              |
| **Độ tin cậy** | Dễ bị sai lệch                             | Tin cậy tuyệt đối                      |

## Kết luận

### Lựa chọn ưu tiên: `@SessionAttributes`

**Lý do:**
* **Bảo mật cao:** Ngăn chặn việc người dùng can thiệp hoặc sửa đổi dữ liệu trái phép trong quá trình nhập liệu.
* **Nghiệp vụ:** Đặc biệt phù hợp cho các luồng "Đăng ký" hoặc "Thanh toán" nhiều bước.
* **Dễ bảo trì:** Code sạch hơn vì không phải quản lý quá nhiều thẻ `<input type="hidden">` ở tầng giao diện (View).
### Nhưng: BẮT BUỘC phải clear session (tránh leak RAM)