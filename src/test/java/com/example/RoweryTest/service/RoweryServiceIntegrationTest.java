package com.example.rowerytest.service;

import com.example.rowerytest.dto.BikeSummaryDto;
import com.example.rowerytest.exception.InvalidPriceException;
import com.example.rowerytest.model.BikeStatus;
import com.example.rowerytest.model.Rowery;
import com.example.rowerytest.model.TypRowerow;
import com.example.rowerytest.repository.RoweryRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties = "spring.docker.compose.enabled=false")
@Transactional
public class RoweryServiceIntegrationTest {
    @Autowired
    private RoweryService roweryService;
    @Autowired
    private RoweryRepository roweryRepository;

    @Test
    void rejectsInvalidPrice() {
       BigDecimal invalidPrice = new BigDecimal("-1");

       assertThrows(
               InvalidPriceException.class,
               () -> roweryService.getAllByPricePerHourLessThanEqual(invalidPrice)
       );
    }
    @Test
    void testingTheZeroPrice() {
        BigDecimal zeroPrice = new BigDecimal("0.00");

        assertDoesNotThrow(
                () -> roweryService.getAllByPricePerHourLessThanEqual(zeroPrice)
        );
    }
    @Test
    void findsBikesAtOrBelowZero(){
        Rowery bike20 = new Rowery();
        bike20.setTypRowerow(TypRowerow.MIEJSKI);
        bike20.setBikeStatus(BikeStatus.RENTED);
        bike20.setPricePerHour(new BigDecimal("20.00"));
        roweryRepository.save(bike20);

        Rowery bike30 = new Rowery();
        bike30.setTypRowerow(TypRowerow.SPORTOWY);
        bike30.setBikeStatus(BikeStatus.AVAILABLE);
        bike30.setPricePerHour(new BigDecimal("30.00"));
        roweryRepository.save(bike30);

        Rowery bike40 = new Rowery();
        bike40.setTypRowerow(TypRowerow.GORNY);
        bike40.setBikeStatus(BikeStatus.BROKEN);
        bike40.setPricePerHour(new BigDecimal("40.00"));
        roweryRepository.save(bike40);

        List<Rowery> result =
                roweryService.getAllByPricePerHourLessThanEqual(
                        new BigDecimal("30.00")
                );

        assertEquals(2, result.size());
        assertTrue(result.contains(bike20));
        assertTrue(result.contains(bike30));
        assertFalse(result.contains(bike40));
    }
}
