package com.abc_school.africa.controllers;

import com.abc_school.africa.models.dtos.Todos;
import com.abc_school.africa.models.entities.Student;
import com.abc_school.africa.models.entities.StudentV2;
import com.abc_school.africa.repositories.StudentRepo;
import com.abc_school.africa.repositories.StudentRepoV2;
import com.abc_school.africa.services.ExternalWrapperService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/{version}/students")
public class CustomerController {

    /**
     * 1. query param
     * 2. path-segment
     * 3. request headers
     * 4. media type param
     */
    private final StudentRepo studentRepo;
    private final StudentRepoV2 studentRepoV2;

    public CustomerController(StudentRepo studentRepo, StudentRepoV2 studentRepoV2) {
        this.studentRepo = studentRepo;
        this.studentRepoV2 = studentRepoV2;
    }

    @GetMapping(version = "1")
    public List<Student> getAllStudents() {
        System.out.println("Version 1.0");
        return studentRepo.findAll();
    }

    @GetMapping(version = "2.0")
    public List<StudentV2> getAllStudentsV2() {
        System.out.println("Version 2.0");
        return studentRepoV2.findAll();
    }

    @PostMapping(version = "1.0")
    public ResponseEntity<Student> createStudent(@RequestBody Student studentReq) {
        Student newStudent = studentRepo.save(studentReq);
        return ResponseEntity.ok().body(newStudent);
    }

    @PostMapping(version = "2.0")
    public ResponseEntity<StudentV2> createStudent(@RequestBody StudentV2 studentReq) {
        StudentV2 newStudent = studentRepoV2.save(studentReq);
        return ResponseEntity.ok().body(newStudent);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (!studentRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        studentRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getOne(@PathVariable Long id) {
        Optional<Student> student = studentRepo.findById(id);
        return student.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }


    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentReq){
        Optional<Student> student = studentRepo.findById(id);

        if(student.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        Student existingStudent = student.get();
        existingStudent.setEmail(studentReq.getEmail());
        existingStudent.setActive(studentReq.isActive());
        existingStudent.setFullName(studentReq.getFullName());

        studentRepo.save(existingStudent);
        return ResponseEntity.ok(existingStudent);
    }

}
