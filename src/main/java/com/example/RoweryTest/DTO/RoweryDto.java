package com.example.RoweryTest.DTO;

import com.example.RoweryTest.Modele.BikeStatus;
import com.example.RoweryTest.Modele.ModelUser;
import com.example.RoweryTest.Modele.TypRowerow;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data

public class RoweryDto {
    private BigDecimal pricePerHour;
    private BigDecimal currentPrice;
    private LocalDateTime StartTime;
    private LocalDateTime EndTime;
    private BikeStatus bikeStatus;
    private ModelUser owner;
    private TypRowerow typRowerow;
    private Long id;
}
