
package com.rentflow.configuration;

import com.rentflow.enums.UserRole;
import com.rentflow.model.*;
import com.rentflow.repository.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seed(
            UserRepository users,
            VehicleRepository vehicles,
            PasswordEncoder encoder,
            @Value("${rentflow.admin.email}") String adminEmail,
            @Value("${rentflow.admin.password}") String adminPassword) {

        return args -> {

            // Create default admin only if it does not exist
            if (users.findByEmail(adminEmail).isEmpty()) {

                users.save(
                    new AppUser(
                        "RentFlow Administrator",
                        adminEmail,
                        encoder.encode(adminPassword),
                        UserRole.ADMIN
                    )
                );
            }

            // Create default vehicles only if the fleet is empty
            if (vehicles.count() == 0) {

                vehicles.saveAll(List.of(

                    // Car: ₹120/hour = ₹2/minute
                    new Car(
                        "City Car",
                        "KA01RF1001",
                        "Maruti",
                        "Swift",
                        "Comfortable compact car"
                    ),

                    // Bike: ₹60/hour = ₹1/minute
                    new Bike(
                        "Street Bike",
                        "KA01RF2001",
                        "Honda",
                        "Shine",
                        "Efficient city bike"
                    ),

                    // Electric scooter: ₹30/hour = ₹0.50/minute
                    new ElectricScooter(
                        "Electric Scooter",
                        "KA01RF3001",
                        "Ather",
                        "450X",
                        "Quiet electric scooter"
                    )

                ));
            }
        };
    }
}

