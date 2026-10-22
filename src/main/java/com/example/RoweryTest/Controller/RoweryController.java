package com.example.RoweryTest.Controller;

import com.example.RoweryTest.DTO.RoweryDto;
import com.example.RoweryTest.Mapper.RoweryMapper;
import com.example.RoweryTest.Modele.RoweryModel;
import com.example.RoweryTest.Service.WynajemService;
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
    private final WynajemService wynajemService;
    private final RoweryMapper roveryMapper;

    @GetMapping
    public List<RoweryDto> getAllRowery() {
        List<RoweryModel> roweryModels = new ArrayList<>();
        List<RoweryDto> roweryDtos = new ArrayList<>();
        for(RoweryModel rowery: roweryModels) {
            roweryDtos.add(roveryMapper.toDto(rowery));
        }
        return roweryDtos;
    }

}
