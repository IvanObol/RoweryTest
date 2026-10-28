package com.example.rowerytest.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class WynajemDto {
    private BigDecimal pricePerHour;
    private BigDecimal totalPrice;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Long id;
    private Long roweryId;
    private Long renterId;
}
