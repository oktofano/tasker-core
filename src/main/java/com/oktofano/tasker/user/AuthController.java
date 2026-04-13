package com.oktofano.tasker.user;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.oktofano.tasker.user.model.LoginReq;

@RestController
@RequestMapping("auth")
public class AuthController {
	private static final Logger logger = LoggerFactory.getLogger(AuthController.class);
	
	@PostMapping("login")
	public ResponseEntity<?> login(@RequestBody LoginReq req) {
		logger.debug("Called /auth/login");
		return ResponseEntity.ok("Hellow");
		
	}
}
