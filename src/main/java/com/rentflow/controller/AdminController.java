package com.rentflow.controller;
import com.rentflow.enums.VehicleStatus;
import com.rentflow.repository.VehicleRepository;
import com.rentflow.service.VehicleMaintenanceService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
@Controller
@RequestMapping("/admin")
public class AdminController {
 private final VehicleRepository vehicles; private final VehicleMaintenanceService maintenance;
 public AdminController(VehicleRepository v,VehicleMaintenanceService m){vehicles=v;maintenance=m;}
 @PostMapping("/vehicles/{id}/rate") public String rate(@PathVariable Long id,@RequestParam java.math.BigDecimal rate){
  var v=vehicles.findById(id).orElseThrow();v.setPerMinuteRate(rate);vehicles.save(v);return "redirect:/dashboard";
 }
 @PostMapping("/vehicles/{id}/maintenance") public String maintenance(@PathVariable Long id,@RequestParam String description){maintenance.start(id,description);return "redirect:/dashboard";}
 @PostMapping("/maintenance/{id}/complete") public String complete(@PathVariable Long id){maintenance.complete(id);return "redirect:/dashboard";}
}
