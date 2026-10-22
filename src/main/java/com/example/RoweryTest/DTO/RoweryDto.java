package com.example.rowerytest.dto;

import com.example.rowerytest.model.BikeStatus;
import com.example.rowerytest.model.User;
import com.example.rowerytest.model.TypRowerow;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data

public class RoweryDto {
    private BigDecimal pricePerHour;
    private BikeStatus bikeStatus;
    private User owner;
    private TypRowerow typRowerow;
    private Long id;
}
