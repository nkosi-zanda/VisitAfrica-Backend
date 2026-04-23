package com.paneotech.visitafrica.dto;

import com.paneotech.visitafrica.entity.Inquiry;

import java.math.BigDecimal;

public record InquiryDto(
        Long     id,
        Long     tourId,
        String   tourTitle,
        Long     operatorId,
        String   name,
        String   email,
        String   phone,
        String   message,
        String   travelDate,
        Integer  groupSize,
        BigDecimal budget,
        String   status,
        String   createdAt
) {
    public static InquiryDto from(Inquiry i) {
        return new InquiryDto(
                i.getId(),
                i.getTour() != null ? i.getTour().getId() : null,
                i.getTour() != null ? i.getTour().getTitle() : null,
                i.getOperator().getId(),
                i.getName(), i.getEmail(), i.getPhone(), i.getMessage(),
                i.getTravelDate() != null ? i.getTravelDate().toString() : null,
                i.getGroupSize(), i.getBudget(),
                i.getStatus().name(),
                i.getCreatedAt().toString()
        );
    }
}