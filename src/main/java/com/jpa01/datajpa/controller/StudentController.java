package com.jpa01.datajpa.controller;

import com.fasterxml.jackson.databind.BeanProperty;
import com.jpa01.datajpa.entity.Student;
import com.jpa01.datajpa.repo.Studentrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    Studentrepo studentrepo;

//    Create
    @PostMapping
    public Student createStudent(@RequestBody Student student){
        return studentrepo.save(student);
    }

//    Read 1
    @GetMapping("/{id}")
    public  Student getStudent(@PathVariable Long id){
        return  studentrepo.findById(id).orElse(null);
    }
//    Read All
    @GetMapping
    public List<Student> getAllStudent(){
        return studentrepo.findAll();
    }

//    Update
    @PatchMapping("/{id}")
    public Student updateStudent(@PathVariable Long id,
                             @RequestParam(required = false) String name,
                             @RequestParam(required = false) String email) {
    Student student = studentrepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Student Not Found"));

    if (name != null && !name.isEmpty()) {
        student.setName(name);
    }
    if (email != null && !email.isEmpty()) {
        student.setEmail(email);
    }
    return studentrepo.save(student);
}

    //  delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        if (!studentrepo.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
        }
        studentrepo.deleteById(id);
        return ResponseEntity.ok("Student deleted");
    }


    //    search
    @GetMapping("/search")
    public List<Student> searchStudentsByName(@RequestParam(required = false) String name) {
        if (name != null && !name.isEmpty()) {
            return studentrepo.findByNameContainingIgnoreCase(name);
        }
        return studentrepo.findAll();
    }
}
