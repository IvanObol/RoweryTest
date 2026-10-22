package com.example.rowerytest.controller;

import com.example.rowerytest.dto.RoweryDto;
import com.example.rowerytest.mapper.RoweryMapper;
import com.example.rowerytest.model.Rowery;
import com.example.rowerytest.service.RoweryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/rowery")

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

}
