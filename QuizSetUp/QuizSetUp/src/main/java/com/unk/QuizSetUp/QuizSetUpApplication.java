package com.unk.QuizSetUp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class QuizSetUpApplication {

	public static void main(String[] args) {
		SpringApplication.run(QuizSetUpApplication.class, args);
	}

}
