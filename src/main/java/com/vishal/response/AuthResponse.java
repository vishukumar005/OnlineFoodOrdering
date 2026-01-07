package com.vishal.response;

import com.vishal.model.USER_ROLE;

import lombok.Data;


@Data
public class AuthResponse {
	private String jwt;
	private String message;
	private USER_ROLE role;
}
