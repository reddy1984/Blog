package com.blogsite.auth.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegisterRequest {
  @NotBlank private String username;
  @NotBlank @Email(regexp="^.+@.+\..+$", message="Email must contain @ and .com")
  private String email;
  @NotBlank @Pattern(regexp="(?=.*[A-Za-z])(?=.*\d)[A-Za-z\d]{8,}",
          message="Alphanumeric and at least 8 characters")
  private String password;
}
