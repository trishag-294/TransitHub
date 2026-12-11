package com.rentflow.service;
import com.rentflow.enums.*;
import com.rentflow.exception.*;
import com.rentflow.model.*;
import com.rentflow.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
@Service
public class PaymentService {
 private final PaymentRepository payments; private final BookingRepository bookings;
 public PaymentService(PaymentRepository p,BookingRepository b){payments=p;bookings=b;}
 @Transactional
 public Payment pay(Long bookingId,AppUser customer,PaymentMethod method){
  Booking b=bookings.findById(bookingId).orElseThrow(BookingNotFoundException::new);
  if(!b.getCustomer().getUserId().equals(customer.getUserId())) throw new PaymentFailedException("Booking does not belong to this customer");
  if(b.getStatus()!=BookingStatus.COMPLETED) throw new PaymentFailedException("Return the vehicle before payment");
  if(payments.findByBookingBookingId(bookingId).isPresent()) throw new PaymentFailedException("Payment already exists for this booking");
  Payment p=new Payment(b,method,b.getFinalAmount());
  // UPI is a simulation; this records a simulated confirmation, not a real transfer.
  p.markPaid(); return payments.save(p);
 }
}
