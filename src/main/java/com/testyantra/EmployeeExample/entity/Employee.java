package com.testyantra.EmployeeExample.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;
    private Long phone;
    private String address;
    private String gender;
    private String email;
    private Integer age;
    private Double salary;
    private String department;
    private LocalDate doj;
    private Integer yearsOfExperience;
    private LocalDateTime accountCreatedDateAndTime=LocalDateTime.now();



}
