
package com.rentflow.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.math.BigDecimal;

@Entity
@DiscriminatorValue("CAR")
public class Car extends Vehicle {

    protected Car() {
    }

    public Car(String name, String registration,
               String brand, String model, String description) {

        // ₹120 per hour = ₹2 per minute
        super(
            name,
            registration,
            brand,
            model,
            new BigDecimal("2.00"),
            description
        );
    }

    @Override
    public BigDecimal calculateRentalCost(long minutes) {
        return getPerMinuteRate()
            .multiply(BigDecimal.valueOf(Math.max(0, minutes)));
    }

    // Late fee: ₹2 per started late minute
    @Override
    public BigDecimal calculateLateFee(long lateMinutes) {
        return new BigDecimal("2.00")
            .multiply(BigDecimal.valueOf(Math.max(0, lateMinutes)));
    }
}
