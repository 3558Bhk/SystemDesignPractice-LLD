package com.parkinglot.service;

import com.parkinglot.enums.SpotType;

public class DisplayBoard {

    public void show(ParkingLot lot) {
        System.out.println(" DISPLAY BOARD ");

        for (SpotType type : SpotType.values()) {
            System.out.println(
                    type + " free: " + lot.getFreeCount(type)
            )
        }

        System.out.println("Free");
    }
}
