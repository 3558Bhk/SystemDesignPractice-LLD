package com.parkinglot.model;

import com.parkinglot.enums.SpotType;
import com.parkinglot.enums.TicketStatus;

import java.time.Duration;
import java.time.LocalDateTime;

public class Ticket {
    public String id;
    public Vehicle vehicle;
    public ParkingSpot spot;
    public LocalDateTime entryTime = LocalDateTime.now();
    public LocalDateTime exitTime;
    public double amount;
    public TicketStatus status = TicketStatus.ACTIVE;

    public Ticket(String id, Vehicle vehicle, ParkingSpot spot) {
        this.id = id;
        this.vehicle = vehicle;
        this.spot = spot;
    }

    public double calculateFee() {
        long hours = Math.max(
                1,
                Duration.between(entryTime, LocalDateTime.now()).toHours()
        );

        double rate = 0;

        if (spot.type == SpotType.MINI) {
            rate = 20;
        }

        if (spot.type == SpotType.COMPACT) {
            rate = 40;
        }

        if (spot.type == SpotType.LARGE) {
            rate = 100;
        }

        return hours * rate;
    }
}
