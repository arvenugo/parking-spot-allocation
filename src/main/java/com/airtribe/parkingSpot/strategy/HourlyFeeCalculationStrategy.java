package com.airtribe.parkingSpot.strategy;

import com.airtribe.parkingSpot.entity.ParkingTicket;
import com.airtribe.parkingSpot.interfaces.FeeCalculationStrategy;

import java.time.Duration;

public class HourlyFeeCalculationStrategy implements FeeCalculationStrategy {

    @Override
    public double calculate(ParkingTicket ticket) {

        if(ticket.getExitTime() == null) {

            throw new IllegalStateException("Vehicle not exited");
        }

        long hours = Duration.between(ticket.getEntryTime(), ticket.getExitTime()).toHours();

        hours = Math.max(1, hours);

        return switch (ticket.getVehicle().getVehicleType())
        {

            case MOTORCYCLE -> hours * 10;

            case CAR -> hours * 20;

            case BUS -> hours * 50;
        };
    }
}