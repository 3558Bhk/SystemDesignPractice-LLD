package com.parkinglot.strategy;

import com.parkinglot.enums.SpotType;
import com.parkinglot.model.Floor;
import com.parkinglot.model.ParkingSpot;

import java.util.List;

public interface ParkingStrategy {
    ParkingSpot findSpot(List<Floor> floors, SpotType required);
}
