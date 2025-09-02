package com.learn.ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.ecommerce.dto.UserDto;
import com.learn.ecommerce.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@PostMapping
	public ResponseEntity<UserDto> addUser(@RequestBody @Valid UserDto userDto){
		return new ResponseEntity<UserDto>(userService.addUser(userDto),HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<UserDto> updateUser(@RequestBody @Valid UserDto ud, @PathVariable String id){
		return new ResponseEntity<UserDto>(userService.updateUser(id, ud),HttpStatus.OK);
	}
	
	@GetMapping
	public ResponseEntity<List<UserDto>> getAllUser(){
		return new ResponseEntity<List<UserDto>>(userService.getAllUsers(),HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<UserDto> getById(@PathVariable String id){
		return new ResponseEntity<UserDto>(userService.getById(id),HttpStatus.FOUND);
	}
	
	@GetMapping("/email/{em}")
	public ResponseEntity<UserDto> getByEmail(@PathVariable String em){
		return new ResponseEntity<UserDto>(userService.getByEmailId(em),HttpStatus.FOUND);
	}
	
	@GetMapping("/name/{na}")
	public ResponseEntity<List<UserDto>> getByFirstName(@PathVariable String na){
		return new ResponseEntity<List<UserDto>>(userService.getByFirstName(na), HttpStatus.FOUND);
	}
}
