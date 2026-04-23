package com.paneotech.visitafrica.dto;

import com.paneotech.visitafrica.entity.Tour;

import java.math.BigDecimal;
import java.util.List;

public record TourDto(
        Long         id,
        String       title,
        String       slug,
        String       description,
        String       shortDescription,
        BigDecimal price,
        BigDecimal   originalPrice,
        String       currency,
        Integer      duration,
        String       durationUnit,
        String       location,
        String       country,
        String       region,
        List<String> images,
        BigDecimal   rating,
        Integer      reviewCount,
        String       category,
        String       difficulty,
        Integer      groupSize,
        Integer      minAge,
        Boolean      isInstantBook,
        String       bookingType,
        Boolean      featured,
        List<String> highlights,
        List<String> tags,
        OperatorSummary operator,
        String       createdAt
) {
    public static TourDto from(Tour t) {
        return new TourDto(
                t.getId(), t.getTitle(), t.getSlug(),
                t.getDescription(), t.getShortDescription(),
                t.getPrice(), t.getOriginalPrice(), t.getCurrency(),
                t.getDuration(), t.getDurationUnit(),
                t.getLocation(), t.getCountry(), t.getRegion(),
                t.getImages(), t.getRating(), t.getReviewCount(),
                t.getCategory(), t.getDifficulty(), t.getGroupSize(), t.getMinAge(),
                t.getIsInstantBook(), t.getBookingType(), t.getFeatured(),
                t.getHighlights(), t.getTags(),
                t.getOperator() != null ? OperatorSummary.from(t.getOperator()) : null,
                t.getCreatedAt().toString()
        );
    }
}
