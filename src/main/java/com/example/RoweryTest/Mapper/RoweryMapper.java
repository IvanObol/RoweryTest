package com.example.rowerytest.mapper;

import com.example.rowerytest.dto.RoweryDto;
import com.example.rowerytest.model.Rowery;
import org.springframework.stereotype.Component;

@Component
public class RoweryMapper {
    public RoweryDto toDto(Rowery rowery){
        RoweryDto roweryDto = new RoweryDto();
        roweryDto.setId(rowery.getId());
        roweryDto.setBikeStatus(rowery.getBikeStatus());
        roweryDto.setOwner(rowery.getOwner());
        roweryDto.setTypRowerow(rowery.getTypRowerow());
        roweryDto.setPricePerHour(rowery.getPricePerHour());
        return roweryDto;
    }
}
