package com.example.rowerytest.mapper;

import com.example.rowerytest.dto.UserDto;
import com.example.rowerytest.model.User;
import org.springframework.stereotype.Component;


@Component
public class UserMapper {
    public UserDto toDto(User user) {
        UserDto userDto = new UserDto();
        userDto.setEmail(user.getEmail());
        userDto.setFirstName(user.getFirstName());
        userDto.setLastName(user.getLastName());
        userDto.setId(user.getId());
        return userDto;
    }
}
