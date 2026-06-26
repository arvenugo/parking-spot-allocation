package com.airtribe.parkingSpot.interfaces;

import com.airtribe.parkingSpot.entity.ParkingTicket;

public interface FeeCalculationStrategy {

    double calculate(ParkingTicket ticket);
}
