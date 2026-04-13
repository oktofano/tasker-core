package com.oktofano.tasker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.oktofano.tasker.user.model.LoginReq;

@SpringBootApplication
public class TaskerCoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(TaskerCoreApplication.class, args);
	}
	
	void hello() {
		var x = new LoginReq();
	}

}
