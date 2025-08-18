package com.demo.service;

import com.demo.dto.UserDto;

import java.util.List;
import java.util.Optional;

public interface UserService {

    UserDto createUser(UserDto userDto);

    List<UserDto> getAllUsers();

    UserDto updateUser(UserDto userDto, Long userId);


    void deleteUser(Long userId);

    Optional<UserDto> getSingleUser(Long userId);
}
