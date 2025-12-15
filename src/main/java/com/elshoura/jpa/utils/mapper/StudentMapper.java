package com.elshoura.jpa.utils.mapper;

import com.elshoura.jpa.models.dtos.request.StudentRequest;
import com.elshoura.jpa.models.dtos.response.AddressResponse;
import com.elshoura.jpa.models.dtos.response.StudentResponse;
import com.elshoura.jpa.models.entitys.Address;
import com.elshoura.jpa.models.entitys.Student;

import static com.elshoura.jpa.utils.mapper.AddressMapper.toAddress;
import static com.elshoura.jpa.utils.mapper.AddressMapper.toAddressResponse;

public class StudentMapper {

    public StudentMapper() {
        throw new IllegalStateException("StudentMapper class cannot be instantiated ");
    }

    public static Student toStudent(final StudentRequest studentRequest) {

         final Address address = toAddress(studentRequest.addressRequest());

         return Student.builder()
                        .name(studentRequest.firstName() + " " + studentRequest.lastName())
                        .age(studentRequest.age())
                        .email(studentRequest.email())
                        .phone(studentRequest.phone())
                        .gender(studentRequest.gender())
                        .registrationDate(studentRequest.registrationDate())
                        .address(address)
                        .build();
    }
    public static Student toStudent(StudentRequest studentRequest,long StudentId,long AddressId) {
        final Address address = toAddress(studentRequest.addressRequest(),AddressId);

        return Student.builder()
                .id(StudentId)
                .name(studentRequest.firstName() + " " + studentRequest.lastName())
                .age(studentRequest.age())
                .email(studentRequest.email())
                .phone(studentRequest.phone())
                .gender(studentRequest.gender())
                .registrationDate(studentRequest.registrationDate())
                .address(address)
                .build();

    }

    public static StudentResponse toStudentResponse(final Student student) {
        final AddressResponse addressResponse = toAddressResponse(student.getAddress());

         return StudentResponse.builder()
                 .id(student.getId())
                .name(student.getName())
                .age(student.getAge())
                .email(student.getEmail())
                .phone(student.getPhone())
                .gender(student.getGender())
                .registrationDate(student.getRegistrationDate())
                 .addressResponse(addressResponse)
                .build();
    }
}