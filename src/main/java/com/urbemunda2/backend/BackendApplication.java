package com.urbemunda2.backend;

import com.urbemunda2.backend.security.models.JwtTokenUtil;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jms.annotation.EnableJms;

@SpringBootApplication
@EnableJms
public class BackendApplication {

	public static void main(String[] args) {

		JwtTokenUtil jwtTokenUtil = new JwtTokenUtil();

		SpringApplication.run(BackendApplication.class, args);
		System.out.println("Server started...");
	}

}
