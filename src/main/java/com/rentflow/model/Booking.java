package com.rentflow.model;
import com.rentflow.enums.BookingStatus;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="bookings", indexes=@Index(columnList="status"))
public class Booking {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long bookingId;
 @ManyToOne(optional=false) @JoinColumn(name="customer_user_id") private AppUser customer;
 @ManyToOne(optional=false) @JoinColumn(name="vehicle_vehicle_id") private Vehicle vehicle;
 @Column(nullable=false) private LocalDateTime startTime;
 private LocalDateTime expectedReturnTime;
 private LocalDateTime actualReturnTime;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal appliedRate;
 private long billableMinutes;
 private long lateMinutes;
 @Column(precision=12,scale=2) private BigDecimal lateFeeAmount=BigDecimal.ZERO;
 @Column(precision=12,scale=2) private BigDecimal finalAmount=BigDecimal.ZERO;
 @Enumerated(EnumType.STRING) private BookingStatus status=BookingStatus.ACTIVE;
 protected Booking(){}
 public Booking(AppUser c,Vehicle v,LocalDateTime start,LocalDateTime expected,BigDecimal rate){customer=c;vehicle=v;startTime=start;expectedReturnTime=expected;appliedRate=rate;}
 public Long getBookingId(){return bookingId;} public AppUser getCustomer(){return customer;} public Vehicle getVehicle(){return vehicle;}
 public LocalDateTime getStartTime(){return startTime;} public LocalDateTime getExpectedReturnTime(){return expectedReturnTime;}
 public LocalDateTime getActualReturnTime(){return actualReturnTime;} public BigDecimal getAppliedRate(){return appliedRate;}
 public long getBillableMinutes(){return billableMinutes;} public long getLateMinutes(){return lateMinutes;} public BigDecimal getLateFeeAmount(){return lateFeeAmount;} public BigDecimal getFinalAmount(){return finalAmount;} public BookingStatus getStatus(){return status;}
 public void complete(LocalDateTime returned,long minutes,long lateMinutes,BigDecimal lateFee,BigDecimal amount){actualReturnTime=returned;billableMinutes=minutes;this.lateMinutes=lateMinutes;lateFeeAmount=lateFee;finalAmount=amount;status=BookingStatus.COMPLETED;}
 public void markOverdue(){if(status==BookingStatus.ACTIVE)status=BookingStatus.OVERDUE;}
}
