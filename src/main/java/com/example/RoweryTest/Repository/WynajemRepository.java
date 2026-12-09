package com.example.rowerytest.repository;

import com.example.rowerytest.model.Rowery;
import com.example.rowerytest.model.Wynajem;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface WynajemRepository extends JpaRepository<Wynajem, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select w from Wynajem w where w.id = :id")
    Optional<Wynajem> findForUpdate(@Param("id") long id);

    List<Wynajem> findByRenter_Id(long renterId);
}
