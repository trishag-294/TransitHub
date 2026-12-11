package com.rentflow.exception;
public class MaintenanceVehicleException extends RuntimeException {
 public MaintenanceVehicleException() { super("A vehicle with an active rental cannot enter maintenance."); }
 public MaintenanceVehicleException(String message) { super(message); }
}
