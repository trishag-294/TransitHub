package com.rentflow.controller;

import com.rentflow.enums.BookingStatus;
import com.rentflow.enums.PaymentMethod;
import com.rentflow.model.*;
import com.rentflow.repository.BookingRepository;
import com.rentflow.repository.PaymentRepository;
import com.rentflow.service.*;
import com.rentflow.utility.CurrentUserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@Controller
public class RentalController {

    private final VehicleRentalService rentals;
    private final PaymentService payments;
    private final CurrentUserService current;
    private final BookingRepository bookingRepo;
    private final PaymentRepository paymentRepo;

    public RentalController(VehicleRentalService r, PaymentService p, CurrentUserService c,
                            BookingRepository b, PaymentRepository pr) {
        rentals = r; payments = p; current = c; bookingRepo = b; paymentRepo = pr;
    }

    @PostMapping("/rentals/start")
    public String start(@RequestParam Long vehicleId, @RequestParam String expectedReturnTime) {
        rentals.startRental(vehicleId, current.get(), LocalDateTime.parse(expectedReturnTime));
        return "redirect:/dashboard?started";
    }

    @PostMapping("/rentals/{id}/return")
    public String returnVehicle(@PathVariable Long id) {
        rentals.returnVehicle(id, current.get());
        return "redirect:/dashboard?returned";
    }

    // STEP 1: customer clicks "Pay" -> show checkout page with total fare + payment methods
    @GetMapping("/rentals/{id}/pay")
    public String checkout(@PathVariable Long id, Model model) {
        AppUser u = current.get();
        Booking b = bookingRepo.findById(id).orElse(null);

        if (b == null
                || !b.getCustomer().getUserId().equals(u.getUserId())
                || b.getStatus() != BookingStatus.COMPLETED
                || paymentRepo.findByBookingBookingId(id).isPresent()) {
            return "redirect:/dashboard?error";
        }

        model.addAttribute("booking", b);
        return "checkout";
    }

    // STEP 2: customer confirms on checkout page -> payment is saved as PAID
    @PostMapping("/rentals/{id}/pay")
    public String pay(@PathVariable Long id,
                      @RequestParam PaymentMethod method,
                      @RequestParam(required = false) String upiId) {

        if (method == PaymentMethod.UPI
                && (upiId == null || !upiId.trim().matches("^[\\w.\\-]{2,}@[A-Za-z]{2,}$"))) {
            return "redirect:/rentals/" + id + "/pay?upiError";
        }

        payments.pay(id, current.get(), method);
        return "redirect:/dashboard?paid";
    }
}