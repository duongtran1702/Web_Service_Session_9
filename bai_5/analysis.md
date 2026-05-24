# Phân tích ưu điểm của JSON Log trong hệ thống Monitoring

1. **Khả năng truy vấn mạnh mẽ (Queryability):**
    - Với Log text, bạn chỉ có thể dùng Regex (biểu thức chính quy) phức tạp để tìm kiếm, rất chậm và dễ sai sót.
    - Với JSON, mỗi trường (field) như `requestId`, `errorCode` được lưu trữ tách biệt. Hệ thống như ELK có thể lập chỉ mục (index) các trường này, cho phép bạn lọc log cực nhanh: "Tìm tất cả lỗi của requestId X" hoặc "Thống kê lỗi trong 5 phút qua".

2. **Khả năng trực quan hóa dữ liệu (Visualization):**
    - Định dạng JSON cho phép các công cụ như Kibana hay Datadog tự động nhận diện các trường số (ví dụ: thời gian xử lý request, số lượng lỗi).
    - Điều này cho phép vẽ biểu đồ theo thời gian thực (Dashboard), giúp đội vận hành nhìn vào là thấy ngay hệ thống đang "khỏe" hay "bệnh".