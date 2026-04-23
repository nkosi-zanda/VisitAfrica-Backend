package com.paneotech.visitafrica.dto;

import java.math.BigDecimal;

public record DashboardStatsDto(
        long       totalTours,
        long       totalBookings,
        long       totalInquiries,
        BigDecimal totalRevenue,
        long       pendingBookings,
        long       newInquiries,
        double     avgRating
) {}