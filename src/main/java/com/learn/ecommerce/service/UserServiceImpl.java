package com.learn.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.ecommerce.dto.UserDto;
import com.learn.ecommerce.entities.User;
import com.learn.ecommerce.exception.EmailNotFoundException;
import com.learn.ecommerce.exception.UserNotFoundException;
import com.learn.ecommerce.repositories.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepository userRep;

	@Override
	public UserDto addUser(UserDto userDto) {
		User user = userRep.save(dtoToEntity(userDto));
		return entityToDto(user);
	}

	@Override
	public UserDto updateUser(String id, UserDto userDto) {
		/*User user=*/ userRep.findById(id).orElseThrow(()->new UserNotFoundException("User not found"));
		userDto.setId(id);
		User saveduser= userRep.save(dtoToEntity(userDto));
		return entityToDto(saveduser);
	}

	@Override
	public List<UserDto> getAllUsers() {
		return userRep.findAll().stream().map(u->entityToDto(u)).toList();
	}

	@Override
	public UserDto getById(String id) {
		return entityToDto(userRep.findById(id).orElseThrow(()->new UserNotFoundException("User not found")));
	}

	@Override
	public UserDto getByEmailId(String email) {
		return entityToDto(userRep.findByEmailId(email).orElseThrow(()->new EmailNotFoundException("no such emailid")));
	}

	@Override
	public List<UserDto> getByFirstName(String firstName) {
		return userRep.findByFirstName(firstName).stream().map(u->entityToDto(u)).toList();
	}

	@Override
	public UserDto entityToDto(User user) {
		UserDto userDto = new UserDto();
		userDto.setId(user.getId());
		userDto.setPassword(user.getPassword());
		userDto.setEmailId(user.getEmailId());
		userDto.setAge(user.getAge());
		userDto.setFirstName(user.getFirstName());
		userDto.setLastName(user.getLastName());
		userDto.setAddress(user.getAddress());
		return userDto;
	}

	@Override
	public User dtoToEntity(UserDto userDto) {
		User user =new User();
		user.setId(userDto.getId());
		user.setFirstName(userDto.getFirstName());
		user.setLastName(userDto.getLastName());
		user.setPassword(userDto.getPassword());
		user.setEmailId(userDto.getEmailId());
		user.setAge(userDto.getAge());
		return user;
		
	}

}
