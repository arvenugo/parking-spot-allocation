package com.airtribe.parkingSpot.service;

import com.airtribe.parkingSpot.entity.ParkingSpot;
import com.airtribe.parkingSpot.entity.ParkingTicket;
import com.airtribe.parkingSpot.entity.Vehicle;
import com.airtribe.parkingSpot.exception.DuplicateVehicleException;
import com.airtribe.parkingSpot.exception.InvalidTicketException;
import com.airtribe.parkingSpot.exception.ParkingException;
import com.airtribe.parkingSpot.interfaces.FeeCalculationStrategy;
import com.airtribe.parkingSpot.interfaces.SpotAllocationStrategy;
import com.airtribe.parkingSpot.interfaces.TicketRepository;
import com.airtribe.parkingSpot.interfaces.VehicleRepository;
import com.airtribe.parkingSpot.utils.VehicleValidator;

import java.util.UUID;

public class ParkingService {

    private final TicketRepository ticketRepository;

    private final VehicleRepository vehicleRepository;

    private final SpotAllocationStrategy allocationStrategy;

    private final FeeCalculationStrategy feeStrategy;

    /**
     * Constr.
     * @param ticketRepository
     * @param vehicleRepository
     * @param allocationStrategy
     * @param feeStrategy
     */
    public ParkingService(TicketRepository ticketRepository, VehicleRepository vehicleRepository, SpotAllocationStrategy allocationStrategy, FeeCalculationStrategy feeStrategy) {

        this.ticketRepository = ticketRepository;

        this.vehicleRepository = vehicleRepository;

        this.allocationStrategy = allocationStrategy;

        this.feeStrategy = feeStrategy;
    }


    public ParkingTicket checkIn(Vehicle vehicle) throws ParkingException {

        VehicleValidator.validate(vehicle.getRegistrationNumber());

        if(vehicleRepository.exists(
                vehicle.getRegistrationNumber())) {

            throw new DuplicateVehicleException(
                    "Vehicle already parked");
        }

        ParkingSpot spot = allocationStrategy.allocateSpot(vehicle);

        ParkingTicket ticket = new ParkingTicket(UUID.randomUUID().toString(), vehicle, spot);

        vehicleRepository.save(vehicle);

        ticketRepository.save(ticket);

        return ticket;
    }


    public double checkOut(String ticketId) throws ParkingException {

        ParkingTicket ticket = ticketRepository.findById(ticketId);

        if(ticket == null) {

            throw new InvalidTicketException("Ticket not found");
        }

        ticket.closeTicket();

        double fee = feeStrategy.calculate(ticket);

        ticket.getSpot().release();

        vehicleRepository.remove(ticket.getVehicle() .getRegistrationNumber());

        ticketRepository.remove(ticketId);

        return fee;
    }
}
