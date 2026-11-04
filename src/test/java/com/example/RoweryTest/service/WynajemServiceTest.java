package com.example.rowerytest.service;

import com.example.rowerytest.model.Wynajem;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WynajemServiceTest {
    @Test
    void oneStartedHourCostsTwenty() {
        LocalDateTime start = LocalDateTime.of(2026, 10, 29, 10,0);
        LocalDateTime end = start.plusMinutes(30);
        BigDecimal hourlyCost = new BigDecimal ("20.00");

        BigDecimal actualPrice = WynajemService.totalPrice(start, end, hourlyCost);

        assertEquals(new BigDecimal("20.00"), actualPrice);
    }
@Test
    void oneHourAndOneMinuteCosts40() {
        LocalDateTime start = LocalDateTime.of(2026, 10, 29, 10,0);
        LocalDateTime end = start.plusMinutes(61);
        BigDecimal hourlyCost = new BigDecimal ("20.00");

        BigDecimal actualPrice = WynajemService.totalPrice(start, end, hourlyCost);

        assertEquals(new BigDecimal("40.00"), actualPrice);
    }

    @Test
    void oneHourMinuteCosts20() {
        LocalDateTime start = LocalDateTime.of(2026, 10, 29, 10,0);
        LocalDateTime end = start.plusMinutes(60);
        BigDecimal hourlyCost = new BigDecimal ("20.00");

        BigDecimal actualPrice = WynajemService.totalPrice(start, end, hourlyCost);

        assertEquals(new BigDecimal("20.00"), actualPrice);
    }
}
