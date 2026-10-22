package com.example.RoweryTest.Controller;

import com.example.RoweryTest.DTO.UserDto;
import com.example.RoweryTest.Mapper.UserMapper;
import com.example.RoweryTest.Modele.ModelUser;
import com.example.RoweryTest.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.Banner;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")

public class UserController {
    private final UserService userService;
    private final UserMapper userMapper;

    @GetMapping
    public List<UserDto> getAllUsers(){
        List<ModelUser> modelUsers = userService.getAllUsers();
        List<UserDto> userDtos = new ArrayList<>();
        for (ModelUser user : modelUsers) {
            userDtos.add(userMapper.toDto(user));
        }
        return userDtos;
    }
}
