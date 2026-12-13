
package com.rentflow.service;

import com.rentflow.enums.*;
import com.rentflow.exception.*;
import com.rentflow.model.*;
import com.rentflow.repository.*;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentRepository payments;
    private final BookingRepository bookings;

    public PaymentService(PaymentRepository p, BookingRepository b) {
        payments = p;
        bookings = b;
    }

    @Transactional
    public Payment pay(Long bookingId, AppUser customer, PaymentMethod method) {

        // Find booking
        Booking b = bookings.findById(bookingId)
                .orElseThrow(BookingNotFoundException::new);

        // Verify booking belongs to logged-in customer
        if (!b.getCustomer().getUserId().equals(customer.getUserId())) {
            throw new PaymentFailedException(
                    "Booking does not belong to this customer"
            );
        }

        // Payment is allowed only after rental completion
        if (b.getStatus() != BookingStatus.COMPLETED) {
            throw new PaymentFailedException(
                    "Return the vehicle before payment"
            );
        }

        // Prevent duplicate payments
        Payment existingPayment = payments
                .findByBookingBookingId(bookingId)
                .orElse(null);

        if (existingPayment != null) {
            return existingPayment;
        }

        // Create new payment
        Payment payment = new Payment(
                b,
                method,
                b.getFinalAmount()
        );

        // UPI is simulated, not a real bank transfer
        payment.markPaid();

        return payments.save(payment);
    }
}
