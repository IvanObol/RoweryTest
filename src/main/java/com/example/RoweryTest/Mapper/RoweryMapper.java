package com.example.RoweryTest.Mapper;

import com.example.RoweryTest.DTO.RoweryDto;
import com.example.RoweryTest.Modele.RoweryModel;
import org.springframework.stereotype.Component;

@Component
public class RoweryMapper {
    public RoweryDto toDto(RoweryModel roweryModel){
        RoweryDto roweryDto = new RoweryDto();
        roweryDto.setId(roweryModel.getId());
        roweryDto.setBikeStatus(roweryModel.getBikeStatus());
        roweryDto.setCurrentPrice(roweryModel.getCurrentPrice());
        roweryDto.setPricePerHour(roweryModel.getPricePerHour());
        roweryDto.setStartTime(roweryModel.getStartTime());
        roweryDto.setEndTime(roweryModel.getEndTime());
        roweryDto.setOwner(roweryModel.getOwner());
        return roweryDto;
    }
}
