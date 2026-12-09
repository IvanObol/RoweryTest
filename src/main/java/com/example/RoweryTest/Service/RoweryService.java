package com.example.rowerytest.service;

import com.example.rowerytest.exception.InvalidPriceException;
import com.example.rowerytest.exception.MissingRecordException;
import com.example.rowerytest.mapper.RoweryMapper;
import com.example.rowerytest.model.BikeStatus;
import com.example.rowerytest.model.Rowery;
import com.example.rowerytest.repository.RoweryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor

public class RoweryService {
    private final RoweryRepository roweryRepository;
    private final RoweryMapper roweryMapper;

    public List<Rowery> getAllRowery() {
        return roweryRepository.findAll();
    }

    public Rowery addRowery(Rowery rowery) {
        return roweryRepository.save(rowery);
    }
    public Rowery find(Long id) {
        Rowery rowery = roweryRepository.findById(id)
                .orElseThrow(() -> new MissingRecordException("Rower not found: " + id));
        return rowery;
    }


    public List<Rowery> getAvailableStatus() {
        return roweryRepository.findAllByBikeStatus(BikeStatus.AVAILABLE);
    }

    public List<Rowery> getRentedStatus() {
        return roweryRepository.findAllByBikeStatus(BikeStatus.RENTED);
    }

    public List<Rowery> getBrokenStatus() {
        return roweryRepository.findAllByBikeStatus(BikeStatus.BROKEN);
    }

    public List<Rowery> getAllByPricePerHourLessThanEqual(BigDecimal price) {
        if (price.compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidPriceException("Price below 0" + price);
        }
        return roweryRepository.findAllByPricePerHourLessThanEqual(price);
    }


}

