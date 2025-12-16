package com.hc.register_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.hc.register_service.entity.Account;
import com.hc.register_service.model.AccountInputDto;
import com.hc.register_service.model.AccountOutputDto;
import com.hc.register_service.service.DBUserDetailsService;

import jakarta.validation.Valid;

@RestController
public class PlayerController {
	private DBUserDetailsService userService;
	
	public PlayerController(DBUserDetailsService userService) {
		this.userService = userService;
	}
	
	@PostMapping("/player")
    public ResponseEntity<AccountOutputDto> create(
    		@Valid
    		@RequestBody AccountInputDto accountDto, Authentication auth) throws Exception {
		this.userService.create(
				new Account(
    					accountDto.username(),
    					accountDto.email(),
    					accountDto.password()));
		
    	return ResponseEntity
				.status(HttpStatus.CREATED)
				.body(new AccountOutputDto(accountDto.email()));
    }
}
