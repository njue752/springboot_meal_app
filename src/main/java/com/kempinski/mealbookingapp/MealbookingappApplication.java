package com.kempinski.mealbookingapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MealbookingappApplication {

	public static void main(String[] args) {
		SpringApplication.run(MealbookingappApplication.class, args);
	}

}


// package com.kempinski.mealbookingapp;

// import org.springframework.boot.SpringApplication;
// import org.springframework.boot.autoconfigure.SpringBootApplication;
// import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

// @SpringBootApplication
// public class MealbookingappApplication {

//     public static void main(String[] args) {

//         SpringApplication.run(MealbookingappApplication.class, args);

//         // 🔥 TEMPORARY: generate bcrypt password
//         System.out.println(
//             new BCryptPasswordEncoder().encode("Admin@2026")
//         );
//     }

