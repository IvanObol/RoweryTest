package com.example.RoweryTest.Service;

import com.example.RoweryTest.Modele.ModelUser;
import com.example.RoweryTest.Modele.RoweryModel;
import com.example.RoweryTest.Repository.RoweryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor

public class WynajemService {
    private final RoweryRepository roweryRepository;

    public List<RoweryModel> getAllRower() {
        return (List<RoweryModel>) roweryRepository.findAll();
    }

    public ModelUser addRowery(RoweryModel roweryModel) {
        return roweryRepository.save(roweryModel).getOwner();
    }
}
