package com.taxi_booking.taxi_booking_backend.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("INSTANT")
public class InstantRide extends TaxiBooking {

    @Override
    public int calculateDispatchBufferMinutes() {
        return 0;
    }
}