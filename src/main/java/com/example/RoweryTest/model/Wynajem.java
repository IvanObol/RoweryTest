package com.example.rowerytest.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.aspectj.weaver.ast.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "Wynajem")

public class Wynajem {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    @NotNull(message = "Price per hour cannot be 0 zl")
    @DecimalMin(value = "0.01", message = "PricePerHour cannot be below 0.01 zl")
    private BigDecimal pricePerHour;

    @DecimalMin(value = "0.01", message = "Current Price cannot be below 0.01 zl")
    private BigDecimal totalPrice;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    @ManyToOne(optional = false)
    @JoinColumn(name = "rowery_id", nullable = false)
    private Rowery rowery;



    @ManyToOne(optional = false)
    @JoinColumn(name = "user-id", nullable = false)
    private User renter;

}
