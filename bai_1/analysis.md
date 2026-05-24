# BÁO CÁO PHÂN TÍCH TÁC HẠI CỦA SYSTEM.OUT.PRINTLN TRÊN PRODUCTION
**Mã sinh viên:** B24DTCN098
**Hệ thống triển khai:** Quản lý chiến dịch Flash Sale

---

## 3 lý do tuyệt đối không dùng System.out.println() và e.printStackTrace() trên Production:

### 1. Gây nghẽn cổ chai hệ thống (I/O Bottleneck)
* `System.out.println()` chạy theo cơ chế **đồng bộ (Synchronous)** và **bị khóa (Blocking)**.
* Khi gọi hàm này, luồng (Thread) đang xử lý mua hàng phải dừng lại chờ hệ điều hành ghi xong chữ ra màn hình. Trong kịch bản Flash Sale chịu tải cao, việc này gây nghẽn mạch và sụt giảm thảm hại hiệu năng của Server.

### 2. Mất vết lỗi khi Server khởi động lại (Hiện tượng "Hộp đen")
* Dữ liệu từ `System.out.println()` chỉ hiển thị tạm thời trên màn hình Console (`stdout`).
* Khi triển khai thực tế trên Cloud/Docker, nếu hệ thống bị crash hoặc tự động Restart, toàn bộ dữ liệu Console sẽ bị **xóa sạch hoàn toàn**. Lập trình viên không còn bất kỳ dấu vết nào để điều tra nguyên nhân lỗi.

### 3. Thiếu tính năng phân cấp lỗi và tự động lưu file
* Hàm in thủ công không có bộ lọc tầng log (`INFO`, `WARN`, `ERROR`) và không tự đính kèm thời gian thực hiện (Timestamp) hay dòng code bị lỗi.
* Ngược lại, các Framework Logging chuyên nghiệp (như SLF4J, Logback) vừa chạy **bất đồng bộ (Asynchronous)** tăng tốc hệ thống, vừa tự động gom vết lỗi, xuất ra file định dạng `.log` để lưu trữ an toàn vĩnh viễn trên Server.