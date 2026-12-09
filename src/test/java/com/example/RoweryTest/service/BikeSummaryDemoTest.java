package com.example.rowerytest.service;

import com.example.rowerytest.dto.BikeSummaryDemo;
import com.example.rowerytest.dto.BikeSummaryDto;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static com.example.rowerytest.dto.BikeSummaryDemo.filterByMaxPrice;

public class BikeSummaryDemoTest {
    @Test
    void includesBikeAtPriceLimit() {
        List<BikeSummaryDto> bikes = List.of(
                new BikeSummaryDto(1l, new BigDecimal("20.00")),
                new BikeSummaryDto(5l, new BigDecimal("29.99")),
                new BikeSummaryDto(2l, new BigDecimal("30.00")),
                new BikeSummaryDto(3l, new BigDecimal("30.01")),
                new BikeSummaryDto(4l, new BigDecimal("40.00")));

        List<BikeSummaryDto> filteredBikes = filterByMaxPrice(bikes, new BigDecimal ("30.00"));

        assertEquals(3, filteredBikes.size());
        assertEquals(1L, filteredBikes.get(0).getId());
        assertEquals(5L, filteredBikes.get(1).getId());
        assertEquals(2L, filteredBikes.get(2).getId());
        assertEquals(5, bikes.size());
    }

    @Test
    void returnsEmptyListBikesBelowLimit() {
        List<BikeSummaryDto> bikes = List.of(
                new BikeSummaryDto(1l, new BigDecimal("20.00")),
                new BikeSummaryDto(5l, new BigDecimal("29.99")),
                new BikeSummaryDto(2l, new BigDecimal("30.00")),
                new BikeSummaryDto(3l, new BigDecimal("30.01")),
                new BikeSummaryDto(4l, new BigDecimal("40.00")));

        List<BikeSummaryDto> filteredBikes = filterByMaxPrice(bikes, new BigDecimal ("10.00"));

        assertEquals(0, filteredBikes.size());
    }

}

