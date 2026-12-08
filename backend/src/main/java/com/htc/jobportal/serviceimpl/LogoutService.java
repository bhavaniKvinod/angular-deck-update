package com.htc.jobportal.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutHandler;
import org.springframework.stereotype.Service;

import com.htc.jobportal.entity.Token;
import com.htc.jobportal.repository.TokenRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class LogoutService implements LogoutHandler {
	@Autowired
		private TokenRepository tokenRepository;
	
	@Override
	public void logout(HttpServletRequest request, HttpServletResponse response, Authentication authentication) {
		String authHeader = request.getHeader("Authorization");
        String token = null;
        String email = null;

        if (authHeader != null && authHeader.startsWith("Bearer ")) 
            token = authHeader.substring(7);
		Token storedToken=tokenRepository.findByJwttoken(token).orElse(null);
		if(storedToken!=null)
		{
			storedToken.setExpired(true);
			storedToken.setReovked(true);
			tokenRepository.save(storedToken);
		}
		
	}

}
