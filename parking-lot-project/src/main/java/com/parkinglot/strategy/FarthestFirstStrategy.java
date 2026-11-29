package com.parkinglot.strategy;

import com.parkinglot.enums.SpotType;
import com.parkinglot.model.Floor;
import com.parkinglot.model.ParkingSpot;

import java.util.Comparator;
import java.util.List;

public class FarthestFirstStrategy implements ParkingStrategy {

    @Override
    public ParkingSpot findSpot(List<Floor> floors, SpotType required) {
        return floors.stream()
                .sorted(Comparator.comparingInt((Floor f) -> f.floorNo).reversed())
                .flatMap(f -> f.spots.stream())
                .filter(s -> s.isFree && s.type == required)
                .sorted(Comparator.comparing((ParkingSpot s) -> s.id).reversed())
                .findFirst()
                .orElse(null);
    }
}
