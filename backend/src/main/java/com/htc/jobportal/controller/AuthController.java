package com.htc.jobportal.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.htc.jobportal.DTO.ApiResponse;
import com.htc.jobportal.DTO.LoginRequest;
import com.htc.jobportal.entity.Token;
import com.htc.jobportal.entity.User;
import com.htc.jobportal.exception.UserNotFoundException;
import com.htc.jobportal.repository.TokenRepository;
import com.htc.jobportal.repository.UserRepository;
import com.htc.jobportal.serviceimpl.JwtService;
import java.util.List;




@RestController
@RequestMapping("api/auth/user")

public class AuthController {
	

	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired	
	private TokenRepository tokenRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private JwtService jwtService;
	

	private Logger log=LoggerFactory.getLogger(AuthController.class);

	private Token saveToken(String jwtToken ,String username) {
		User user=userRepository.findByEmail(username).orElseThrow(()->new UserNotFoundException("not found"));
		Token token=new Token();
		log.info("received token: "+jwtToken);
		token.setJwttoken(jwtToken);
		token.setUser(user);
		token.setReovked(false);
		token.setExpired(false);
		return tokenRepository.save(token);
		
	}
	
	private void revokeToken(String username) {
		User user=userRepository.findByEmail(username).orElseThrow(()->new UserNotFoundException("not found"));
		List<Token> validUserToken=tokenRepository.findAllValidTokensByUser(user.getUser_id());
		if(!validUserToken.isEmpty())
		
		validUserToken.forEach(t->{
			t.setExpired(true);
			t.setReovked(true);
		});
		tokenRepository.saveAll(validUserToken);
		
	}
	

	@PostMapping("/login")
	public ResponseEntity<ApiResponse<String>> authenticateUser(@RequestBody LoginRequest loginRequest) {
		log.info("User login attempt for email: {}", loginRequest.getEmail());
		ApiResponse<String> response = new ApiResponse<>();
		try {
			log.info("User login attempt for email: {}", loginRequest.getEmail());
			Authentication authentication = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
			String jwtToken = jwtService.generateToken(authentication.getName());
             revokeToken(authentication.getName());
 			log.info("token: "+jwtToken);
             saveToken(jwtToken, authentication.getName());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Login successful");
			response.setData(jwtToken);
			log.info("User logged in successfully for email: {}", loginRequest.getEmail());
			return new ResponseEntity<>(response, HttpStatus.OK);
		} catch (AuthenticationException e) {
			log.error("Login failed for email: {}", loginRequest.getEmail(), e);

			response.setStatusCode(HttpStatus.UNAUTHORIZED.value());
			response.setMessage("Invalid email or password");
			response.setData(null);

			return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
		}
	}
}
