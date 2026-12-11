package com.rentflow.exception;
public class BookingNotFoundException extends RuntimeException {
 public BookingNotFoundException() { super("The requested booking was not found."); }
 public BookingNotFoundException(String message) { super(message); }
}
