package com.paneotech.visitafrica.dto;

import java.util.List;


public record PagedResponse<T>(
    List<T> data,
    long    total,
    int     page,
    int     size,
    int     totalPages
) {}

// ─── Tour DTOs ────────────────────────────────────────────────────────────────








// ─── Booking DTOs ─────────────────────────────────────────────────────────────



// ─── Inquiry DTOs ─────────────────────────────────────────────────────────────



// ─── Review DTOs ──────────────────────────────────────────────────────────────



// ─── Dashboard Stats ──────────────────────────────────────────────────────────


