package com.rentflow.service;
import com.rentflow.enums.BookingStatus;
import com.rentflow.repository.BookingRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
@Component
public class OverdueRentalScheduler {
 private final BookingRepository bookings;
 public OverdueRentalScheduler(BookingRepository b){bookings=b;}
 @Scheduled(fixedDelay=60000)
 public void markOverdueRentals(){
  bookings.findByStatusIn(java.util.List.of(BookingStatus.ACTIVE)).stream()
   .filter(b->b.getExpectedReturnTime()!=null && b.getExpectedReturnTime().isBefore(LocalDateTime.now()))
   .forEach(b->{b.markOverdue();bookings.save(b);});
 }
}
