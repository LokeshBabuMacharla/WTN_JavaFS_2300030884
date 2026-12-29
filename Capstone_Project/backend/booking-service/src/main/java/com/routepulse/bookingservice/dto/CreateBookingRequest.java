package com.routepulse.bookingservice.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record CreateBookingRequest(
    @NotNull Long userId,
    @NotNull Long scheduleId,
    @NotNull LocalDate journeyDate,
    @NotEmpty List<String> seats,
    String boardingPoint,
    String droppingPoint,
    BigDecimal seatFare,
    String promoCode
) {}
