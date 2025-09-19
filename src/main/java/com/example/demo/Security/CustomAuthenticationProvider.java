package com.example.demo.Security;

import java.lang.reflect.Array;
import java.util.Arrays;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Component;
@Component
public class CustomAuthenticationProvider implements AuthenticationProvider {

	@Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException
	{
		String name = authentication.getName();
		String password = authentication.getCredentials().toString();
		if("tom".equals(name)&&"jerry".equals(password))
		{
			return new UsernamePasswordAuthenticationToken(name, password,Arrays.asList());
		}
		else {
			throw new BadCredentialsException("Invalid username and password");
		}
		
	}

	@Override
	public boolean supports(Class<?> authentication) {
		// TODO Auto-generated method stub
		return authentication.equals(UsernamePasswordAuthenticationToken.class);
		
	}

}
