package com.ex1;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FlashSaleService {

    private static final Logger logger = LoggerFactory.getLogger(FlashSaleService.class);

    public void applyDiscount(String userId, String code) {
        logger.info("Đang xử lý mã: {} cho user: {}", code, userId);

        try {
            if (code == null || code.trim().isEmpty()) {
                throw new IllegalArgumentException("Mã giảm giá không hợp lệ");
            }
            if ("EXPIRED".equalsIgnoreCase(code)) {
                throw new IllegalStateException("Mã giảm giá đã hết hạn");
            }


            logger.info("Thành công!");

        } catch (Exception e) {
            logger.error("Lỗi rồi!", e);
        }
    }
}
