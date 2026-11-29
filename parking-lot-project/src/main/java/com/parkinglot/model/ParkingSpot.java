package com.parkinglot.model;

import com.parkinglot.enums.SpotType;

public class ParkingSpot {
    public String id;
    public int floorNo;
    public SpotType type;
    public boolean isFree = true;

    public ParkingSpot(String id, int floorNo, SpotType type) {
        this.id = id;
        this.floorNo = floorNo;
        this.type = type;
    }

    public void occupy() {
        this.isFree = false;
    }

    public void vacate() {
        this.isFree = true;
    }
}
