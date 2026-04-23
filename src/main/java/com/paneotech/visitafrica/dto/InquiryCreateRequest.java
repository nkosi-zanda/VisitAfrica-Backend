package com.paneotech.visitafrica.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record InquiryCreateRequest(
        Long     tourId,
        @NotNull Long     operatorId,
        @NotBlank String  name,
        @Email @NotBlank String email,
        String   phone,
        @NotBlank String  message,
        String   travelDate,
        Integer  groupSize,
        Double   budget
) {}
