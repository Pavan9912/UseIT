package com.Use.IT;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ItApplication {

	public static void main(String[] args) {
		SpringApplication.run(ItApplication.class, args);
	}

}


// package com.example.hms;

// import org.springframework.boot.SpringApplication;
// import org.springframework.boot.autoconfigure.SpringBootApplication;
// import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

// @SpringBootApplication
// @EnableMongoRepositories(basePackages = "com.example.hms.repository")
// public class HmsApplication {

// 	public static void main(String[] args) {
// 		System.out.println("Hello World");
// 		SpringApplication.run(HmsApplication.class, args);
// 	}

// }