package com.example.rowerytest.controller;

import com.example.rowerytest.dto.StartWynajemRequest;
import com.example.rowerytest.dto.WynajemDto;

import com.example.rowerytest.service.WynajemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/wynajem")

public class WynajemController {
    private final WynajemService wynajem;

   @PostMapping
   @ResponseStatus(HttpStatus.CREATED)
    public WynajemDto startWynajem(@Valid @RequestBody StartWynajemRequest request) {
        return wynajem.startWynajem(request);
    }
    @PostMapping("/{id}/finish")
    public WynajemDto finishWynajem(@PathVariable Long id) {
        return wynajem.finishWynajem(id);
    }

    @GetMapping
    public List<WynajemDto> findWynajemByRenterId(@RequestParam Long renterId){
       return wynajem.findWynajemByRenterId(renterId);
    }
}
