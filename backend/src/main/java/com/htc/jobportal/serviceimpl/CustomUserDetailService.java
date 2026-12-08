package com.htc.jobportal.serviceimpl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.htc.jobportal.DTO.UserPrincipal;
import com.htc.jobportal.entity.User;
import com.htc.jobportal.exception.UserNotFoundException;
import com.htc.jobportal.repository.UserRepository;

@Service

public class CustomUserDetailService implements UserDetailsService {
	private static final Logger logger = LoggerFactory.getLogger(CustomUserDetailService.class);
@Autowired	
private UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		logger.info("Calling Custom Userdetail");
		User user=userRepository.findByEmail(username).orElseThrow(()->new UserNotFoundException("User not found for the given email"+username));
		logger.info(user.toString());
		return new UserPrincipal(user);
	}

}
