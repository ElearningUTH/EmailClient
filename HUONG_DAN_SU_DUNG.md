# Hướng dẫn sử dụng Email Client

Tài liệu này hướng dẫn chạy và gửi email bằng ba ứng dụng trong repository: Python, Java và C#. Trước khi dùng, hãy xem [đề bài](./DE_BAI.md) và [README tổng quan](./README.md).

## 1. Giới thiệu

Email Client giúp sinh viên soạn và gửi email bằng tài khoản SMTP do trường cung cấp đến **email cá nhân của chính sinh viên**. Dự án có ba ứng dụng desktop độc lập:

- Python với Tkinter và `smtplib`.
- Java với Swing và Jakarta Mail/Eclipse Angus.
- C# với Windows Forms, `System.Net.Mail` và MailKit cho implicit SSL/TLS.

Các chức năng gồm nhập cấu hình SMTP, kiểm tra kết nối, tự tạo Subject theo mẫu `MSSS - Họ và Tên`, soạn nội dung tiếng Việt nhiều dòng, gửi nội dung HTML kèm bản văn bản thuần và đính kèm nhiều tệp. Các thao tác mạng chạy không đồng bộ để hạn chế làm treo giao diện.

**Lưu ý về người nhận:** ứng dụng kiểm tra địa chỉ có định dạng email hợp lệ và khác địa chỉ người gửi. Ứng dụng không thể tự xác định một địa chỉ có thuộc sinh viên hay giảng viên hay không. Hãy chỉ nhập email cá nhân của bạn; không nhập email giảng viên hoặc người nhận khác.

## 2. Chuẩn bị trước khi sử dụng

Chuẩn bị:

- Email trường được cấp và được phép gửi qua SMTP.
- Mật khẩu hoặc App Password theo yêu cầu của nhà cung cấp/trường.
- SMTP server, port và chế độ bảo mật do trường hoặc nhà cung cấp xác nhận.
- Email cá nhân của bạn để nhận thư.
- Mã số sinh viên, họ tên và lớp.
- Các tệp cần đính kèm (không bắt buộc).

Không có thông tin SMTP mặc định của trường trong chương trình. Hãy hỏi bộ phận IT của trường nếu bạn chưa biết máy chủ, port, phương thức bảo mật hoặc chính sách xác thực.

## 3. Cấu hình SMTP

| Trường | Ý nghĩa và cách điền |
|---|---|
| **Sender Email / School email** | Địa chỉ email trường dùng làm người gửi. |
| **Password / App Password** | Mật khẩu hoặc App Password do nhà cung cấp yêu cầu. Trường mật khẩu được che khi nhập. |
| **SMTP Server** | Tên máy chủ SMTP do trường/nhà cung cấp cung cấp, ví dụ `smtp.gmail.com` chỉ trong trường hợp tài khoản của bạn được phép dùng dịch vụ SMTP Gmail. |
| **SMTP Port** | Cổng được cấu hình cùng chế độ bảo mật. Giá trị `587` ban đầu trong giao diện là giá trị gợi ý, không xác nhận máy chủ trường sử dụng cổng này. |
| **Security Mode** | Chọn `STARTTLS`, `SSL/TLS (implicit)` hoặc `None` theo hướng dẫn của quản trị SMTP. |

### STARTTLS

Kết nối SMTP trước, sau đó nâng cấp kết nối sang TLS. Thường dùng port `587`, nhưng phải theo đúng cấu hình được cấp. Đây là lựa chọn phù hợp khi máy chủ yêu cầu STARTTLS.

### SSL/TLS (implicit)

Thiết lập TLS ngay khi mở kết nối SMTP. Thường dùng port `465`, nhưng cần xác nhận với quản trị máy chủ. C# dùng MailKit cho chế độ này; Python và Java cũng hỗ trợ.

### None

Kết nối không mã hóa. Chỉ chọn khi quản trị SMTP xác nhận rõ cấu hình này được phép. Ứng dụng vẫn thực hiện xác thực SMTP bằng email và mật khẩu đã nhập.

### Ví dụ Gmail (chỉ dùng khi tài khoản được phép)

```text
SMTP Server: smtp.gmail.com
SMTP Port:   587
Security:    STARTTLS
```

Đây chỉ là ví dụ cấu hình Gmail, **không phải cấu hình được xác nhận cho mọi email trường**. Tài khoản Google Workspace do trường quản lý có thể bị quản trị viên giới hạn SMTP AUTH, App Password hoặc quyền truy cập SMTP. Hãy hỏi IT trường nếu cấu hình này không hoạt động.

**App Password** là mật khẩu riêng dùng cho ứng dụng/dịch vụ trong một số trường hợp, thay vì dùng mật khẩu đăng nhập thông thường. Với tài khoản Google đủ điều kiện, tùy chọn tạo App Password thường nằm trong phần bảo mật của Google Account và yêu cầu bật xác minh 2 bước. Tùy chọn này có thể không xuất hiện; tài khoản Workspace do trường quản lý có thể không được phép tạo hoặc sử dụng App Password. Không gửi App Password cho người khác và không lưu nó trong mã nguồn.

## 4. Điền thông tin trên giao diện

| Trường | Cách điền |
|---|---|
| **Student ID** | Nhập mã số sinh viên. Giá trị này được dùng trong Subject tự tạo và trong nội dung mặc định (dòng `MSSV`). |
| **Full Name** | Nhập họ tên của bạn. Dùng để tạo Subject và điền vào nội dung mặc định. |
| **Class** | Nhập lớp của bạn. |
| **Personal Recipient Email** | Nhập email cá nhân của chính bạn. Không nhập email giảng viên. Địa chỉ này phải hợp lệ và khác Sender Email. |
| **Subject** | Được tự tạo từ Student ID và Full Name theo mẫu `MSSS - Họ và Tên`; có thể chỉnh sửa. Hãy giữ đúng mẫu đề bài. |
| **Email Message** | Nội dung nhiều dòng được điền sẵn, bắt đầu bằng `Dear thầy,`, có thông tin sinh viên và có thể chỉnh sửa. Hãy bảo đảm nội dung sau khi sửa vẫn bắt đầu bằng cụm này và có đủ thông tin cần thiết. |
| **Attachments** | Chọn một hoặc nhiều tệp nếu cần. Xem lại danh sách và gỡ tệp không muốn gửi trước khi gửi email. |

Ví dụ minh họa bằng dữ liệu giả:

```text
Student ID:              12345678
Full Name:               Nguyen Van A
Class:                   23DTH01
Personal Recipient Email: nguyenvana@example.com
Subject:                 12345678 - Nguyen Van A
```

Subject trên dùng mã số trong trường Student ID và theo mẫu `MSSS - Họ và Tên` của đề bài. Không tự đổi yêu cầu định dạng Subject thành `MSSV - Họ và Tên`. Trong nội dung email mặc định, mã số được ghi ở dòng `MSSV`.

Nội dung gợi ý do ứng dụng tạo:

```text
Dear thầy,

Em tên là Nguyen Van A.
MSSV: 12345678.
Lớp: 23DTH01.
Email cá nhân: nguyenvana@example.com.

Em gửi email này để kiểm tra ứng dụng Email Client.

Trân trọng,
Nguyen Van A
```

Email người nhận được đưa vào dòng `To`; nội dung mặc định cũng nhắc lại địa chỉ email cá nhân. Có thể sửa nội dung trong vùng soạn thảo lớn nhiều dòng, có tự xuống dòng và thanh cuộn dọc.

## 5. Gửi email

1. Mở ứng dụng theo lệnh ở mục [chạy từng phiên bản](#6-chạy-python-java-và-c).
2. Điền Sender Email, Password/App Password, SMTP Server, SMTP Port và Security Mode theo cấu hình được cấp.
3. Điền Student ID, Full Name, Class và Personal Recipient Email. Recipient phải là email cá nhân của bạn, không phải email giảng viên.
4. Kiểm tra Subject tự tạo. Chỉnh sửa nếu cần nhưng giữ định dạng `MSSS - Họ và Tên`.
5. Đọc lại Email Message; nội dung phải bắt đầu bằng `Dear thầy,` và có thông tin sinh viên.
6. Nếu cần, dùng nút **Attach File** để thêm tệp; kiểm tra danh sách và dùng **Remove Attachment** để gỡ lựa chọn không cần thiết.
7. Nhấn **Test SMTP Connection**. Nút này kết nối và xác thực, không gửi email thử.
8. Nếu kiểm tra thành công, cấu hình SMTP và xác thực đã được chấp nhận tại thời điểm kiểm tra; tiếp tục bước gửi. Nếu thất bại, xem thông báo lỗi và kiểm tra host, port, chế độ bảo mật, thông tin đăng nhập, quyền SMTP AUTH và kết nối mạng.
9. Nhấn **Send Email**. Chỉ khi SMTP chấp nhận thao tác gửi, ứng dụng mới báo máy chủ đã chấp nhận email.
10. Kiểm tra Inbox của email cá nhân và thư mục Spam/Junk. SMTP chấp nhận email không bảo đảm email đã đến Inbox.

Nút **Clear Form** xóa các thông tin trong biểu mẫu; port trở về `587` và Security Mode trở về `STARTTLS`. Hãy xác nhận lại các giá trị này với cấu hình SMTP của bạn trước lần gửi sau.

## 6. Chạy Python, Java và C#

Các lệnh sau chạy từ **thư mục gốc repository**, nơi có `README.md`, `DE_BAI.md` và thư mục `EmailClient`.

### Python

Yêu cầu Python 3.10 trở lên và bản Python có Tkinter. Không cần cài package Python bên ngoài.

```powershell
cd EmailClient\Python
python main.py
```

Kiểm thử offline:

```powershell
python -m compileall -q .
python -m unittest discover -s tests -v
```

Giao diện dùng Tkinter `Text`, có tự xuống dòng và thanh cuộn dọc; vùng soạn thảo giãn theo cửa sổ. Thao tác kết nối/gửi chạy trên worker thread.

### Java

Yêu cầu JDK 17 trở lên và Maven 3.9 trở lên.

```powershell
cd EmailClient\Java
mvn clean package
java -jar target\student-email-client-1.0.0.jar
```

Chạy unit test:

```powershell
mvn clean test
```

Giao diện dùng Swing `JTextArea` trong `JScrollPane`, bật line wrap và word wrap. Các thao tác SMTP chạy bằng `SwingWorker`.

### C#

Yêu cầu Windows và .NET 8 SDK trở lên.

```powershell
cd EmailClient\CSharp
dotnet run
```

Có thể chạy kiểm tra restore/build:

```powershell
dotnet restore
dotnet build
```

Giao diện dùng Windows Forms `TextBox` nhiều dòng, WordWrap và thanh cuộn dọc. Các thao tác gửi/kết nối dùng API bất đồng bộ. STARTTLS và None dùng `System.Net.Mail`; implicit SSL/TLS dùng MailKit.

## 7. Xử lý lỗi thường gặp

| Thông báo/vấn đề | Nguyên nhân thường gặp và cách xử lý |
|---|---|
| **SMTP authentication failed** | Email/mật khẩu sai, dùng mật khẩu thường trong khi nhà cung cấp yêu cầu App Password, hoặc SMTP AUTH/App Password bị quản trị viên tắt. Xác nhận thông tin và quyền SMTP với trường; không gửi mật khẩu cho người khác. |
| **Could not connect to SMTP server** | Sai SMTP Server/Port, chọn nhầm Security Mode, máy chủ không truy cập được hoặc mạng/firewall chặn kết nối. Dùng đúng cấu hình do trường cấp; STARTTLS thường đi cùng 587, implicit SSL/TLS thường đi cùng 465 nhưng phải xác nhận. |
| **Email subject cannot be empty** | Subject đang trống. Nhập lại theo mẫu `MSSS - Họ và Tên`. |
| **Invalid email address** | Sender hoặc Recipient không đúng định dạng email. Kiểm tra lỗi gõ, khoảng trắng và tên miền. Recipient cũng phải khác Sender. |
| **Connection timeout** | Mạng chậm/gián đoạn, máy chủ không phản hồi hoặc host/port bị chặn. Thử lại sau, kiểm tra mạng và xác nhận SMTP Server/Port với IT. |
| **Không nhận được email** | Máy chủ có thể đã chấp nhận nhưng thư chưa vào Inbox, bị đưa vào Spam/Junk hoặc bị trì hoãn. Kiểm tra địa chỉ recipient, Inbox và Spam/Junk; hỏi quản trị mail nếu vẫn không thấy. |
| **Không gửi được file đính kèm** | Tệp đã bị di chuyển/xóa, không có quyền đọc, quá lớn hoặc bị nhà cung cấp chặn. Chọn lại tệp đang tồn tại và đọc được; kiểm tra giới hạn kích thước/loại tệp của mail server. |
| **Thiếu thông tin bắt buộc** | Điền đủ thông tin SMTP, Student ID, Full Name, Class, Recipient và Email Message trước khi gửi. SMTP connection test chỉ cần cấu hình SMTP và thông tin xác thực, không gửi thư. |

## 8. Bảo mật

- Không chia sẻ mật khẩu hoặc App Password qua chat, ảnh chụp, email hoặc tài liệu nộp bài.
- Không commit mật khẩu, token hoặc cấu hình SMTP riêng lên GitHub.
- Không viết thông tin đăng nhập thật vào source code, README, log hoặc test.
- Ứng dụng hiện nhận mật khẩu trong trường nhập đã che và chỉ dùng trong phiên chạy; không lưu thông tin đăng nhập lâu dài.
- README và mã hiện tại không triển khai đọc mật khẩu từ biến môi trường. Không giả định rằng biến môi trường được sử dụng nếu chưa bổ sung và kiểm thử chức năng đó.
- Nếu cần quản lý bí mật ngoài ứng dụng, dùng password manager hoặc kho bí mật được tổ chức phê duyệt; không đưa giá trị bí mật vào repository.
- Chỉ dùng email trường và cấu hình SMTP được cấp phép; chỉ gửi đến email cá nhân của bạn.

## 9. Checklist trước khi gửi

- [ ] Sender Email là email trường được cấp.
- [ ] SMTP Server, Port và Security Mode đúng theo hướng dẫn của trường/nhà cung cấp.
- [ ] Password/App Password được nhập đúng và không bị lộ.
- [ ] Student ID, Full Name và Class chính xác.
- [ ] Recipient là email cá nhân của bạn, khác Sender Email và không phải email giảng viên.
- [ ] Subject theo mẫu `MSSS - Họ và Tên`.
- [ ] Email Message bắt đầu bằng `Dear thầy,` và có thông tin sinh viên.
- [ ] Đã kiểm tra lại các tệp đính kèm (nếu có).
- [ ] Test SMTP Connection thành công.
- [ ] Sau khi gửi, đã kiểm tra Inbox và Spam/Junk của email cá nhân.

