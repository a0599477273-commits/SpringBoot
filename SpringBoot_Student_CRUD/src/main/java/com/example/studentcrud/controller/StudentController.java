package com.example.studentcrud.controller;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.example.studentcrud.model.Student;
import com.example.studentcrud.service.StudentService;
@RestController
@RequestMapping("/students")
public class StudentController{
private final StudentService service;
public StudentController(StudentService service){this.service=service;}
@GetMapping public List<Student> all(){return service.all();}
@PostMapping public Student add(@RequestBody Student s){return service.save(s);}
@DeleteMapping("/{id}") public void delete(@PathVariable Long id){service.delete(id);}
}