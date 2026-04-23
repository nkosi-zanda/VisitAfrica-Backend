package com.paneotech.visitafrica.dto;

import java.math.BigDecimal;

public record TourSearchRequest(
        String     search,
        String     country,
        String     category,
        String     difficulty,
        String     bookingType,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        Integer    duration,
        String     sortBy,
        Integer    page,
        Integer    size
) {}