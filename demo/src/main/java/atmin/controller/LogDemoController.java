package atmin.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LogDemoController {

    // Khai báo biến logger chuẩn SLF4J
    private static final Logger logger = LoggerFactory.getLogger(LogDemoController.class);

    @GetMapping("/api/demo-log")
    public ResponseEntity<String> demoLogging(@RequestParam(defaultValue = "1") int quantity) {

        // 1. Cấp độ INFO: Ghi lại trạng thái hoạt động bình thường
        logger.info("REST Request received to purchase product. Quantity requested: {}", quantity);

        if (quantity <= 0) {
            // 2. Cấp độ WARN: Cảnh báo hành vi bất thường/nghi vấn nhưng chưa làm sập app
            logger.warn("Transaction anomaly: User requested an invalid quantity: {}", quantity);
            return ResponseEntity.badRequest().body("Số lượng mua không hợp lệ.");
        }

        if (quantity > 100) {
            try {
                // Giả lập một lỗi nghiêm trọng vượt quá khả năng xử lý của kho
                throw new RuntimeException("Kho hàng bị quá tải hệ thống, không thể xuất xưởng.");
            } catch (Exception e) {
                // 3. Cấp độ ERROR: Ghi lại lỗi nghiêm trọng kèm theo đối tượng Exception (e)
                logger.error("Critical Failure: Out of stock or system overload for quantity {}. Error: {}",
                        quantity, e.getMessage(), e);
                return ResponseEntity.internalServerError().body("Hệ thống gặp sự cố: " + e.getMessage());
            }
        }

        logger.info("Transaction completed successfully for quantity: {}", quantity);
        return ResponseEntity.ok("Mua hàng thành công!");
    }
}