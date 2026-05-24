package atmin.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@SuppressWarnings("unused")
public class InventoryService {

    public void updateStock(String productId, int qty) {
        log.info("Đang cập nhật kho cho sản phẩm: {} với số lượng: {}", productId, qty);

        if (qty < 0) {
            log.warn("Số lượng cập nhật không hợp lệ: {}", qty);
            throw new IllegalArgumentException("Số lượng không được âm");
        }
        // logic
    }
}