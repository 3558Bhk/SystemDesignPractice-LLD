package com.parkinglot;

import com.parkinglot.dto.DisplayBoardDTO;
import com.parkinglot.dto.ParkingSpotDTO;
import com.parkinglot.dto.TicketDTO;
import com.parkinglot.dto.VehicleDTO;
import com.parkinglot.enums.PaymentMode;
import com.parkinglot.enums.SpotType;
import com.parkinglot.enums.VehicleType;
import com.parkinglot.model.Floor;
import com.parkinglot.model.ParkingSpot;
import com.parkinglot.model.Ticket;
import com.parkinglot.model.Vehicle;
import com.parkinglot.service.Admin;
import com.parkinglot.service.ParkingAttendant;
import com.parkinglot.service.ParkingLot;
import com.parkinglot.strategy.FarthestFirstStrategy;
import com.parkinglot.strategy.NearestFirstStrategy;

public class Main {

    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(
                new NearestFirstStrategy()
        );

        Floor floor1 = new Floor(1);
        floor1.addSpot(
                new ParkingSpot("F1-S1", 1, SpotType.MINI)
        );

        floor1.addSpot(
                new ParkingSpot("F1-S2", 1, SpotType.COMPACT)
        );

        floor1.addSpot(
                new ParkingSpot("F1-S3", 1, SpotType.LARGE)
        );

        Floor floor2 = new Floor(2);
        floor2.addSpot(
                new ParkingSpot("F2-S1", 2, SpotType.MINI)
        );

        floor2.addSpot(
                new ParkingSpot("F2-S2", 2, SpotType.COMPACT)
        );

        floor2.addSpot(
                new ParkingSpot("F2-S3", 2, SpotType.LARGE)
        );

        lot.addFloor(floor1);
        lot.addFloor(floor2);

        Admin admin = new Admin();
        admin.addEntrance(lot, "E1");
        admin.addEntrance(lot, "E2");
        admin.addExit(lot, "X1");
        admin.addExit(lot, "X2");
        admin.removeGate(lot, "X2");

        lot.displayBoard.show(lot);

        ParkingAttendant attendant = new ParkingAttendant();

        Ticket t1 = attendant.createTicket(
                lot,
                new VehicleDTO(
                        "AP37-AB1234",
                        VehicleType.CAR
                ).toVehicle()
        );

        Ticket t2 = attendant.createTicket(
                lot,
                new Vehicle(
                        "AP37-BIKE99",
                        VehicleType.MOTORBIKE
                )
        );

        Ticket t3 = attendant.createTicket(
                lot,
                new Vehicle(
                        "AP37-TRUCK1",
                        VehicleType.TRUCK
                )
        );

        TicketDTO ticketDTO = new TicketDTO(t1);
        System.out.println(
                "TicketDTO: " + ticketDTO.ticketId
                        + " " + ticketDTO.vehicleNumber
                        + " " + ticketDTO.spotId
        );

        DisplayBoardDTO boardDTO = new DisplayBoardDTO(lot);
        System.out.println(
                "DisplayBoardDTO: MINI=" + boardDTO.miniFree
                        + " COMPACT=" + boardDTO.compactFree
                        + " LARGE=" + boardDTO.largeFree
        );

        ParkingSpotDTO spotDTO = new ParkingSpotDTO(t1.spot);
        System.out.println(
                "ParkingSpotDTO: " + spotDTO.spotId
                        + " floor=" + spotDTO.floorNo
                        + " free=" + spotDTO.isFree
        );

        lot.strategy = new FarthestFirstStrategy();

        Ticket t4 = attendant.createTicket(
                lot,
                new Vehicle(
                        "AP37-CAR2222",
                        VehicleType.CAR
                )
        );

        System.out.println(
                "Farthest strategy spot for t4: " + t4.spot.id
        );

        attendant.processExit(lot, t1, PaymentMode.UPI);
        attendant.processExit(lot, t2, PaymentMode.CASH);
        attendant.processExit(lot, t3, PaymentMode.CARD);
    }
}
