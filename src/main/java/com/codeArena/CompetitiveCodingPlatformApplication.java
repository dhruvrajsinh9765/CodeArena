package com.codeArena;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class CompetitiveCodingPlatformApplication {

	public static void main(String[] args) {
		SpringApplication.run(CompetitiveCodingPlatformApplication.class, args);

		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		System.out.println("Hash: " + encoder.encode("admin123"));
	}

}
