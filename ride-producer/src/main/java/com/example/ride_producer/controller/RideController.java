package com.example.ride_producer.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.ride_consumer.consumer.RideConsumer;
import com.example.ride_consumer.entity.Ride;


@RestController
@RequestMapping("/rides")
public class RideController {

    private final KafkaTemplate<String, Ride> kafkaTemplate;
    private final RideConsumer rideConsumer;

    @Autowired
    public RideController(KafkaTemplate<String, Ride> kafkaTemplate, RideConsumer rideConsumer) {
        this.kafkaTemplate = kafkaTemplate;
        this.rideConsumer = rideConsumer;
    }

    @PostMapping
    public ResponseEntity<String> sendRide(@RequestBody Ride ride) {
        kafkaTemplate.send("uber-ride-topic", ride);
        return ResponseEntity.ok("Ride sent successfully");
    }

    @GetMapping
    public List<Ride> getRides() {
        return rideConsumer.getAllRides();
    }
}