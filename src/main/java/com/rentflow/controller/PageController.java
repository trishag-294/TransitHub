
package com.rentflow.controller;

import com.rentflow.enums.UserRole;
import com.rentflow.enums.PaymentStatus;
import com.rentflow.model.AppUser;
import com.rentflow.repository.*;
import com.rentflow.service.*;
import com.rentflow.utility.CurrentUserService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.stream.Collectors;

import com.rentflow.model.Payment;

@Controller
public class PageController {

    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final VehicleRepository vehicles;
    private final BookingRepository bookings;
    private final CurrentUserService current;
    private final PaymentRepository payments;

    public PageController(
            UserRepository u,
            PasswordEncoder e,
            VehicleRepository v,
            BookingRepository b,
            CurrentUserService c,
            PaymentRepository p) {

        users = u;
        encoder = e;
        vehicles = v;
        bookings = b;
        current = c;
        payments = p;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/register")
    public String register(
            @RequestParam String fullName,
            @RequestParam String email,
            @RequestParam String password,
            Model model) {

        if (users.findByEmail(email).isPresent()) {
            model.addAttribute("error", "Email is already registered");
            return "register";
        }

        users.save(new AppUser(
                fullName,
                email,
                encoder.encode(password),
                UserRole.CUSTOMER
        ));

        return "redirect:/login?registered";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        AppUser u = current.get();

        model.addAttribute("user", u);

        model.addAttribute("vehicles", vehicles.findAll());

        model.addAttribute(
                "bookings",
                u.getRole() == UserRole.ADMIN
                        ? bookings.findAll()
                        : bookings.findByCustomerUserIdOrderByStartTimeDesc(
                                u.getUserId()
                        )
        );

        // Get all booking IDs that have already been paid
        model.addAttribute(
                "paidBookingIds",
                payments.findAll().stream()
                        .filter(p -> p.getStatus() == PaymentStatus.PAID)
                        .map(p -> p.getBooking().getBookingId())
                        .collect(Collectors.toSet())
        );

                // bookingId -> Payment (used by both customer and admin tables)
        model.addAttribute(
                "paymentMap",
                payments.findAll().stream()
                        .filter(p -> p.getStatus() == PaymentStatus.PAID)
                        .collect(Collectors.toMap(
                                p -> p.getBooking().getBookingId(),
                                p -> p
                        ))
        );

        model.addAttribute(
                "admin",
                u.getRole() == UserRole.ADMIN
        );

        return "dashboard";
    }
}
