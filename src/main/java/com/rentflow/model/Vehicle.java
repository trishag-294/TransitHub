package com.rentflow.model;
import com.rentflow.enums.*;
import jakarta.persistence.*;
import java.math.BigDecimal;

/** Abstract parent demonstrates encapsulation, inheritance and polymorphism. */
@Entity
@Table(name="vehicles")
@Inheritance(strategy=InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="vehicle_type")
public abstract class Vehicle {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long vehicleId;
 private String vehicleName;
 @Column(unique=true, nullable=false) private String registrationNumber;
 private String brand;
 private String model;
 @Enumerated(EnumType.STRING) @Column(name="vehicle_type", insertable=false, updatable=false) private VehicleType vehicleType;
 @Column(precision=10, scale=2, nullable=false) private BigDecimal perMinuteRate;
 @Enumerated(EnumType.STRING) private VehicleStatus vehicleStatus=VehicleStatus.AVAILABLE;
 @Column(length=1000) private String description;
 protected Vehicle() {}
 protected Vehicle(String name,String registration,String brand,String model,BigDecimal rate,String description) {
  this.vehicleName=name; this.registrationNumber=registration; this.brand=brand; this.model=model; this.perMinuteRate=rate; this.description=description;
 }
 public abstract BigDecimal calculateRentalCost(long minutes);
 /** Vehicle-specific late-return charge; overridden by each vehicle subtype. */
 public abstract BigDecimal calculateLateFee(long lateMinutes);
 public Long getVehicleId(){return vehicleId;} public String getVehicleName(){return vehicleName;}
 public String getRegistrationNumber(){return registrationNumber;} public String getBrand(){return brand;}
 public String getModel(){return model;} public VehicleType getVehicleType(){return vehicleType;}
 public BigDecimal getPerMinuteRate(){return perMinuteRate;} public VehicleStatus getVehicleStatus(){return vehicleStatus;}
 public String getDescription(){return description;}
 public void setVehicleName(String v){vehicleName=v;} public void setBrand(String v){brand=v;} public void setModel(String v){model=v;}
 public void setPerMinuteRate(BigDecimal v){if(v==null||v.signum()<0) throw new IllegalArgumentException("Rate must be non-negative"); perMinuteRate=v;}
 public void setVehicleStatus(VehicleStatus v){vehicleStatus=v;} public void setDescription(String v){description=v;}
}
