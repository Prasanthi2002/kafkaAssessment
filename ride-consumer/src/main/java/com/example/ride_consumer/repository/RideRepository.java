package com.example.ride_consumer.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ride_consumer.entity.Ride;

public interface RideRepository extends JpaRepository<Ride, String> {}