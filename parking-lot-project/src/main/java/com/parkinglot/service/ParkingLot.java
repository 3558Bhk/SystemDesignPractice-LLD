package com.parkinglot.service;

import com.parkinglot.enums.PaymentMode;
import com.parkinglot.enums.SpotType;
import com.parkinglot.enums.TicketStatus;
import com.parkinglot.enums.VehicleType;
import com.parkinglot.model.Floor;
import com.parkinglot.model.Gate;
import com.parkinglot.model.ParkingSpot;
import com.parkinglot.model.Ticket;
import com.parkinglot.model.Vehicle;
import com.parkinglot.strategy.CardPayment;
import com.parkinglot.strategy.CashPayment;
import com.parkinglot.strategy.ParkingStrategy;
import com.parkinglot.strategy.PaymentStrategy;
import com.parkinglot.strategy.UpiPayment;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    public List<Floor> floors = new ArrayList<>();
    public List<Gate> gates = new ArrayList<>();
    public ParkingStrategy strategy;
    public DisplayBoard displayBoard = new DisplayBoard();
    private int ticketCounter = 0;

    public ParkingLot(ParkingStrategy strategy) {
        this.strategy = strategy;
    }

    public void addFloor(Floor floor) {
        floors.add(floor);
    }

    public void addGate(Gate gate) {
        gates.add(gate);
    }

    public void removeGate(String id) {
        gates.removeIf(g -> g.id.equals(id));
    }

    public int getFreeCount(SpotType type) {
        return (int) floors.stream()
                .flatMap(f -> f.spots.stream())
                .filter(s -> s.isFree && s.type == type)
                .count();
    }

    private SpotType requiredSpot(VehicleType type) {
        if (type == VehicleType.MOTORBIKE) {
            return SpotType.MINI;
        }

        if (type == VehicleType.CAR) {
            return SpotType.COMPACT;
        }

        return SpotType.LARGE;
    }

    public Ticket park(Vehicle vehicle) {
        ParkingSpot spot = strategy.findSpot(
                floors,
                requiredSpot(vehicle.type)
        );

        if (spot == null) {
            return null;
        }

        spot.occupy();
        ticketCounter = ticketCounter + 1;
        displayBoard.show(this);

        return new Ticket(
                "T" + ticketCounter,
                vehicle,
                spot
        );
    }

    public boolean exit(Ticket ticket, PaymentMode mode) {
        if (ticket == null || ticket.status != TicketStatus.ACTIVE) {
            return false;
        }

        ticket.amount = ticket.calculateFee();
        ticket.exitTime = LocalDateTime.now();

        PaymentStrategy payment = new CashPayment();

        if (mode == PaymentMode.CARD) {
            payment = new CardPayment();
        }

        if (mode == PaymentMode.UPI) {
            payment = new UpiPayment();
        }

        if (payment.pay(ticket.amount) == false) {
            return false;
        }

        ticket.spot.vacate();
        ticket.status = TicketStatus.CLOSED;
        displayBoard.show(this);

        return true;
    }
}
