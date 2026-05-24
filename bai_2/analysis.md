# Phân tích cấp độ Logging cho hệ thống

Dựa trên yêu cầu nghiệp vụ, ta phân loại log như sau:

1. **INFO**: Dành cho các luồng xử lý bình thường, thành công. Dùng để ghi nhận lịch sử hoạt động của người dùng (Audit Log).
    - *Ví dụ:* Áp dụng mã giảm giá thành công.
2. **WARN**: Dành cho các tình huống dự kiến trước (expected exceptions) phát sinh từ lỗi nhập liệu hoặc trạng thái nghiệp vụ không hợp lệ của khách hàng. Không cần can thiệp kỹ thuật ngay lập tức.
    - *Ví dụ:* Người dùng nhập sai mã, mã đã hết hạn.
3. **ERROR**: Dành cho các lỗi hệ thống nằm ngoài kiểm soát (unexpected exceptions), lỗi logic, hoặc mất kết nối hạ tầng (Database, API bên thứ ba). Đây là các lỗi cần lập trình viên can thiệp khẩn cấp.
    - *Ví dụ:* Mất kết nối Database, lỗi NullPointer, v.v.