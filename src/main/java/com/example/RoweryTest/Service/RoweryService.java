package com.example.rowerytest.service;

import com.example.rowerytest.model.Rowery;
import com.example.rowerytest.repository.RoweryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor

public class RoweryService {
    private final RoweryRepository roweryRepository;

    public List<Rowery> getAllRowery() {
        return roweryRepository.findAll();
    }

    public Rowery addRowery(Rowery rowery) {
        return roweryRepository.save(rowery);
    }
}
