package com.hayley.notification;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.hayley.notification.manager.NotificationManager;

@SpringBootApplication
public class NotificationApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(NotificationApiApplication.class, args);
	}

	/* Test */
	@Bean
	CommandLineRunner test(NotificationManager manager) {
		return args -> {
			manager.notifyUser("email", "hayley@example.com", "Interview tomorrow!");
			manager.notifyUser("sms", "555-1234", "Your order is ready!");
		};
	}

}
