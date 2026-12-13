package com.rentflow.service;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;
class RentalBillingServiceTest {
 private final RentalBillingService billing=new RentalBillingService();
 @Test void roundsPartialMinuteUp(){assertEquals(76,billing.calculateBillableMinutes(LocalDateTime.parse("2026-12-11T10:00:00"),LocalDateTime.parse("2026-12-11T11:15:20")));}
 @Test void billsFromFirstMinute(){assertEquals(new BigDecimal("375.00"),billing.calculateAmount(75,new BigDecimal("5.00")));}
 @Test void zeroDurationIsOneMinute(){assertEquals(1,billing.calculateBillableMinutes(LocalDateTime.now(),LocalDateTime.now()));}
 @Test void rejectsNegativeDuration(){assertThrows(IllegalArgumentException.class,()->billing.calculateBillableMinutes(LocalDateTime.now(),LocalDateTime.now().minusMinutes(1)));}
 @Test void noLateFeeWhenReturnedOnTime(){assertEquals(0,billing.calculateLateMinutes(LocalDateTime.parse("2026-12-11T11:00:00"),LocalDateTime.parse("2026-12-11T11:00:00")));}
 @Test void roundsPartialLateMinuteUp(){assertEquals(2,billing.calculateLateMinutes(LocalDateTime.parse("2026-12-11T11:00:00"),LocalDateTime.parse("2026-12-11T11:01:01")));}
}
