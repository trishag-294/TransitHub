package com.rentflow.model;
import com.rentflow.enums.*;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="payments")
public class Payment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long paymentId;
 @OneToOne(optional=false) @JoinColumn(name="booking_booking_id", unique=true) private Booking booking;
 @Enumerated(EnumType.STRING) private PaymentMethod method;
 @Enumerated(EnumType.STRING) private PaymentStatus status=PaymentStatus.PENDING;
 private BigDecimal amount;
 private LocalDateTime paidAt;
 protected Payment(){}
 public Payment(Booking b,PaymentMethod m,BigDecimal a){booking=b;method=m;amount=a;}
 public Long getPaymentId(){return paymentId;} public Booking getBooking(){return booking;} public PaymentMethod getMethod(){return method;}
 public PaymentStatus getStatus(){return status;} public BigDecimal getAmount(){return amount;} public LocalDateTime getPaidAt(){return paidAt;}
 public void markPaid(){status=PaymentStatus.PAID;paidAt=LocalDateTime.now();}
}
