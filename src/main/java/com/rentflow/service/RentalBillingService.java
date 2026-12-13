package com.rentflow.service;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;
/** Billing is server-side; any partial minute is rounded up. */
@Service
public class RentalBillingService {
 public long calculateBillableMinutes(LocalDateTime start,LocalDateTime end) {
  if(end.isBefore(start)) throw new IllegalArgumentException("Return time cannot precede start time");
  long seconds=Duration.between(start,end).getSeconds();
  return Math.max(1,(seconds+59)/60);
 }
 public BigDecimal calculateAmount(long minutes,BigDecimal rate) {
  return rate.multiply(BigDecimal.valueOf(minutes)).setScale(2,java.math.RoundingMode.HALF_UP);
 }
 public long calculateLateMinutes(LocalDateTime expectedReturn,LocalDateTime actualReturn) {
  if(expectedReturn==null || !actualReturn.isAfter(expectedReturn)) return 0;
  return calculateBillableMinutes(expectedReturn,actualReturn);
 }
}

