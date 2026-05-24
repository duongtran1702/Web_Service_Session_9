package atmin;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class FlashSaleService {

    public void applyDiscount(String userId, String code) {
        log.info("Processing discount code [{}] for user [{}]", code, userId);

        try {
            if ("EXPIRED".equals(code)) {
                throw new RuntimeException("Mã giảm giá đã hết hạn sử dụng trên hệ thống.");
            }
            log.info("Successfully applied discount code [{}] for user [{}]", code, userId);
        } catch (Exception e) {
            log.error("Failed to apply discount code [{}] for user [{}]. Error message: {}", code, userId, e.getMessage(), e);
        }
    }
}