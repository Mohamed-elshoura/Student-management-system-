package com.elshoura.jpa.models.dtos.response;


import lombok.Builder;

import java.time.LocalDate;
@Builder
public record StudentResponse(
      long id,
      String name,
      int age,
      String email,
      String phone ,
      String gender ,
      LocalDate registrationDate,
      AddressResponse addressResponse


      ){
}
