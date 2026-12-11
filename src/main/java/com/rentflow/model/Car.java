package com.rentflow.model;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.math.BigDecimal;
@Entity
@DiscriminatorValue("CAR")
public class Car extends Vehicle {
 protected Car() {}
 public Car(String name,String registration,String brand,String model,String description) {
  super(name,registration,brand,model,new BigDecimal("5.00"),description);
 }
 // Overridden method demonstrates runtime polymorphism.
 @Override public BigDecimal calculateRentalCost(long minutes) {
  return getPerMinuteRate().multiply(BigDecimal.valueOf(Math.max(0,minutes)));
 }
}
