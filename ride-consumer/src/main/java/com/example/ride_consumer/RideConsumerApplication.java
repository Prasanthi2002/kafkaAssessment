package com.example.ride_consumer;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("com.example.ride_consumer.entity")
@EnableJpaRepositories("com.example.ride_consumer.repository")
public class RideConsumerApplication {

    public static void main(String[] args) {
        SpringApplication.run(RideConsumerApplication.class, args);
        System.out.println("✅ Ride Consumer Application started");
    }
}