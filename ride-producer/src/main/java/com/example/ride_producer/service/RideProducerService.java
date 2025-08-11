package com.example.ride_producer.service;



import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.ride_consumer.entity.Ride;



@Service
public class RideProducerService {
    private final KafkaTemplate<String, Ride> kafkaTemplate;

    public RideProducerService(KafkaTemplate<String, Ride> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendRide(Ride ride) {
        kafkaTemplate.send("topic1", ride);
    }
}