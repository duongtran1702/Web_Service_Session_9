package atmin;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SuppressWarnings("unused")
public class Test {
    public void test(String userId,String code) {
        if (code.equals("VIP")) {
            // 1. INFO: Ghi nhận trạng thái thành công
            log.info("Áp dụng thành công cho user: {}", userId);
        } else if (code.equals("EXPIRED")) {
            // 2. WARN: Ghi nhận cảnh báo người dùng nhập mã không còn hiệu lực
            log.warn("Mã giảm giá đã hết hạn: {}", code);
        } else {
            // 3. ERROR: Ghi nhận sự cố kỹ thuật (Mất kết nối Database)
            log.error("Lỗi mất kết nối DB khi check mã: {}", code);
        }
    }
}
