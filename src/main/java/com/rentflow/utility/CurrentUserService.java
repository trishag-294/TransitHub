package com.rentflow.utility;
import com.rentflow.model.AppUser;
import com.rentflow.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
@Component
public class CurrentUserService {
 private final UserRepository users;
 public CurrentUserService(UserRepository u){users=u;}
 public AppUser get(){String email=SecurityContextHolder.getContext().getAuthentication().getName();return users.findByEmail(email).orElseThrow();}
}
