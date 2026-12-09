package com.example.rowerytest.dto;

import java.math.BigDecimal;

public class BikeSummaryDto {
    private Long id;
    private BigDecimal pricePerHour;
    public BikeSummaryDto(long id, BigDecimal pricePerHour) {
        this.id = id;
        this.pricePerHour = pricePerHour;
    }
    public BigDecimal getPricePerHour() {
        return pricePerHour;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPricePerHour(BigDecimal pricePerHour) {
        this.pricePerHour = pricePerHour;
    }
}
