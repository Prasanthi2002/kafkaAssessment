package com.example.ride_consumer.consumer;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import com.example.ride_consumer.entity.Ride;

@Service
public class RideConsumer {

    private final List<Ride> rideList = new CopyOnWriteArrayList<>();

    @KafkaListener(topics = "uber-ride-topic", groupId = "uber_ride_group")
    public void consumeRide(Ride ride) {
        rideList.add(ride);
        System.out.println("Consumed: " + ride);
    }

    public List<Ride> getAllRides() {
        return rideList;
    }
}
