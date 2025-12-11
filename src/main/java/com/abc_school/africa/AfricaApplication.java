package com.abc_school.africa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.service.registry.ImportHttpServices;

@SpringBootApplication
@ImportHttpServices(basePackages = "com.abc_school.africa")
public class AfricaApplication {

	public static void main(String[] args) {
		SpringApplication.run(AfricaApplication.class, args);
	}

}
