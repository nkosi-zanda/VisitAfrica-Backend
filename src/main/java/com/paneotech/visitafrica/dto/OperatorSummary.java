package com.paneotech.visitafrica.dto;

import com.paneotech.visitafrica.entity.User;

public record OperatorSummary(
        Long    id,
        String  name,
        String  email,
        boolean verified
) {
    public static OperatorSummary from(User u) {
        return new OperatorSummary(u.getId(), u.getName(), u.getEmail(), true);
    }
}