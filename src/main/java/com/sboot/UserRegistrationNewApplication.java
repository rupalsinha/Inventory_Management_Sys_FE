package com.sboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;


@SpringBootApplication
@EnableScheduling
public class UserRegistrationNewApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserRegistrationNewApplication.class, args);
		System.out.println(" My Integrated Project Running 1st 2nd 3rd epic .........");
	}
}
