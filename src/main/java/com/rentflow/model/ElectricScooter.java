package com.rentflow.model;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.math.BigDecimal;
@Entity
@DiscriminatorValue("ELECTRIC_SCOOTER")
public class ElectricScooter extends Vehicle {
 protected ElectricScooter() {}
 public ElectricScooter(String name,String registration,String brand,String model,String description) {
  super(name,registration,brand,model,new BigDecimal("1.50"),description);
 }
 // Overridden method demonstrates runtime polymorphism.
 @Override public BigDecimal calculateRentalCost(long minutes) {
  return getPerMinuteRate().multiply(BigDecimal.valueOf(Math.max(0,minutes)));
 }
 // Late fee is charged for each started minute after the expected return time.
 @Override public BigDecimal calculateLateFee(long lateMinutes) {
  return new BigDecimal("0.50").multiply(BigDecimal.valueOf(Math.max(0, lateMinutes)));
 }

}
