package com.airtribe.parkingSpot;

import com.airtribe.parkingSpot.entity.ParkingSpot;
import com.airtribe.parkingSpot.entity.ParkingTicket;
import com.airtribe.parkingSpot.entity.Vehicle;
import com.airtribe.parkingSpot.enums.SpotType;
import com.airtribe.parkingSpot.enums.VehicleType;
import com.airtribe.parkingSpot.exception.ParkingException;
import com.airtribe.parkingSpot.interfaces.FeeCalculationStrategy;
import com.airtribe.parkingSpot.interfaces.SpotAllocationStrategy;
import com.airtribe.parkingSpot.interfaces.TicketRepository;
import com.airtribe.parkingSpot.interfaces.VehicleRepository;
import com.airtribe.parkingSpot.repository.TicketRepositoryInMemory;
import com.airtribe.parkingSpot.repository.VehicleRepositoryInMemory;
import com.airtribe.parkingSpot.service.ParkingService;
import com.airtribe.parkingSpot.strategy.FastSpotAllocationStrategy;
import com.airtribe.parkingSpot.strategy.HourlyFeeCalculationStrategy;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

public class Main {

    public static void main(String[] args) {

        Map<SpotType, ConcurrentLinkedQueue<ParkingSpot>> availableSpots = new ConcurrentHashMap<>();
        availableSpots.put(SpotType.SMALL, new ConcurrentLinkedQueue<>());
        availableSpots.put(SpotType.MEDIUM, new ConcurrentLinkedQueue<>());
        availableSpots.put(SpotType.LARGE, new ConcurrentLinkedQueue<>());

        ParkingSpot s1 = new ParkingSpot("S1", SpotType.SMALL);
        ParkingSpot s2 = new ParkingSpot("S2", SpotType.SMALL);

        ParkingSpot c1 = new ParkingSpot("C1", SpotType.MEDIUM);
        ParkingSpot c2 = new ParkingSpot("C2", SpotType.MEDIUM);

        ParkingSpot b1 = new ParkingSpot("B1", SpotType.LARGE);

        availableSpots.get(SpotType.SMALL).offer(s1);
        availableSpots.get(SpotType.SMALL).offer(s2);

        availableSpots.get(SpotType.MEDIUM).offer(c1);
        availableSpots.get(SpotType.MEDIUM).offer(c2);

        availableSpots.get(SpotType.LARGE).offer(b1);

        TicketRepository ticketRepository = new TicketRepositoryInMemory();

        VehicleRepository vehicleRepository = new VehicleRepositoryInMemory();

        FeeCalculationStrategy feeStrategy = new HourlyFeeCalculationStrategy();

        SpotAllocationStrategy allocationStrategy = new FastSpotAllocationStrategy(availableSpots);

        ParkingService parkingService = new ParkingService(ticketRepository, vehicleRepository, allocationStrategy, feeStrategy);

        Vehicle car = new Vehicle("KA01AB1234", VehicleType.CAR) {
        };

        try {

            ParkingTicket ticket = parkingService.checkIn(car);

            System.out.println("Ticket : " + ticket.getTicketId());

            Thread.sleep(3000);

            double fee = parkingService.checkOut(ticket.getTicketId());

            System.out.println("Fee : " + fee);

        } catch (ParkingException ex) {

            System.out.println(ex.getMessage());
        } catch (Exception ex) {

            ex.printStackTrace();
        }
    }
}
