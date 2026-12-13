
package com.rentflow.controller;

import com.rentflow.enums.VehicleType;
import com.rentflow.model.Vehicle;
import com.rentflow.model.Car;
import com.rentflow.model.Bike;
import com.rentflow.model.ElectricScooter;
import com.rentflow.repository.VehicleRepository;
import com.rentflow.service.VehicleMaintenanceService;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final VehicleRepository vehicles;
    private final VehicleMaintenanceService maintenance;

    public AdminController(
            VehicleRepository vehicles,
            VehicleMaintenanceService maintenance) {

        this.vehicles = vehicles;
        this.maintenance = maintenance;
    }

    // =========================================
    // 1. UPDATE EXISTING VEHICLE RATE
    // =========================================

    @PostMapping("/vehicles/{id}/rate")
    public String rate(
            @PathVariable Long id,
            @RequestParam("perMinuteRate") BigDecimal rate) {

        if (rate == null || rate.signum() <= 0) {
            return "redirect:/dashboard?rateError";
        }

        try {
            rate = rate.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException ex) {
            return "redirect:/dashboard?rateError";
        }

        var vehicle = vehicles.findById(id).orElse(null);

        if (vehicle == null) {
            return "redirect:/dashboard?rateError";
        }

        vehicle.setPerMinuteRate(rate);
        vehicles.save(vehicle);

        return "redirect:/dashboard?rateUpdated";
    }


    // =========================================
    // 2. ADD NEW VEHICLE
    // =========================================

    @PostMapping("/vehicles/add")
    public String addVehicle(
            @RequestParam String vehicleType,
            @RequestParam String vehicleName,
            @RequestParam String registrationNumber,
            @RequestParam String brand,
            @RequestParam String model,
            @RequestParam("perMinuteRate") BigDecimal rate,
            @RequestParam String description) {

        // Validate required fields
        if (vehicleType == null ||
            vehicleName == null || vehicleName.isBlank() ||
            registrationNumber == null || registrationNumber.isBlank() ||
            brand == null || brand.isBlank() ||
            model == null || model.isBlank() ||
            description == null || description.isBlank() ||
            rate == null || rate.signum() <= 0) {

            return "redirect:/dashboard?vehicleError";
        }

        // Normalize registration number
        String registration = registrationNumber.trim()
                .toUpperCase();

        // Check duplicate registration number
        if (vehicles.existsByRegistrationNumber(registration)) {
            return "redirect:/dashboard?duplicateVehicle";
        }

        // Validate rate precision
        try {
            rate = rate.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException ex) {
            return "redirect:/dashboard?vehicleError";
        }

        if (rate.compareTo(new BigDecimal("99999999.99")) > 0) {
            return "redirect:/dashboard?vehicleError";
        }

        // Create correct vehicle object using inheritance
        Vehicle newVehicle;

        try {

            VehicleType type = VehicleType.valueOf(
                    vehicleType.trim().toUpperCase()
            );

            switch (type) {

                case CAR:
                    newVehicle = new Car(
                            vehicleName.trim(),
                            registration,
                            brand.trim(),
                            model.trim(),
                            description.trim()
                    );
                    break;

                case BIKE:
                    newVehicle = new Bike(
                            vehicleName.trim(),
                            registration,
                            brand.trim(),
                            model.trim(),
                            description.trim()
                    );
                    break;

                case ELECTRIC_SCOOTER:
                    newVehicle = new ElectricScooter(
                            vehicleName.trim(),
                            registration,
                            brand.trim(),
                            model.trim(),
                            description.trim()
                    );
                    break;

                default:
                    return "redirect:/dashboard?vehicleError";
            }

            // Admin-selected rate overrides constructor default
            newVehicle.setPerMinuteRate(rate);

            // New vehicles are AVAILABLE by default
            vehicles.save(newVehicle);

            return "redirect:/dashboard?vehicleAdded";

        } catch (IllegalArgumentException ex) {
            return "redirect:/dashboard?vehicleError";
        }
    }


    // =========================================
    // 3. SEND VEHICLE FOR MAINTENANCE
    // =========================================

    @PostMapping("/vehicles/{id}/maintenance")
    public String maintenance(
            @PathVariable Long id,
            @RequestParam String description) {

        maintenance.start(id, description);

        return "redirect:/dashboard";
    }


    // =========================================
    // 4. COMPLETE MAINTENANCE
    // =========================================

    @PostMapping("/maintenance/{id}/complete")
    public String complete(@PathVariable Long id) {

        maintenance.complete(id);

        return "redirect:/dashboard";
    }
}
