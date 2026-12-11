package com.rentflow.controller;
import com.rentflow.enums.UserRole;
import com.rentflow.model.AppUser;
import com.rentflow.repository.*;
import com.rentflow.service.*;
import com.rentflow.utility.CurrentUserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@Controller
public class PageController {
 private final UserRepository users; private final PasswordEncoder encoder; private final VehicleRepository vehicles;
 private final BookingRepository bookings; private final CurrentUserService current;
 public PageController(UserRepository u,PasswordEncoder e,VehicleRepository v,BookingRepository b,CurrentUserService c){users=u;encoder=e;vehicles=v;bookings=b;current=c;}
 @GetMapping("/") public String home(){return "redirect:/dashboard";}
 @GetMapping("/login") public String login(){return "login";}
 @GetMapping("/register") public String register(){return "register";}
 @PostMapping("/register") public String register(@RequestParam String fullName,@RequestParam String email,@RequestParam String password,Model model){
  if(users.findByEmail(email).isPresent()){model.addAttribute("error","Email is already registered");return "register";}
  users.save(new AppUser(fullName,email,encoder.encode(password),UserRole.CUSTOMER));return "redirect:/login?registered";
 }
 @GetMapping("/dashboard") public String dashboard(Model model){
  AppUser u=current.get(); model.addAttribute("user",u); model.addAttribute("vehicles",vehicles.findAll());
  model.addAttribute("bookings",u.getRole()==UserRole.ADMIN?bookings.findAll():bookings.findByCustomerUserIdOrderByStartTimeDesc(u.getUserId()));
  model.addAttribute("admin",u.getRole()==UserRole.ADMIN); return "dashboard";
 }
}
