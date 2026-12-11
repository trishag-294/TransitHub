package com.rentflow.repository;
import com.rentflow.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional; import jakarta.persistence.LockModeType; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param;
public interface VehicleRepository extends JpaRepository<Vehicle,Long> { @Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select v from Vehicle v where v.vehicleId=:id") Optional<Vehicle> findByIdForUpdate(@Param("id") Long id); }
