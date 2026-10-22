package com.example.rowerytest.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "Rowery")

public class Rowery {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Typ roweru cannot be empty")
    @Enumerated(EnumType.STRING)
    private TypRowerow typRowerow;

    @Enumerated(EnumType.STRING)
    private BikeStatus bikeStatus;

    @NotNull(message = "Price per hour cannot be 0 zl")
    @DecimalMin(value = "0.01", message = "PricePerHour cannot be below 0.01 zl")
    private BigDecimal pricePerHour;

    @ManyToOne
    @JoinColumn(name = "owner-id")
    private User owner;



}
