package com.testyantra.EmployeeExample.service;

import com.testyantra.EmployeeExample.dto.EmployeeDto;
import com.testyantra.EmployeeExample.entity.Employee;
import com.testyantra.EmployeeExample.repository.EmployeeRepo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import  com.testyantra.EmployeeExample.entity.Employee;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepo employeeRepo;
    private final ModelMapper modelMapper;




    public EmployeeDto getEmployeeById(Long employeeId) {
        Employee employee =employeeRepo.findById(employeeId).orElseThrow(()->new NoSuchElementException("Employee with id " + employeeId + " does not exist"));
        return modelMapper.map(employee, EmployeeDto.class);
    }

    public List<EmployeeDto> getAllEmployees() {
        List<Employee> employees=employeeRepo.findAll();

        List<EmployeeDto> employeeDtos=new ArrayList<>();
        for(Employee employee:employees){
            employeeDtos.add(modelMapper.map(employee, EmployeeDto.class));
        }
        return employeeDtos;
    }

    public List<EmployeeDto> getAllEmployeesByName(String name) {
        List<Employee> employees=employeeRepo.findByName(name);

        List<EmployeeDto> employeeDtos=new ArrayList<>();
        for(Employee employee:employees){
            employeeDtos.add(modelMapper.map(employee, EmployeeDto.class));
        }
        return employeeDtos;


    }

    public List<EmployeeDto> getAllEmployeesByDepartment(String department) {
        List<Employee> employees=employeeRepo.findByDepartment(department);

        List<EmployeeDto> employeeDtos=new ArrayList<>();
        for(Employee employee:employees){
            employeeDtos.add(modelMapper.map(employee, EmployeeDto.class));
        }
        return employeeDtos;

    }
}
