package com.spring.blog.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.spring.blog.payloads.UserDto;
import com.spring.blog.entity.User;

public interface UserService {
	
	UserDto createUser(UserDto user);
	
	UserDto updateUser(UserDto user, Integer userId);
	
	UserDto getUserById(Integer userId);
	
	List <UserDto> getAllUsers();
	
	void deleteUser(Integer userId);
	

}
