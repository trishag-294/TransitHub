package com.rentflow.configuration;
import com.rentflow.enums.UserRole;
import com.rentflow.model.*;
import com.rentflow.repository.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.*;
@Configuration
public class DataInitializer {
 @Bean CommandLineRunner seed(UserRepository users,VehicleRepository vehicles,PasswordEncoder encoder,
  @Value("${rentflow.admin.email}") String adminEmail,@Value("${rentflow.admin.password}") String adminPassword){
  return args->{
   if(users.findByEmail(adminEmail).isEmpty()) users.save(new AppUser("RentFlow Administrator",adminEmail,encoder.encode(adminPassword),UserRole.ADMIN));
   if(vehicles.count()==0){
    vehicles.saveAll(List.of(new Car("City Car","KA01RF1001","Maruti","Swift","Comfortable compact car"),
     new Bike("Street Bike","KA01RF2001","Honda","Shine","Efficient city bike"),
     new ElectricScooter("Electric Scooter","KA01RF3001","Ather","450X","Quiet electric scooter")));
   }
  };
 }
}
