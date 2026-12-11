package com.rentflow.model;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.math.BigDecimal;
@Entity
@DiscriminatorValue("BIKE")
public class Bike extends Vehicle {
 protected Bike() {}
 public Bike(String name,String registration,String brand,String model,String description) {
  super(name,registration,brand,model,new BigDecimal("2.00"),description);
 }
 // Overridden method demonstrates runtime polymorphism.
 @Override public BigDecimal calculateRentalCost(long minutes) {
  return getPerMinuteRate().multiply(BigDecimal.valueOf(Math.max(0,minutes)));
 }
}
