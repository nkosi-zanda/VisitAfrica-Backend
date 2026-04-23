package com.paneotech.visitafrica.dto;

import com.paneotech.visitafrica.entity.Booking;

import java.math.BigDecimal;

public record BookingDto(
        Long       id,
        Long       tourId,
        String     tourTitle,
        String     status,
        BigDecimal totalPrice,
        String     currency,
        Integer    adults,
        Integer    children,
        String     startDate,
        String     contactName,
        String     contactEmail,
        String     contactPhone,
        String     specialRequests,
        String     createdAt
) {
    public static BookingDto from(Booking b) {
        return new BookingDto(
                b.getId(),
                b.getTour().getId(),
                b.getTour().getTitle(),
                b.getStatus().name(),
                b.getTotalPrice(), b.getCurrency(),
                b.getAdults(), b.getChildren(),
                b.getStartDate().toString(),
                b.getContactName(), b.getContactEmail(), b.getContactPhone(),
                b.getSpecialRequests(),
                b.getCreatedAt().toString()
        );
    }
}