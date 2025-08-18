package com.demo.controller;

import com.demo.dto.UserDto;

import com.demo.service.UserService;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api")
public class UserController {

private  final Logger logger = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/users")
    public ResponseEntity<UserDto> createCategory( @Valid @RequestBody UserDto userDto){
        logger.info("Start: createUser()");
        UserDto userDto1 = this.userService.createUser(userDto);
        logger.info("End: createUser()");
        return new ResponseEntity<>(userDto1, HttpStatus.CREATED);
    }

    @PutMapping("/users/{userId}")
    public ResponseEntity<UserDto> updateUser( @Valid @RequestBody UserDto userDto,@PathVariable Long userId){
        logger.info("Start: updateUser() for userId: {}",userId);
        UserDto userDto1 = this.userService.updateUser(userDto, userId);
        logger.info("End: updateUser() for userId: {}",userId);
        return new ResponseEntity<>(userDto1,HttpStatus.OK);
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<UserDto> getSingleUser(@PathVariable Long userId){
        logger.info("Start: getSingleUser() for userId: {}",userId);
        Optional<UserDto> singleUser = this.userService.getSingleUser(userId);
        logger.info("End: getSingleUser() for userId: {}",userId);
       return new ResponseEntity<>(singleUser.get(),HttpStatus.OK);

    }

    @GetMapping("/users")
    public ResponseEntity<List<UserDto>> getAllUsers(){
        logger.info("Start: getAllUser()");
        List<UserDto> allUsers = this.userService.getAllUsers();
        logger.info("End: getAllUsers");
        return new ResponseEntity<>(allUsers,HttpStatus.OK);
    }

    @DeleteMapping("/users/{userId}")
    public ResponseEntity<String> deleteUser(@PathVariable Long userId){
        logger.info("Start: deleteUser() for userId: {}",userId);
        this.userService.deleteUser(userId);
        logger.info("End: deleteUser() for userId: {}",userId);
        return new ResponseEntity<>("User deleted Successfully !!",HttpStatus.OK);
    }
}
