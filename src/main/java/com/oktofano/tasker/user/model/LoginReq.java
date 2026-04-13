package com.oktofano.tasker.user.model;

import lombok.Data;

@Data
public class LoginReq {
	private String username;
	private String password;
	private boolean rememberMe;
}
