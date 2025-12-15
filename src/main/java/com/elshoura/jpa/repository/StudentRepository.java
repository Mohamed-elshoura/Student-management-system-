package com.elshoura.jpa.repository;

import com.elshoura.jpa.models.entitys.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    //Student save(Student student);

    // List<Student> findAll();

    Optional<Student> findByEmail(String email);

    Optional<Student> findById(Long id);

  //  void update(Student student);

    void deleteById(long id );

    void deleteByEmail(String email );

   //  void deleteAll();

}
