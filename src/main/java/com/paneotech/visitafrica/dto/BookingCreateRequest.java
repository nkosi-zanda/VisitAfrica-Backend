package com.paneotech.visitafrica.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


    public record BookingCreateRequest(
            @NotNull Long    tourId,
            @Min(1)  Integer adults,
            Integer          children,
            @NotBlank String startDate,
            @NotBlank String contactName,
            @Email @NotBlank String contactEmail,
            @NotBlank String contactPhone,
            String           specialRequests
    ) {}
