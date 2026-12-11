package com.rentflow.service;
import com.rentflow.enums.VehicleStatus;
import com.rentflow.exception.MaintenanceVehicleException;
import com.rentflow.model.*;
import com.rentflow.repository.*;
import jakarta.transaction.Transactional;
import java.time.LocalDate;
import org.springframework.stereotype.Service;
@Service
public class VehicleMaintenanceService {
 private final VehicleRepository vehicles; private final BookingRepository bookings; private final MaintenanceRecordRepository records;
 public VehicleMaintenanceService(VehicleRepository v,BookingRepository b,MaintenanceRecordRepository r){vehicles=v;bookings=b;records=r;}
 @Transactional public MaintenanceRecord start(Long id,String description){
  Vehicle v=vehicles.findById(id).orElseThrow();
  if(v.getVehicleStatus()==VehicleStatus.RENTED) throw new MaintenanceVehicleException();
  v.setVehicleStatus(VehicleStatus.UNDER_MAINTENANCE);
  return records.save(new MaintenanceRecord(v,description,LocalDate.now()));
 }
 @Transactional public void complete(Long id){
  MaintenanceRecord r=records.findById(id).orElseThrow();
  r.complete(LocalDate.now()); r.getVehicle().setVehicleStatus(VehicleStatus.AVAILABLE);
 }
}
