package com.codeWithProjects.ecom;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EcomApplication {
	public static void main(String[] args) {
		SpringApplication.run(EcomApplication.class, args);
		System.out.println("🚀 ECOM Application Started Successfully!");
		System.out.println("📝 API Base URL: http://localhost:8080/api");
		System.out.println("🔐 Auth endpoints: http://localhost:8080/api/auth/**");
	}
}