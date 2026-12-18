# ĐỀ BÀI: VIẾT ỨNG DỤNG CLIENT GỬI EMAIL

## PHẦN I. ĐỀ BÀI GỐC

**Tên bài tập: Viết ứng dụng (Client) gửi email**

Yêu cầu:

- Viết ứng dụng (Client) gửi email với các nội dung:
  - Subject: `MSSS - Họ và Tên`
  - Nội dung: `Dear thầy, .... Thông tin SV`
- Có HTML (cộng thêm).
- Có attachment file (cộng thêm).

**Quy định gửi email:**

- Dùng email trường cung cấp để gửi đến email cá nhân của sinh viên.
- Không gửi email cho giảng viên.

**Yêu cầu về ngôn ngữ lập trình:**

1. Dùng ngôn ngữ Python.
2. Dùng ngôn ngữ Java.
3. Dùng ngôn ngữ C#.

**Yêu cầu nộp bài:**

- Chụp hình minh chứng quá trình thực hiện và kết quả.
- Đưa hình ảnh vào file Word.
- Save As PDF để nộp bài.

## PHẦN II. NHIỆM VỤ THỰC HIỆN

Xây dựng ba phiên bản ứng dụng độc lập:

- Python
- Java
- C#

### 1. Chức năng bắt buộc

- Sử dụng email trường cung cấp làm email người gửi.
- Cho phép nhập thông tin xác thực và cấu hình SMTP cần thiết.
- Cho phép nhập email cá nhân của sinh viên làm người nhận.
- Không gửi email đến giảng viên.
- Subject đúng định dạng: `MSSS - Họ và Tên`.
- Nội dung email bắt đầu bằng: `Dear thầy,`.
- Nội dung có thông tin sinh viên.
- Gửi email thực tế qua SMTP khi có cấu hình và tài khoản hợp lệ.

Không được thay `MSSS` thành `MSSV` trong Subject. Không tự tạo thông tin SMTP hoặc thông tin đăng nhập của trường.

### 2. Chức năng cộng thêm

- Hỗ trợ nội dung email HTML.
- Hỗ trợ đính kèm một hoặc nhiều tệp vào email.

### 3. Yêu cầu giao diện

- Tăng kích thước vùng nhập nội dung email.
- Sử dụng vùng nhập nhiều dòng.
- Có thanh cuộn dọc khi nội dung dài.
- Tự động xuống dòng.
- Cho phép xem và chỉnh sửa nội dung dễ dàng.
- Khi phóng to cửa sổ, vùng nhập nội dung cần mở rộng tương ứng.
