
package com.rentflow.service;

import com.rentflow.enums.*;
import com.rentflow.exception.*;
import com.rentflow.model.*;
import com.rentflow.repository.*;

import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class VehicleRentalService {

    private final VehicleRepository vehicles;
    private final BookingRepository bookings;
    private final RentalBillingService billing;

    public VehicleRentalService(VehicleRepository v, BookingRepository b,
                                RentalBillingService billing) {
        this.vehicles = v;
        this.bookings = b;
        this.billing = billing;
    }

    public List<Vehicle> getAvailableVehicles() {
        return vehicles.findAll().stream()
                .filter(v -> v.getVehicleStatus() == VehicleStatus.AVAILABLE)
                .toList();
    }

    @Transactional
    public Booking startRental(Long vehicleId, AppUser customer,
                               LocalDateTime expectedReturn) {

        Vehicle vehicle = vehicles.findByIdForUpdate(vehicleId)
                .orElseThrow(() -> new InvalidRentalException("Vehicle not found"));

        if (vehicle.getVehicleStatus() != VehicleStatus.AVAILABLE)
            throw new VehicleUnavailableException();

        // Capture start time only once
        LocalDateTime startTime = LocalDateTime.now();

        if (expectedReturn == null || !expectedReturn.isAfter(startTime))
            throw new InvalidRentalException("Expected return must be in the future");

        vehicle.setVehicleStatus(VehicleStatus.RENTED);

        return bookings.save(new Booking(
                customer, vehicle, startTime,
                expectedReturn, vehicle.getPerMinuteRate()
        ));
    }

    @Transactional
    public Booking returnVehicle(Long bookingId, AppUser customer) {

        Booking booking = bookings.findById(bookingId)
                .orElseThrow(BookingNotFoundException::new);

        if (!booking.getCustomer().getUserId().equals(customer.getUserId()))
            throw new InvalidRentalException("This booking belongs to another customer");

        if (booking.getStatus() == BookingStatus.COMPLETED)
            throw new InvalidRentalException("Booking already completed");

        LocalDateTime returned = LocalDateTime.now();

        // Validate timestamps before billing
        if (booking.getStartTime() == null || returned.isBefore(booking.getStartTime()))
            throw new InvalidRentalException(
                    "Return time cannot precede start time. Please check booking timestamps."
            );

        long minutes = billing.calculateBillableMinutes(
                booking.getStartTime(), returned
        );

        long lateMinutes = billing.calculateLateMinutes(
                booking.getExpectedReturnTime(), returned
        );

        java.math.BigDecimal lateFee =
                booking.getVehicle().calculateLateFee(lateMinutes);

        java.math.BigDecimal rentalAmount =
                billing.calculateAmount(minutes, booking.getAppliedRate());

        java.math.BigDecimal finalAmount = rentalAmount.add(lateFee)
                .setScale(2, java.math.RoundingMode.HALF_UP);

        booking.complete(returned, minutes, lateMinutes, lateFee, finalAmount);

        booking.getVehicle().setVehicleStatus(VehicleStatus.AVAILABLE);

        return bookings.save(booking);
    }
}
