package com.example.ride_producer.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import java.io.Serializable;

@Entity
@Table(name = "ride")
public class Ride implements Serializable {

    @Id
    @Column(name = "id")
    private String id;

    @Column(name = "driver_name")
    private String driverName;

    @Column(name = "primary_owner")
    private String primaryOwner;

    @Column(name = "pickup_location")
    private String pickupLocation;

    @Column(name = "drop_location")
    private String dropLocation;

    @Column(name = "fare")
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

    // 🔹 toString() for logging/debugging
    @Override
    public String toString() {
        return "Ride{" +
                "id='" + id + '\'' +
                ", driverName='" + driverName + '\'' +
                ", primaryOwner='" + primaryOwner + '\'' +
                ", pickupLocation='" + pickupLocation + '\'' +
                ", dropLocation='" + dropLocation + '\'' +
                ", fare=" + fare +
                '}';
    }
}