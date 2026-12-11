package com.rentflow.controller;
import com.rentflow.enums.PaymentMethod;
import com.rentflow.model.*;
import com.rentflow.service.*;
import com.rentflow.utility.CurrentUserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
@Controller
public class RentalController {
 private final VehicleRentalService rentals; private final PaymentService payments; private final CurrentUserService current;
 public RentalController(VehicleRentalService r,PaymentService p,CurrentUserService c){rentals=r;payments=p;current=c;}
 @PostMapping("/rentals/start") public String start(@RequestParam Long vehicleId,@RequestParam String expectedReturnTime){
  rentals.startRental(vehicleId,current.get(),LocalDateTime.parse(expectedReturnTime));return "redirect:/dashboard?started";
 }
 @PostMapping("/rentals/{id}/return") public String returnVehicle(@PathVariable Long id){rentals.returnVehicle(id,current.get());return "redirect:/dashboard?returned";}
 @PostMapping("/rentals/{id}/pay") public String pay(@PathVariable Long id,@RequestParam PaymentMethod method){payments.pay(id,current.get(),method);return "redirect:/dashboard?paid";}
}
