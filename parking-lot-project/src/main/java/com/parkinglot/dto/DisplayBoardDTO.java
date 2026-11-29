package com.parkinglot.dto;

import com.parkinglot.enums.SpotType;
import com.parkinglot.service.ParkingLot;

public class DisplayBoardDTO {
    public int miniFree;
    public int compactFree;
    public int largeFree;

    public DisplayBoardDTO(ParkingLot lot) {
        this.miniFree = lot.getFreeCount(SpotType.MINI);
        this.compactFree = lot.getFreeCount(SpotType.COMPACT);
        this.largeFree = lot.getFreeCount(SpotType.LARGE);
    }
}
