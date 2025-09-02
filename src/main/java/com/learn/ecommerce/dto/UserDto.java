package com.learn.ecommerce.dto;

import com.learn.ecommerce.entities.Address;
import com.learn.ecommerce.validators.PasswordMatch;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@PasswordMatch
public class UserDto {
	private String id;
	@NotNull
	@NotBlank(message="Enter first name")
	@Size(min=2, max=20,message="enter valid name")
	private String firstName;
	@NotNull
	@NotBlank(message="Enter last name")
	@Size(min=2, max=20,message="enter valid name")
	private String lastName;
	@Pattern(regexp = "^(?=.*\\d)(?=.*[A-Z])(?=.*[a-z])(?=.*[^\\w\\d\\s:])([^\\s]){8,16}$",message = "invalid pattern")
	private String password;
	private String confirmPassword;
	@Pattern(regexp="^((?!\\.)[\\w\\-_.]*[^.])(@\\w+)(\\.\\w+(\\.\\w+)?[^.\\W])$")
	private String emailId;
	@Min(5)
	@Max(70)
	private int age;
	private Address address;
}
