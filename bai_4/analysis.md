# Phân tích cấu hình Logback theo môi trường

1. **Môi trường Development (Dev):**
    - **Mục tiêu:** Tối ưu hóa việc quan sát lỗi và luồng chạy của code.
    - **Cấu hình:** Sử dụng `ConsoleAppender` để xuất log trực tiếp ra màn hình Console. Mức log `DEBUG` giúp developer thấy rõ mọi chi tiết nhỏ nhất trong quá trình phát triển.

2. **Môi trường Production (Prod):**
    - **Mục tiêu:** Đảm bảo hệ thống vận hành bền bỉ và dễ dàng bảo trì.
    - **Cấu hình:** Sử dụng `RollingFileAppender` để ghi log ra file `app.log`.
    - **Cơ chế:** - **Rotation (Cắt file):** Khi file đạt 10MB, log cũ được nén/lưu trữ để tránh ghi đè hoặc làm đầy ổ cứng.
        - **Retention (Lưu trữ):** Chỉ giữ log trong 30 ngày để tiết kiệm tài nguyên.
        - **Mức log:** `INFO` giúp hệ thống không bị "ngập rác" bởi các thông báo DEBUG không cần thiết của thư viện bên thứ 3.