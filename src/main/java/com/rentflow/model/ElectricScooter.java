
package com.rentflow.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.math.BigDecimal;

@Entity
@DiscriminatorValue("ELECTRIC_SCOOTER")
public class ElectricScooter extends Vehicle {

    protected ElectricScooter() {
    }

    public ElectricScooter(String name, String registration,
                           String brand, String model, String description) {

        // ₹30 per hour = ₹0.50 per minute
        super(
            name,
            registration,
            brand,
            model,
            new BigDecimal("0.50"),
            description
        );
    }

    @Override
    public BigDecimal calculateRentalCost(long minutes) {
        return getPerMinuteRate()
            .multiply(BigDecimal.valueOf(Math.max(0, minutes)));
    }

    // Late fee: ₹0.50 per started late minute
    @Override
    public BigDecimal calculateLateFee(long lateMinutes) {
        return new BigDecimal("0.50")
            .multiply(BigDecimal.valueOf(Math.max(0, lateMinutes)));
    }
}
