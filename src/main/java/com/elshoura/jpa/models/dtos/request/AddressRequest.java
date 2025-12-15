package com.elshoura.jpa.models.dtos.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public record AddressRequest (
        @NotBlank
        @Size(min = 4, max = 13, message = "Continent name must be between 4 and 13 characters")
        String continent,
        @NotBlank
        @Size(min = 4, max = 50, message = "Country name must be between 4 and 50 characters")
        String country,
        @NotBlank
        @Size(min = 4, max = 50, message = "Governance name must be between 4 and 50 characters")
        String governance,
        @NotBlank
        @Size(min = 4, max = 50, message = "City name must be between 4 and 50 characters")
        String city,
        @NotBlank
        @Size(min = 4, max = 100, message = "Street name must be between 4 and 50 characters")
        String street,
        @Min(value = 1, message = "Building number cannot be less than 1")
        @Max(value = 1000, message = "Building number cannot be more than 1000")
        Integer buildingNumber,
        @Min(value = 1, message = "Floor number cannot be less than 1")
        @Max(value = 50, message = "Building number cannot be more than 50")
        Integer floorNumber,
        @Min(value = 1, message = "Apartment number cannot be less than 1")
        @Max(value = 500, message = "Apartment number cannot be less than 500")
        Integer apartmentNumber
){
}
