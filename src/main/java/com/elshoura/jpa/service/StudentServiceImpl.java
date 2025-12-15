package com.elshoura.jpa.service;

import com.elshoura.jpa.errors.dtos.GeneralResponse;
import com.elshoura.jpa.errors.exception.StudentNotFoundException;
import com.elshoura.jpa.models.dtos.request.StudentRequest;
import com.elshoura.jpa.models.dtos.response.StudentResponse;
import com.elshoura.jpa.models.entitys.Student;
import com.elshoura.jpa.repository.StudentRepository;
import com.elshoura.jpa.utils.mapper.StudentMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

import static com.elshoura.jpa.utils.mapper.StudentMapper.toStudent;
import static com.elshoura.jpa.utils.timming.TimeStamp.currentTimestampOfUtc;

@Slf4j
@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

private final StudentRepository studentRepository;

private static final String STUDENT_NOT_FOUND_DESCRIPTION = "Student doesn't exist in our System";

    @Override
    @Transactional
    public ResponseEntity<GeneralResponse> save(StudentRequest studentRequest){
        Student student =toStudent(studentRequest);

        studentRepository.save(student);

        return new ResponseEntity<>(
                new GeneralResponse(200, "Storage completed successfully", currentTimestampOfUtc()),
                HttpStatus.OK);
    }
    @Override
    @Transactional
    public ResponseEntity<GeneralResponse> saveAll(Collection<StudentRequest> studentRequest){
        Collection<Student> studentCollection =studentRequest.stream()
                        .map(StudentMapper::toStudent)
                                .toList();
        studentRepository.saveAll(studentCollection);
        return new ResponseEntity<>(
                new GeneralResponse(201, "Storage completed successfully", currentTimestampOfUtc()),
                HttpStatus.OK);
    }
    @Override
    @Transactional
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    @Transactional
    public StudentResponse findByEmail( String email){

       StudentResponse studentResponse= studentRepository.findByEmail(email)
             .map(StudentMapper::toStudentResponse)

             .orElseThrow(()-> new StudentNotFoundException( STUDENT_NOT_FOUND_DESCRIPTION+" "+ email));

        log.debug("Student  found {}", studentResponse );
        return studentResponse;
    }
    @Override
    @Transactional
    public StudentResponse findById(Long id){

          StudentResponse studentResponse =studentRepository.findById(id)
                .map(StudentMapper::toStudentResponse)

                .orElseThrow(()-> new StudentNotFoundException(STUDENT_NOT_FOUND_DESCRIPTION+" "+ id));

        log.info("Student  found {}",studentResponse );
        return studentResponse;
    }
    @Override
    @Transactional
   public void updateStudent(StudentRequest studentRequest, Long addressId){
        Student foundStudent= studentRepository.findById(addressId)
                .orElseThrow(()-> new StudentNotFoundException(STUDENT_NOT_FOUND_DESCRIPTION+" "+ addressId));

         Student updateStudent =toStudent(studentRequest,addressId,foundStudent.getAddress().getId());

    studentRepository.save(updateStudent);

   }
    @Override
    @Transactional
    public void deleteById(long id ){
        studentRepository.deleteById(id);
    }
    @Override
    @Transactional
    public void deleteByEmail(String email ){

        studentRepository.deleteByEmail(email);
    }
    @Override
    @Transactional
    public void deleteAll(){
        studentRepository.deleteAll();
    }

}
