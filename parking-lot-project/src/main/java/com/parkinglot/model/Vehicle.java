package com.parkinglot.model;

import com.parkinglot.enums.VehicleType;

public class Vehicle {
    public String number;
    public VehicleType type;

    public Vehicle(String number, VehicleType type) {
        this.number = number;
        this.type = type;
    }
}
