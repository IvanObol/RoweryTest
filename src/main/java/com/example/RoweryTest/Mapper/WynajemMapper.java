package com.example.rowerytest.mapper;

import com.example.rowerytest.dto.WynajemDto;
import com.example.rowerytest.model.Wynajem;
import org.springframework.stereotype.Component;

@Component

public class WynajemMapper {
    public WynajemDto toDto(Wynajem wynajem) {
        WynajemDto wynajemDto = new WynajemDto();

     wynajemDto.setCurrentPrice(wynajem.getCurrentPrice());
     wynajemDto.setPricePerHour(wynajem.getPricePerHour());
     wynajemDto.setStartTime(wynajem.getStartTime());
     wynajemDto.setEndTime(wynajem.getEndTime());
     return wynajemDto;
}
}
