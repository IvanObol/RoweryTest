package com.example.rowerytest.controller;

import com.example.rowerytest.dto.RoweryDto;
import com.example.rowerytest.mapper.RoweryMapper;
import com.example.rowerytest.model.Rowery;
import com.example.rowerytest.service.RoweryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/rowery")

public class RoweryController {
    private final RoweryService roweryService;
    private final RoweryMapper roweryMapper;

    @GetMapping
    public List<RoweryDto> getAllRowery() {
        List<Rowery> roweries = roweryService.getAllRowery();
        List<RoweryDto> roweryDtos = new ArrayList<>();
        for(Rowery rowery: roweries) {
            roweryDtos.add(roweryMapper.toDto(rowery));
        }
        return roweryDtos;
    }

    @GetMapping("/{id}")
    public RoweryDto getRoweryById(@PathVariable long id) {
        Rowery rowery = roweryService.find(id);
        return roweryMapper.toDto(rowery);
    }

    @GetMapping("/available")
    public List<RoweryDto> getAvailableRowery() {
        List<Rowery> bikes = roweryService.getAvailableStatus();
        List<RoweryDto> roweryDtos = new ArrayList<>();

        for(Rowery rowery: bikes) {
            roweryDtos.add(roweryMapper.toDto(rowery));
        }
        return roweryDtos;
    }

    @GetMapping("/rented")
    public List<RoweryDto> getRentedRowery() {
        List<Rowery> bikes = roweryService.getRentedStatus();
        List<RoweryDto> roweryDtos = new ArrayList<>();

        for(Rowery rowery: bikes) {
            roweryDtos.add(roweryMapper.toDto(rowery));
        }
        return roweryDtos;
    }

    @GetMapping("/broken")
    public List<RoweryDto> getBrokenRowery() {
        List<Rowery> bikes = roweryService.getBrokenStatus();
        List<RoweryDto> roweryDtos = new ArrayList<>();

        for(Rowery rowery: bikes) {
            roweryDtos.add(roweryMapper.toDto(rowery));
        }
        return roweryDtos;
    }

    @GetMapping("/price")

    public List<RoweryDto> getRoweryMaxPrice(@RequestParam BigDecimal price) {

        List<Rowery> bikes = roweryService.getAllByPricePerHourLessThanEqual(price);
        List<RoweryDto> roweryDtos = new ArrayList<>();

        for(Rowery rowery: bikes) {
            roweryDtos.add(roweryMapper.toDto(rowery));
        }
        return roweryDtos;
    }

}
