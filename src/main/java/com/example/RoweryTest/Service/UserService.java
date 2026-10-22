package com.example.RoweryTest.Service;

import com.example.RoweryTest.DTO.UserDto;
import com.example.RoweryTest.Modele.ModelUser;
import com.example.RoweryTest.Repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.Banner;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor

public class UserService {
    private final UserRepository userRepository;

    public List<ModelUser> getAllUsers() {
        return (List<ModelUser>) userRepository.findAll();
    }

    public ModelUser addUser(ModelUser modelUser) {
        return userRepository.save(modelUser);
    }
}
