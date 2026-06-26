package com.airtribe.parkingSpot.entity;

import com.airtribe.parkingSpot.enums.TicketStatus;

import java.time.LocalDateTime;

public class ParkingTicket {

    private final String ticketId;

    private final Vehicle vehicle;

    private final ParkingSpot spot;

    private final LocalDateTime entryTime;

    private LocalDateTime exitTime;


    private TicketStatus status;

    /**
     * The constr
     *
     * @param ticketId
     * @param vehicle
     * @param spot
     */
    public ParkingTicket(String ticketId, Vehicle vehicle, ParkingSpot spot) {

        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.spot = spot;

        this.entryTime = LocalDateTime.now();

        this.status = TicketStatus.ACTIVE;
    }

    public void closeTicket() {

        this.exitTime = LocalDateTime.now();

        this.status = TicketStatus.CLOSED;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getTicketId() {
        return ticketId;
    }
}
