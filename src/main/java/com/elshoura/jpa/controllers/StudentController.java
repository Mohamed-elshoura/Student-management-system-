package com.elshoura.jpa.controllers;

import com.elshoura.jpa.errors.dtos.GeneralResponse;
import com.elshoura.jpa.models.dtos.request.StudentRequest;
import com.elshoura.jpa.models.dtos.response.StudentResponse;
import com.elshoura.jpa.service.StudentService;
import com.elshoura.jpa.utils.mapper.StudentMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@CrossOrigin(origins = "http://localhost:63342")
@RequiredArgsConstructor
@RequestMapping("student")
public class StudentController {

    private final StudentService studentService;

    @PostMapping("save")
    public  ResponseEntity<GeneralResponse>  insertStudentApi(@Valid @RequestBody StudentRequest studentRequest){

    return studentService.save(studentRequest);

    }
    @PostMapping("saveAll")
    public  ResponseEntity<GeneralResponse>  insertAllStudentApi(@Valid @RequestBody List<StudentRequest> studentRequest){


    return studentService.saveAll(studentRequest);

    }
    @GetMapping("findAll")
    public List<StudentResponse> findAll(){
        return studentService.findAll().stream()
                .map(StudentMapper::toStudentResponse)
                .toList();
    }

    @PostMapping("findByEmail")
    public StudentResponse findByEmail( @RequestParam String email){
       return studentService.findByEmail(email);
    }

    @GetMapping("findById/{id}")
    public StudentResponse findStudentByIdApi(@PathVariable Long id){

        return studentService.findById(id);
    }
    @PutMapping("update")
    public ResponseEntity<String> updateStudentApi(@Valid @RequestBody StudentRequest studentRequest, @RequestParam long id) {

        studentService.updateStudent(studentRequest, id);
        return ResponseEntity.ok("Student updated successfully");
    }

    @DeleteMapping("/deleteById")
    public void deleteById(@RequestParam long id){

        studentService.deleteById(id);

    }

    @DeleteMapping("/deleteByEmail")
    public void deleteByEmail(@RequestParam String email){
        studentService.deleteByEmail(email);
    }
    @DeleteMapping("/deleteAll")
    public void deleteAll(){

        studentService.deleteAll();
        log.info("Successfully delete all students from our system.");

    }

}
