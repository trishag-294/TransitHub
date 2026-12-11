package com.rentflow.exception;
public class InvalidRentalException extends RuntimeException {
 public InvalidRentalException() { super("The rental request is invalid."); }
 public InvalidRentalException(String message) { super(message); }
}
