package com.rentflow.repository;
import com.rentflow.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*; import com.rentflow.enums.BookingStatus;
public interface BookingRepository extends JpaRepository<Booking,Long> { List<Booking> findByCustomerUserIdOrderByStartTimeDesc(Long userId); List<Booking> findByStatusIn(List<BookingStatus> statuses); boolean existsByVehicleVehicleIdAndStatusIn(Long id,List<BookingStatus> statuses); }
