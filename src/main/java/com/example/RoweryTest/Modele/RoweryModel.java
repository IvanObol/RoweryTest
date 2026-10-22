package com.example.RoweryTest.Modele;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "TypRowerow")

public class RoweryModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Typ roweru cant be empty")
    @Enumerated(EnumType.STRING)
    private TypRowerow typRowerow;

    @NotNull(message = "Price per hour cant be 0 zl")
    @DecimalMin(value = "0.00", message = "PricePerHour cant be bellow 0.01 zl")
    private BigDecimal pricePerHour;

    @NotNull(message = "Current Price cant be below 0.01 zl")
    @DecimalMin(value = "0.00", message = "Current Price cant be below 0.01 zl")
    private BigDecimal currentPrice;

    private LocalDateTime StartTime;

    private LocalDateTime EndTime;

    @Enumerated(EnumType.STRING)
    private BikeStatus bikeStatus;

    @ManyToOne
    @JoinColumn(name = "user-id")
    private ModelUser owner;



}
