package com.vishal.service;

import com.vishal.model.User;

public interface UserService {
	
	public User findUserByJwtToken(String jwt) throws Exception;
	public User findUserByEmail(String email) throws Exception;
	
}
