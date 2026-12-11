package com.rentflow.exception;
public class PaymentFailedException extends RuntimeException {
 public PaymentFailedException() { super("The payment could not be completed."); }
 public PaymentFailedException(String message) { super(message); }
}
