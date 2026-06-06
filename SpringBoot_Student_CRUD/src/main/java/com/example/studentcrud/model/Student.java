package com.example.studentcrud.model;
import jakarta.persistence.*;
@Entity
public class Student{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
private String name;
private String major;
private Double grade;
public Student(){}
public Long getId(){return id;}
public void setId(Long id){this.id=id;}
public String getName(){return name;}
public void setName(String name){this.name=name;}
public String getMajor(){return major;}
public void setMajor(String major){this.major=major;}
public Double getGrade(){return grade;}
public void setGrade(Double grade){this.grade=grade;}
}