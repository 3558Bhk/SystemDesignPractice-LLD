package com.parkinglot.model;

import java.util.ArrayList;
import java.util.List;

public class Floor {
    public int floorNo;
    public List<ParkingSpot> spots = new ArrayList<>();

    public Floor(int floorNo) {
        this.floorNo = floorNo;
    }

    public void addSpot(ParkingSpot spot) {
        spots.add(spot);
    }
}
