package com.elshoura.jpa.models.dtos.response;

import lombok.Builder;

@Builder
public record AddressResponse (
        String continent,
        String country,
        String governance,
        String city,
        String street,
        Integer buildingNumber,
        Integer floorNumber,
        Integer apartmentNumber
){
}
