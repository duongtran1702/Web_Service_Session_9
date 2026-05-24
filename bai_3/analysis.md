# Phân tích hiệu năng: Parameterized Logging vs String Concatenation

1. **Vấn đề với dấu cộng (+):**
    - Khi dùng `logger.info("..." + variable)`, chuỗi log **luôn luôn** được tạo mới bằng cách cộng các biến lại với nhau trước khi gửi vào hàm log.
    - Nếu cấp độ log hiện tại (ví dụ: INFO) bị tắt trong cấu hình hệ thống (ví dụ: chỉ bật WARN trở lên), thì CPU vẫn lãng phí tài nguyên để thực hiện phép cộng chuỗi này dù kết quả cuối cùng không bao giờ được in ra.

2. **Ưu điểm của Parameterized ({ }):**
    - Với `logger.info("... {}", variable)`, thông điệp log chỉ được xây dựng **khi và chỉ khi** cấp độ log đó được kích hoạt.
    - Nếu log ở mức độ đó bị tắt, thư viện log sẽ chỉ kiểm tra cấp độ và bỏ qua, hoàn toàn không tốn công sức nối chuỗi, từ đó tiết kiệm đáng kể tài nguyên CPU trong các ứng dụng có lưu lượng lớn.