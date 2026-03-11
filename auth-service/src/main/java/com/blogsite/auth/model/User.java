package com.blogsite.auth.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Table(name = "users")
public class User {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank private String username;

  @Email(message="Invalid email") @NotBlank
  private String email;

  @NotBlank @Size(min=8, message="Password must be at least 8 chars")
  private String passwordHash;

  private String roles = "ROLE_USER";
}
