package com.example.ride_producer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
    "com.example.ride_producer",
    "com.example.ride_consumer"  // 👈 Add this if RideConsumer is in a different package
})
public class RideProducerApplication {
    public static void main(String[] args) {
        SpringApplication.run(RideProducerApplication.class, args);
        System.out.println("Ride Producer Application started");
    }
}