package com.salon.products.dto;

import com.salon.products.model.BeautyService;
import java.math.BigDecimal;

public record BeautyServiceResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        Integer durationMinutes,
        Boolean active
) {
    public static BeautyServiceResponse from(BeautyService service) {
        return new BeautyServiceResponse(
                service.getId(),
                service.getName(),
                service.getDescription(),
                service.getPrice(),
                service.getDurationMinutes(),
                service.getActive()
        );
    }
}
