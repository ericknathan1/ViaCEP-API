package com.estudo.feigh;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication
@EnableFeignClients
public class FeighApplication {

	public static void main(String[] args) {
		SpringApplication.run(FeighApplication.class, args);
	}

}
