package com.chanduandjava.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class Security {

	
	//to create the Users to access our app we have 2 ways 
	
//	1. InMemory Users ==>Spring Boot Users
//	2 BD Users==>MySql =>Recommended
//	Learning purpose
	
	@Bean
	public BCryptPasswordEncoder encoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public UserDetailsService createUsers()
	{
		UserDetails admin= User.
		withUsername("chandu").
		password(encoder().encode("1234")).
		roles("ADMIN").
		build();
		
		UserDetails user= User.
		withUsername("ram").
		password(encoder().encode("4321")).//password must be encoded Ex: BCRYPTPASSWORD 16Digits convert  
		roles("USER").
		build();
		
		return new InMemoryUserDetailsManager(admin,user);
		
	}
	
//	we need to change the security manually
	
	
	@Bean
	public SecurityFilterChain manageSecurity(HttpSecurity httpSecurity)
	{
		httpSecurity.authorizeHttpRequests(auth->{
			
			
			auth.requestMatchers("/admin").hasRole("ADMIN");
			
			auth.requestMatchers("/user").hasAnyRole("ADMIN","user");
			
			auth.requestMatchers("/contact").hasAnyRole("user","ADMIN");
			
			auth.requestMatchers("/welcome").permitAll().
			anyRequest().authenticated();  //open all without login also
		}).formLogin(form->form.permitAll());  
		
		return httpSecurity.build();
		
		
	}
	
	
}
