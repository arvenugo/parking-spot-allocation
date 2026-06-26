package com.airtribe.parkingSpot.utils;

import com.airtribe.parkingSpot.exception.VehicleValidationException;

import java.util.regex.Pattern;

public final class VehicleValidator {

    private static final Pattern REGEX = Pattern.compile("^[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}$");


    public static void validate(String registrationNumber) throws VehicleValidationException {

        if (registrationNumber == null || registrationNumber.isBlank()) {

            throw new VehicleValidationException("Registration number missing");
        }

        if (!REGEX.matcher(registrationNumber).matches()) {

            throw new VehicleValidationException("Invalid registration number");
        }
    }
}
