package com.paneotech.visitafrica.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

public record TourCreateRequest(
        @NotBlank String       title,
        @NotBlank String       description,
        String                 shortDescription,
        @NotNull BigDecimal price,
        BigDecimal             originalPrice,
        @NotNull  Integer      duration,
        String                 durationUnit,
        @NotBlank String       location,
        @NotBlank String       country,
        String                 region,
        @NotBlank String       category,
        String                 difficulty,
        Integer                groupSize,
        Integer                minAge,
        Boolean                isInstantBook,
        Boolean                featured,
        List<String> images,
        List<String>           highlights,
        List<String>           tags
) {}
