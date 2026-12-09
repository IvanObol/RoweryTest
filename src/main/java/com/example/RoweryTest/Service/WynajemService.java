package com.example.rowerytest.service;

import com.example.rowerytest.dto.StartWynajemRequest;
import com.example.rowerytest.dto.WynajemDto;
import com.example.rowerytest.exception.MissingRecordException;
import com.example.rowerytest.exception.RentalConflictException;
import com.example.rowerytest.mapper.WynajemMapper;
import com.example.rowerytest.model.BikeStatus;
import com.example.rowerytest.model.Rowery;
import com.example.rowerytest.model.User;
import com.example.rowerytest.model.Wynajem;
import com.example.rowerytest.repository.RoweryRepository;
import com.example.rowerytest.repository.UserRepository;
import com.example.rowerytest.repository.WynajemRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor


public class WynajemService {
    private final WynajemRepository wynajemRepository;
    private final RoweryRepository roweryRepository;
    private final UserRepository userRepository;
    private final WynajemMapper wynajemMapper;
    private final Clock clock;


    public List<Wynajem> getWynajem() {
        return wynajemRepository.findAll();
    }

    public Wynajem addWynajem(Wynajem wynajem) {
        return wynajemRepository.save(wynajem);
    }



    public WynajemDto startWynajem(StartWynajemRequest request) {
        Rowery bike = roweryRepository.findForUpdate(request.getRoweryId())
                .orElseThrow(() -> new MissingRecordException("Rowery id not found"));

        User user = userRepository.findById(request.getRenterId())
                .orElseThrow(() -> new MissingRecordException("User id not found"));

        if(bike.getBikeStatus() != BikeStatus.AVAILABLE) {
            throw new RentalConflictException("Bike is not available");
        }

        Wynajem rental = new Wynajem();
        rental.setRowery(bike);
        rental.setRenter(user);
        rental.setPricePerHour(bike.getPricePerHour());
        rental.setStartTime(LocalDateTime.now(clock));
        bike.setBikeStatus(BikeStatus.RENTED);
        Wynajem saveRental = wynajemRepository.save(rental);
        WynajemDto response = wynajemMapper.toDto(saveRental);
        return response;
    }

    public WynajemDto finishWynajem(long id) {
        Wynajem rental = wynajemRepository.findForUpdate(id)
                .orElseThrow(() -> new MissingRecordException("Wynajem id not found" + id));
        if(rental.getEndTime() != null) {
            throw new RentalConflictException("Rent is already closed");
        }
        LocalDateTime finishedAt = LocalDateTime.now(clock);
        BigDecimal totalPrice = totalPrice(rental.getStartTime(),finishedAt,
                rental.getPricePerHour());
        rental.setEndTime(finishedAt);
        rental.setTotalPrice(totalPrice);
        rental.getRowery().setBikeStatus(BikeStatus.AVAILABLE);
        return wynajemMapper.toDto(rental);
    }

    public static BigDecimal totalPrice(LocalDateTime start, LocalDateTime end, BigDecimal price) {
        if(end.isBefore(start)) {
            throw new RentalConflictException("End time cannot be before start time");
        }
        Duration duration = Duration.between(start, end);
        long hours = duration.toHours();
        if(duration.compareTo(Duration.ofHours(hours)) > 0) {
            hours++;
        }
        hours = Math.max(1, hours);
        return price.multiply(BigDecimal.valueOf(hours)).setScale(2, RoundingMode.HALF_UP);
    }

    public List<WynajemDto> findWynajemByRenterId(long renterId) {
        User renter = userRepository.findById(renterId)
                .orElseThrow(() -> new MissingRecordException("User id not found" + renterId));

        List<Wynajem> rentals = wynajemRepository.findByRenter_Id(renterId);

        List<WynajemDto> result = new ArrayList<>();

        for(Wynajem rental : rentals) {
            result.add(wynajemMapper.toDto(rental));
        }
        return result;
    }
}
