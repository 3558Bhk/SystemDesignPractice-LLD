package com.parkinglot.service;

import com.parkinglot.enums.GateType;
import com.parkinglot.model.Gate;

public class Admin {

    public void addEntrance(ParkingLot lot, String id) {
        lot.addGate(
                new Gate(id, GateType.ENTRANCE)
        );
    }

    public void addExit(ParkingLot lot, String id) {
        lot.addGate(
                new Gate(id, GateType.EXIT)
        );
    }

    public void removeGate(ParkingLot lot, String id) {
        lot.removeGate(id);
    }
}
