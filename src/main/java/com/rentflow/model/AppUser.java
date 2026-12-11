package com.rentflow.model;
import com.rentflow.enums.UserRole;
import jakarta.persistence.*;
@Entity @Table(name="users")
public class AppUser {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long userId;
 @Column(nullable=false) private String fullName;
 @Column(nullable=false, unique=true) private String email;
 @Column(nullable=false) private String password;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private UserRole role;
 protected AppUser(){}
 public AppUser(String name,String email,String password,UserRole role){this.fullName=name;this.email=email;this.password=password;this.role=role;}
 public Long getUserId(){return userId;} public String getFullName(){return fullName;} public String getEmail(){return email;}
 public String getPassword(){return password;} public UserRole getRole(){return role;}
}
