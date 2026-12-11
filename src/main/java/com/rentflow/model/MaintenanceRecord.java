package com.rentflow.model;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity @Table(name="maintenance_records")
public class MaintenanceRecord {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long maintenanceId;
 @ManyToOne(optional=false) @JoinColumn(name="vehicle_vehicle_id") private Vehicle vehicle;
 @Column(length=1000) private String description;
 private LocalDate serviceDate; private LocalDate completionDate;
 protected MaintenanceRecord(){}
 public MaintenanceRecord(Vehicle v,String d,LocalDate date){vehicle=v;description=d;serviceDate=date;}
 public Long getMaintenanceId(){return maintenanceId;} public Vehicle getVehicle(){return vehicle;}
 public String getDescription(){return description;} public LocalDate getServiceDate(){return serviceDate;}
 public LocalDate getCompletionDate(){return completionDate;} public void complete(LocalDate d){completionDate=d;}
}
