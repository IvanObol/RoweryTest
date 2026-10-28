package com.example.rowerytest.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class StartWynajemRequest {
    @NotNull
    @Positive
    private Long roweryId;


    @NotNull
    @Positive
    private Long renterId;
}

