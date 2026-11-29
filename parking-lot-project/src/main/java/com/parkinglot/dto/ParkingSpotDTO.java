package com.parkinglot.dto;

import com.parkinglot.enums.SpotType;
import com.parkinglot.model.ParkingSpot;

public class ParkingSpotDTO {
    public String spotId;
    public int floorNo;
    public SpotType type;
    public boolean isFree;

    public ParkingSpotDTO(ParkingSpot spot) {
        this.spotId = spot.id;
        this.floorNo = spot.floorNo;
        this.type = spot.type;
        this.isFree = spot.isFree;
    }
}
