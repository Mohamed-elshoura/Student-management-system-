package com.elshoura.jpa.repository;

import com.elshoura.jpa.models.entitys.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


//@Repository
//@RequiredArgsConstructor
public class StudentRepositoryImpl /*implements StudentRepository*/ {

    /*@PersistenceContext
    private final EntityManager entityManager;

    @Override
    public void save(Student student) {

        String sql = "insert into students (name, age, email, phone, gender, registration_date) values(?,?,?,?,?,?)";
        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, student.getName());
        query.setParameter(2, student.getAge());
        query.setParameter(3, student.getEmail());
        query.setParameter(4, student.getPhone());
        query.setParameter(5, student.getGender());
        query.setParameter(6, student.getRegistrationDate());

        query.executeUpdate();
    }

    public List<Student> findAll() {
        String sql = "select * from students";
        Query query = entityManager.createNativeQuery(sql);
        return query.getResultList();
    }
    @Override
   public Optional<Student> findByEmail(String email){
        String sql = "select * from students where email = :email";

        Query query = entityManager.createNativeQuery(sql, Student.class);

       query.setParameter("email", email);

        List<Student> result = query.getResultList();
        if (result.isEmpty()) {
            return Optional.empty();
        } else {
            return Optional.of(result.get(0));
        }
   }
   @Override
    public Optional<Student> findById(Long id){
        String sql ="select * from students where id = :id";

        Query query = entityManager.createNativeQuery(sql, Student.class);

        query.setParameter("id",id);

       List<Student> result = query.getResultList();
       if (result.isEmpty()) {
           return Optional.empty();
       } else {
           return Optional.of(result.get(0));
       }
   }

    public void update(Student student){

        String sql ="update students set name = :name ,age = :age, email = :email, phone = :phone ,gender= :gender,registration_date = :registrationDate  where id = :id";

        Query query = entityManager.createNativeQuery(sql);

        query.setParameter("id", student.getId());
        query.setParameter("name", student.getName());
        query.setParameter("age", student.getAge());
        query.setParameter("email", student.getEmail());
        query.setParameter("phone", student.getPhone());
        query.setParameter("gender", student.getGender());
        query.setParameter("registrationDate", java.sql.Date.valueOf(student.getRegistrationDate()));

        //query.setParameter("registrationDate", student.getRegistrationDate());

        query.executeUpdate();

    }
    public void deleteAll(){
        String sql= "DELETE FROM students" ;
        Query query = entityManager.createNativeQuery(sql);
        query.executeUpdate();
    }
   public void deleteByEmail(String email ){

        String sql ="DELETE FROM students WHERE email = :email";

        Query query = entityManager.createNativeQuery(sql);

         query.setParameter("email", email);

         query.executeUpdate();
   }

    public void deleteById( long id){

        String sql = "DELETE FROM students WHERE id = :id";

        Query query = entityManager.createNativeQuery(sql);

        query.setParameter("id", id);

        query.executeUpdate();


}*/

   /* @Override
    public Optional<Student> findByEmail(String email) {
        final String sql = "SELECT s FROM Student s WHERE s.email = :email";
        Query query = entityManager.createQuery(sql);
        query.setParameter("email", email);

        Student student = (Student) query.getSingleResult();
        return Optional.ofNullable(student);
    }*/

    /*@Override
    public List<Student> findAll(){
        String sql="select s * from students s";
        Query query = entityManager.createQuery(sql);
        return query.getResultList();
    }*/

 /*@Transactional
    @Override
    public void save(final Student student) {
        String sql = "INSERT INTO Student s (id, name, age, email, phone, gender, registrationDate) VALUES (:id, :name, :age, :email, :phone, :gender, :registrationDate)";

        Query query = entityManager.createQuery(sql);
        query.setParameter("id", student.getId());
        query.setParameter("name", student.getName());
        query.setParameter("age", student.getAge());
        query.setParameter("email", student.getEmail());
        query.setParameter("phone", student.getPhone());
        query.setParameter("gender", student.getGender());
        query.setParameter("registrationDate", student.getRegistrationDate());

        query.executeUpdate();}*/

}