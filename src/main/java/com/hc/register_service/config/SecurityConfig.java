package com.hc.register_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	@Value("${introspectionUri}")
    private String introspectionURI;
    @Value("${resourceserver.clientID}")
    private String resServerId;
    @Value("${resourceserver.secret}")
    private String resServerSecret;
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    	http.oauth2ResourceServer(
                c -> c.opaqueToken(
                        o -> o.introspectionUri(this.introspectionURI)
                                .introspectionClientCredentials(resServerId, resServerSecret)
                )
        );
    	
        http.authorizeHttpRequests(c -> c.anyRequest().authenticated());
        
        //http.csrf(c -> c.disable());
        
        return http.build();
    }
    
    @Bean
    public PasswordEncoder passwordEncoder() {
    	return new CPasswordEncoder();
    }
}
