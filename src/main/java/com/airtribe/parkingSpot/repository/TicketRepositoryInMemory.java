package com.airtribe.parkingSpot.repository;

import com.airtribe.parkingSpot.entity.ParkingTicket;
import com.airtribe.parkingSpot.interfaces.TicketRepository;

import java.util.concurrent.ConcurrentHashMap;

public class TicketRepositoryInMemory implements TicketRepository {

    private final ConcurrentHashMap<String, ParkingTicket> tickets = new ConcurrentHashMap<>();


    @Override
    public void save(ParkingTicket ticket) {

        if (ticket == null) {
            throw new IllegalArgumentException(
                    "Ticket cannot be null");
        }

        tickets.put(ticket.getTicketId(), ticket);
    }


    @Override
    public ParkingTicket findById(String ticketId) {

        if (ticketId == null || ticketId.isBlank()) {
            throw new IllegalArgumentException(
                    "Ticket id cannot be empty");
        }

        return tickets.get(ticketId);
    }


    @Override
    public void remove(String ticketId) {

        if (ticketId == null || ticketId.isBlank()) {
            throw new IllegalArgumentException(
                    "Ticket id cannot be empty");
        }

        tickets.remove(ticketId);
    }
}
