package com.example.studentcrud.service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.studentcrud.model.Student;
import com.example.studentcrud.repository.StudentRepository;
@Service
public class StudentService{
private final StudentRepository repo;
public StudentService(StudentRepository repo){this.repo=repo;}
public List<Student> all(){return repo.findAll();}
public Student save(Student s){return repo.save(s);}
public void delete(Long id){repo.deleteById(id);}
}