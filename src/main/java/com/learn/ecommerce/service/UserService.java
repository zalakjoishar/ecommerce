package com.learn.ecommerce.service;

import java.util.List;

import com.learn.ecommerce.dto.UserDto;
import com.learn.ecommerce.entities.User;

public interface UserService {
	UserDto addUser(UserDto userDto);
	UserDto updateUser(String id,UserDto userDto);
	List<UserDto> getAllUsers();
	UserDto getById(String id);
	UserDto getByEmailId(String email);
	List<UserDto> getByFirstName(String firstName);
	UserDto entityToDto(User user);
	User dtoToEntity(UserDto userDto);
}