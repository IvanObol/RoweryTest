package com.example.rowerytest.dto;

import com.example.rowerytest.model.TypRowerow;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;
import java.text.DecimalFormat;

@Data
public class CreateRowerRequest {
    @NotNull
    private TypRowerow typRowerow;

    @NotNull
    @DecimalMin(value = "0.01", message = "Price must be at least 0.01")
    private BigDecimal pricePerHour;
}
