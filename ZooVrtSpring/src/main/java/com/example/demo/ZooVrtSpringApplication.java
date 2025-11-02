package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EntityScan("model")
@EnableScheduling
public class ZooVrtSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(ZooVrtSpringApplication.class, args);
	}

}
