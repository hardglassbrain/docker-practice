package com.example.docker_practice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableCaching
public class DockerPracticeApplication {

	public static void main(String[] args) {
		SpringApplication.run(DockerPracticeApplication.class, args);
	}

}
