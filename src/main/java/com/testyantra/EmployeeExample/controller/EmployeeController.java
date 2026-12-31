package com.testyantra.EmployeeExample.controller;

import com.testyantra.EmployeeExample.dto.EmployeeDto;
import com.testyantra.EmployeeExample.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;


    @GetMapping("/{employeeId}")
    public EmployeeDto getEmployeeById(@PathVariable Long employeeId) {
       return employeeService.getEmployeeById(employeeId);
    }

    @GetMapping
    public List<EmployeeDto> getAllEmployees(@RequestParam(required = false) String name,@RequestParam(required = false) String department) {
        if(department!=null) return employeeService.getAllEmployeesByDepartment(department);
        if(name!=null){
            return employeeService.getAllEmployeesByName(name);
        }
        return employeeService.getAllEmployees();

    }


}
