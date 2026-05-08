package com.salon.products.dto;

import java.math.BigDecimal;

public record BeautyServiceRequest(
        String name,
        String description,
        BigDecimal price,
        Integer durationMinutes,
        Boolean active
) {
}
