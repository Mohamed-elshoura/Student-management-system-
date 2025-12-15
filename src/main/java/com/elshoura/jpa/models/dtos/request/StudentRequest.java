package com.elshoura.jpa.models.dtos.request;


import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record StudentRequest(
     @NotBlank
     @Size(min = 3, max = 20,message =" First Name must be between 3 and 20 characters")
     String firstName,
     @NotBlank
     @Size(min = 3, max = 20,message =" Last Name must be between 3 and 20 characters")
     String lastName,
     @Min(value=18,message = "Age cannot be less that 18 years old")
     @Max(value = 28, message = "Age cannot be greater than 25 years old")
     int age,
     @Email(message = "Email is not well formated")
     String email,
     @NotBlank
     @Pattern(regexp = "^\\+201[0-2,5]\\d{8}$", message = "Provided phone number is not formatted with the Egyptian number")
     String phone,
     @NotBlank
     @Pattern(regexp = "^(male|female)$", message = "Gender must be M or F in case sensitive")
     String gender,
     LocalDate registrationDate,

     AddressRequest  addressRequest


) {

}
