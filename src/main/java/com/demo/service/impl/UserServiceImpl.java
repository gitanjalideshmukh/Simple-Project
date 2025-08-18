package com.demo.service.impl;


import com.demo.dto.UserDto;
import com.demo.entity.User;
import com.demo.repository.UserRepository;
import com.demo.service.UserService;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;


@Service
public class UserServiceImpl implements UserService {


    private final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    //constructor injection


    private  final UserRepository userRepository;


    private final ModelMapper modelMapper;

// @Autowired is optional for one constructor

    public UserServiceImpl(UserRepository userRepository, ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.modelMapper= modelMapper;
    }


    @Override
    public UserDto createUser(UserDto userDto) {
        logger.info("Start: createUser()");
        User user = this.modelMapper.map(userDto, User.class);
        User savedUser = this.userRepository.save(user);
        logger.info("End: createUser()");
        AtomicReference<UserDto> userDto1 = new AtomicReference<>(this.modelMapper.map(savedUser, UserDto.class));
        return userDto1.get();
    }

    @Override
    public List<UserDto> getAllUsers() {
        logger.info("Star: getAllUsers()");
        List<User> allUsers = this.userRepository.findAll();
        List<UserDto> userDtos = allUsers.stream().map((user) -> this.modelMapper.map(user, UserDto.class)).collect(Collectors.toList());
        logger.info("End: getAllUsers()");
        return userDtos;
    }

    @Override
    public UserDto updateUser(UserDto userDto, Long userId) {
        logger.info("Start: updateUser() for userId: {}",userId);
        User user = this.userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User Not found for this Id"));
        user.setUserName(userDto.getUserName());
        user.setUserAddress(userDto.getUserAddress());
        user.setUserAge(userDto.getUserAge());
        user.setAadhaarCardNo(userDto.getAadhaarCardNo());
        user.setPanCardNo(userDto.getPanCardNo());
        User updatedUser = this.userRepository.save(user);
        logger.info("End: updateUser() for userId: {}",userId);

        return this.modelMapper.map(updatedUser, UserDto.class);
    }

    @Override
    public void deleteUser(Long userId) {
        logger.info("Start: deleteUser() for userId: {}",userId);
        User user = this.userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found for this id"));
        logger.info("End: deleteUser() for userId: {}",userId);
         this.userRepository.delete(user);


    }

    @Override
    public Optional<UserDto> getSingleUser(Long userId) {
        logger.info("Start: getSingleUser() for userId: {}",userId);
        User user = this.userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found for this id"));
        UserDto userDto = this.modelMapper.map(user, UserDto.class);
        logger.info("End: getSingleUser() for userId: {}",userId);
        return Optional.of(userDto);
    }











    // dto to entity
//    private User  dtoToUser(UserDto userDto){
//        return this.modelMapper.map(userDto, User.class);
//    }

    // entity to dto

//    private  UserDto userToDto(User user){
//         return this.modelMapper.map(user, UserDto.class);
//
//    }
}
