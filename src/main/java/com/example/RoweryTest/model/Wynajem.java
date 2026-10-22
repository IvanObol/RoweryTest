package com.example.rowerytest.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "Wynajem")

public class Wynajem {
    @Id
    private Long id;

    @NotNull(message = "Price per hour cannot be 0 zl")
    @DecimalMin(value = "0.01", message = "PricePerHour cannot be below 0.01 zl")
    private BigDecimal pricePerHour;

    @NotNull(message = "Current Price cannot be below 0.01 zl")
    @DecimalMin(value = "0.01", message = "Current Price cannot be below 0.01 zl")
    private BigDecimal currentPrice;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    @ManyToOne
    @JoinColumn(name = "user-id")
    private User renter;

}
