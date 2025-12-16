package com.hc.register_service.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AccountInputDto(
		@NotBlank(message = "username cannot be blank")
		@Size(min = 3, max = 30, message = "username must be between 3 and 30 characters")
		String username,
		
		@NotBlank(message = "email cannot be blank")
		@Size(min = 3, max = 40, message = "email must be between 3 and 40 characters")
		@Email
		String email, 
		
		@NotBlank(message = "password cannot be blank")
		@Size(min = 8, max = 100, message = "password must be al least 8 characters")
		String password) {}
