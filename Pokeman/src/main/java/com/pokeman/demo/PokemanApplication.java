package com.pokeman.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class PokemanApplication {

	public static void main(String[] args) {
		SpringApplication.run(PokemanApplication.class, args);
	}

}
