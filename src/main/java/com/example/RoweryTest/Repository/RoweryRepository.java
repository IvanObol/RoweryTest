package com.example.rowerytest.repository;

import com.example.rowerytest.model.BikeStatus;
import com.example.rowerytest.model.Rowery;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface RoweryRepository extends JpaRepository<Rowery, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select i from Rowery i where i.id = :id")
    Optional<Rowery> findForUpdate(@Param("id") long id);
    List<Rowery> findAllByBikeStatus(BikeStatus bikeStatus);

    List<Rowery> findAllByPricePerHourLessThanEqual(BigDecimal price);
}





