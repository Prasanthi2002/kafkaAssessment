package com.example.ride_consumer.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Ride {

    @Id
    private String id;
    private String driverName;
    private String primaryOwner;
    private String pickupLocation;
    private String dropLocation;
    private double fare;

    // 🔹 Getter and Setter for id
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    // 🔹 Getter and Setter for driverName
    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    // 🔹 Getter and Setter for primaryOwner
    public String getPrimaryOwner() {
        return primaryOwner;
    }

    public void setPrimaryOwner(String primaryOwner) {
        this.primaryOwner = primaryOwner;
    }

    // 🔹 Getter and Setter for pickupLocation
    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    // 🔹 Getter and Setter for dropLocation
    public String getDropLocation() {
        return dropLocation;
    }

    public void setDropLocation(String dropLocation) {
        this.dropLocation = dropLocation;
    }

    // 🔹 Getter and Setter for fare
    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }
}