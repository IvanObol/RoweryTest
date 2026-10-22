package com.example.RoweryTest.Mapper;

import com.example.RoweryTest.DTO.UserDto;
import com.example.RoweryTest.Modele.ModelUser;
import org.springframework.stereotype.Component;


@Component
public class UserMapper {
    public UserDto toDto(ModelUser modelUser) {
        UserDto userDto = new UserDto();
        userDto.setEmail(modelUser.getEmail());
        userDto.setFirstName(modelUser.getFirsName());
        userDto.setLastName(modelUser.getLastName());
        userDto.setId(Long.valueOf(modelUser.getId()));
        return userDto;
    }
}
