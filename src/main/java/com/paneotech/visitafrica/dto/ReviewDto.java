package com.paneotech.visitafrica.dto;

import com.paneotech.visitafrica.entity.Review;

public record ReviewDto(
        Long     id,
        Long     tourId,
        Long     userId,
        String   userName,
        Integer  rating,
        String   title,
        String   body,
        String   travelDate,
        Boolean  verifiedBooking,
        Integer  helpfulCount,
        String   createdAt
) {
    public static ReviewDto from(Review r) {
        return new ReviewDto(
                r.getId(), r.getTour().getId(), r.getUser().getId(),
                r.getUser().getName(),
                r.getRating(), r.getTitle(), r.getBody(),
                r.getTravelDate() != null ? r.getTravelDate().toString() : null,
                r.getVerifiedBooking(), r.getHelpfulCount(),
                r.getCreatedAt().toString()
        );
    }
}