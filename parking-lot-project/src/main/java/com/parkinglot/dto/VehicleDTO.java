package com.parkinglot.dto;

import com.parkinglot.enums.VehicleType;
import com.parkinglot.model.Vehicle;

public class VehicleDTO {
    public String number;
    public VehicleType type;

    public VehicleDTO(String number, VehicleType type) {
        this.number = number;
        this.type = type;
    }

    public Vehicle toVehicle() {
        return new Vehicle(number, type);
    }
}
