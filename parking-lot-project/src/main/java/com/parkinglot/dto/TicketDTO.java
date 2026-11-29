package com.parkinglot.dto;

import com.parkinglot.enums.SpotType;
import com.parkinglot.enums.TicketStatus;
import com.parkinglot.model.Ticket;

public class TicketDTO {
    public String ticketId;
    public String vehicleNumber;
    public String spotId;
    public int floorNo;
    public double amount;
    public TicketStatus status;

    public TicketDTO(Ticket ticket) {
        this.ticketId = ticket.id;
        this.vehicleNumber = ticket.vehicle.number;
        this.spotId = ticket.spot.id;
        this.floorNo = ticket.spot.floorNo;
        this.amount = ticket.amount;
        this.status = ticket.status;
    }
}
