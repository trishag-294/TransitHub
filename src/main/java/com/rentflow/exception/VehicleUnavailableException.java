package com.rentflow.exception;
public class VehicleUnavailableException extends RuntimeException {
 public VehicleUnavailableException() { super("Vehicle is not available for rental."); }
 public VehicleUnavailableException(String message) { super(message); }
}
