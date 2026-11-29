package com.parkinglot.service;

import com.parkinglot.enums.PaymentMode;
import com.parkinglot.model.Ticket;
import com.parkinglot.model.Vehicle;

public class ParkingAttendant {

    public Ticket createTicket(ParkingLot lot, Vehicle vehicle) {
        return lot.park(vehicle);
    }

    public boolean processExit(ParkingLot lot, Ticket ticket, PaymentMode mode) {
        return lot.exit(ticket, mode);
    }
}
