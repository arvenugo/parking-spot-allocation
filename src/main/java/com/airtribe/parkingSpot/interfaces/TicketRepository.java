package com.airtribe.parkingSpot.interfaces;

import com.airtribe.parkingSpot.entity.ParkingTicket;


public interface TicketRepository {

    void save(ParkingTicket ticket);

    ParkingTicket findById(String ticketId);

    void remove(String ticketId);
}
