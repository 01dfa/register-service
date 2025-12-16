package com.hc.register_service.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hc.register_service.entity.Account;
import com.hc.register_service.repository.AccountRepository;

@Service
public class DBUserDetailsService implements UserDetailsService {
	private static final Logger logger = LoggerFactory.getLogger(DBUserDetailsService.class);
	
	private final AccountRepository accountRepository;
	private final PasswordEncoder passwordEncoder;

	public DBUserDetailsService(AccountRepository accountRepository, PasswordEncoder passwordEncoder) {
		this.accountRepository = accountRepository;
		this.passwordEncoder = passwordEncoder;
	}
	
	public void create(Account account) throws Exception {
		try {
			account.setPassword(this.passwordEncoder.encode(account.getPassword()));
			
			this.accountRepository.insertPlayer(
					account.getUsername(), 
					account.getEmail(), 
					account.getPassword());
		}
		catch (Exception ex) {
			logger.error("insertPlayer {}", ex.getMessage());
			throw new Exception("Failed to create player", ex);
		}
	}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Account account = this.accountRepository.findByUsername(username)
				.orElseThrow(() -> 
				new UsernameNotFoundException(String.format("* %s * NOT FOUND", username)));
				
				return User.builder()
						.username(account.getUsername())
						.build();		
	}
}

