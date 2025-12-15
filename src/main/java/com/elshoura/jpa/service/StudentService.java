package com.elshoura.jpa.service;

import com.elshoura.jpa.errors.dtos.GeneralResponse;
import com.elshoura.jpa.models.dtos.request.StudentRequest;
import com.elshoura.jpa.models.dtos.response.StudentResponse;
import com.elshoura.jpa.models.entitys.Student;
import org.springframework.http.ResponseEntity;

import java.util.Collection;
import java.util.List;

public interface StudentService {


    ResponseEntity<GeneralResponse> save(StudentRequest studentRequest);

    ResponseEntity<GeneralResponse> saveAll(Collection<StudentRequest> studentRequest);


    List<Student> findAll() ;

    StudentResponse  findByEmail(String email);

    StudentResponse findById(Long id);

    void updateStudent(StudentRequest studentRequest, Long id);

    void deleteById(long id );

    void deleteByEmail(String email );

    void deleteAll();

}
