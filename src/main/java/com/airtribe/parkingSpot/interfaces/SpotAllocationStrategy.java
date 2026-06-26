package com.airtribe.parkingSpot.interfaces;

import com.airtribe.parkingSpot.entity.ParkingSpot;
import com.airtribe.parkingSpot.entity.Vehicle;
import com.airtribe.parkingSpot.exception.ParkingException;

public interface SpotAllocationStrategy {

    ParkingSpot allocateSpot(Vehicle vehicle) throws ParkingException;
}
