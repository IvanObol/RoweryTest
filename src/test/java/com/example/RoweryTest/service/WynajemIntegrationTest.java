package com.example.rowerytest.service;

import com.example.rowerytest.dto.StartWynajemRequest;
import com.example.rowerytest.dto.WynajemDto;
import com.example.rowerytest.exception.MissingRecordException;
import com.example.rowerytest.exception.RentalConflictException;
import com.example.rowerytest.mapper.WynajemMapper;
import com.example.rowerytest.model.BikeStatus;
import com.example.rowerytest.model.Rowery;
import com.example.rowerytest.model.TypRowerow;
import com.example.rowerytest.model.User;
import com.example.rowerytest.repository.RoweryRepository;
import com.example.rowerytest.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties = "spring.docker.compose.enabled=false")
@Transactional
public class WynajemIntegrationTest {
    @Autowired
    WynajemService wynajemService;

    @Autowired
    RoweryRepository roweryRepository;

    @Autowired
    UserRepository userRepository;

    @Test
    public void cannotRentUnavailableBike() {
        Rowery bike = new Rowery();
        bike.setTypRowerow(TypRowerow.MIEJSKI);
        bike.setBikeStatus(BikeStatus.RENTED);
        bike.setPricePerHour(new BigDecimal("20.00"));
        roweryRepository.save(bike);

        User user = new User();
        user.setUsername("Tester");
        user.setFirstName("Vanya");
        user.setLastName("Debil");
        user.setEmail("testervanya@gmail.com");
        userRepository.save(user);

        StartWynajemRequest request = new StartWynajemRequest();
        request.setRenterId(user.getId());
        request.setRoweryId(bike.getId());

        assertThrows(
                RentalConflictException.class,
                () -> wynajemService.startWynajem(request)
        );
    }

    @Test
    public void canRentAvailableBike() {
        Rowery bike = new Rowery();
        bike.setTypRowerow(TypRowerow.MIEJSKI);
        bike.setBikeStatus(BikeStatus.AVAILABLE);
        bike.setPricePerHour(new BigDecimal("20.00"));
        roweryRepository.save(bike);

        User user = new User();
        user.setUsername("Tester");
        user.setFirstName("Vanya");
        user.setLastName("Debil");
        user.setEmail("testervanya@gmail.com");
        userRepository.save(user);

        StartWynajemRequest request = new StartWynajemRequest();
        request.setRenterId(user.getId());
        request.setRoweryId(bike.getId());

        WynajemDto responce = wynajemService.startWynajem(request);
        assertNotNull(responce.getId());
        assertEquals(BikeStatus.RENTED, bike.getBikeStatus());
}

    @Test
    public void canFinishTheRent() {
        Rowery bike = new Rowery();
        bike.setTypRowerow(TypRowerow.MIEJSKI);
        bike.setBikeStatus(BikeStatus.AVAILABLE);
        bike.setPricePerHour(new BigDecimal("20.00"));
        roweryRepository.save(bike);

        User user = new User();
        user.setUsername("Tester");
        user.setFirstName("Vanya");
        user.setLastName("Debil");
        user.setEmail("testervanya@gmail.com");
        userRepository.save(user);

        StartWynajemRequest request = new StartWynajemRequest();
        request.setRenterId(user.getId());
        request.setRoweryId(bike.getId());

        WynajemDto StartedRental = wynajemService.startWynajem(request);

        WynajemDto finishRental = wynajemService.finishWynajem(StartedRental.getId());

        assertNotNull(finishRental.getEndTime());
        assertNotNull(finishRental.getTotalPrice());
        assertEquals(BikeStatus.AVAILABLE, bike.getBikeStatus());
        assertThrows(
                RentalConflictException.class,
                () -> wynajemService.finishWynajem(StartedRental.getId())
        );



    }
    @Test
    public void cannotFinishMissingRental() {
        long missingRentalId = 1;

        assertThrows(
                MissingRecordException.class,
                () -> wynajemService.finishWynajem(missingRentalId)
        );


    }
}
