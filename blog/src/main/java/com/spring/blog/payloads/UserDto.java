package com.spring.blog.payloads;

import org.hibernate.validator.constraints.NotEmpty;

import io.micrometer.common.lang.NonNull;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor

@Setter
@Getter
public class UserDto {
	
	private int id;
	
	@NotEmpty
	@Size(min=4,  message  ="Username must be min of 4 characters !!")
	private String name;
	
	@Email(message = "Emaill address is not valid !!")
	private String email;
	
	@NotEmpty
	@Size(min = 3, max=10, message = "Password must be min of 3 character and maximum 10 charcters !!")

	private String password;
	
	@NotEmpty
	private String about;
	

}
