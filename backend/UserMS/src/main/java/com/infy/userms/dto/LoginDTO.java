package com.infy.userms.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginDTO {
   @NotBlank(message = "Please provide a valid email")
   private String email;

   @NotBlank(message = "Please provide a valid password")
   private String password;
}
