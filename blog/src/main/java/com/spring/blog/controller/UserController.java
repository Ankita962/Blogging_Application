package com.spring.blog.controller;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.spring.blog.payloads.ApiResponse;
import com.spring.blog.payloads.UserDto;
import com.spring.blog.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")  // ✅ plural (recommended for REST)
public class UserController {

    @Autowired
    private UserService userService;

    // ✅ POST - Create User
    @PostMapping("/create")
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto userDto) {
        UserDto createdUser = this.userService.createUser(userDto);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    // ✅ PUT - Update User
    @PutMapping("/{userId}")
    public ResponseEntity<UserDto> updateUser(@Valid @RequestBody UserDto userDto, @PathVariable Integer userId) {
        UserDto updatedUser = this.userService.updateUser(userDto, userId);
        return ResponseEntity.ok(updatedUser);
    }

    // ✅ DELETE - Delete User
    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse>deleteUser(@PathVariable("userId") Integer userId) {
        this.userService.deleteUser(userId);
        return new ResponseEntity(new ApiResponse("User Deleted SuccessFully",true), HttpStatus.OK);
    }
    
   //GET-userget
    @GetMapping("/getAll")
    public ResponseEntity<List<UserDto>> getAllUsers(){
    	return ResponseEntity.ok(this.userService.getAllUsers());
    }
    
    
  //GET-usergetc
    @GetMapping("/get/{userId}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Integer userId){
    	return ResponseEntity.ok(this.userService.getUserById(userId));
    }
    
    
}
