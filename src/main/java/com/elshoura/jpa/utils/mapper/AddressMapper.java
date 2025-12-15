package com.elshoura.jpa.utils.mapper;

import com.elshoura.jpa.models.dtos.request.AddressRequest;
import com.elshoura.jpa.models.dtos.response.AddressResponse;
import com.elshoura.jpa.models.entitys.Address;

public class AddressMapper {

    public AddressMapper() {
        throw new IllegalStateException("AddressMapper class cannot be instantiated ");
    }
    public static Address toAddress(AddressRequest addressRequest){

          return Address.builder()
                  .continent(addressRequest.continent())
                  .country(addressRequest.country())
                  .governance(addressRequest.governance())
                  .city(addressRequest.city())
                  .street(addressRequest.street())
                  .buildingNumber(addressRequest.buildingNumber())
                  .floorNumber(addressRequest.floorNumber())
                  .apartmentNumber(addressRequest.apartmentNumber())
                  .build();
    }
    public static Address toAddress(AddressRequest addressRequest,long addressId){

        return Address.builder()
                .id(addressId)
                .continent(addressRequest.continent())
                .country(addressRequest.country())
                .governance(addressRequest.governance())
                .city(addressRequest.city())
                .street(addressRequest.street())
                .buildingNumber(addressRequest.buildingNumber())
                .floorNumber(addressRequest.floorNumber())
                .apartmentNumber(addressRequest.apartmentNumber())
                .build();
    }

    public static AddressResponse toAddressResponse(final Address address) {
         return AddressResponse.builder()
                .continent(address.getContinent())
                .country(address.getCountry())
                .governance(address.getGovernance())
                .city(address.getCity())
                .street(address.getStreet())
                .buildingNumber(address.getBuildingNumber())
                .floorNumber(address.getFloorNumber())
                .apartmentNumber(address.getApartmentNumber())
                .build();

    }

    }
