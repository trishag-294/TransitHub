
package com.rentflow.repository;

import com.rentflow.model.Vehicle;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.persistence.LockModeType;

import java.util.Optional;

public interface VehicleRepository
        extends JpaRepository<Vehicle, Long> {

    // Existing method: protects vehicle during rental booking
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select v from Vehicle v where v.vehicleId = :id")
    Optional<Vehicle> findByIdForUpdate(
            @Param("id") Long id
    );

    // New method: prevents duplicate registration numbers
    boolean existsByRegistrationNumber(String registrationNumber);
}
