package com.fullstack.employee_api.controller;

import com.fullstack.employee_api.pojo.Employee;
import com.fullstack.employee_api.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    @GetMapping("/hello")
    public String hello() {
        return "Hello Spring Boot";
    }

    @GetMapping("/employees")
    public List<Employee> getEmployees(){
        return employeeService.getEmployees();
    }



    @GetMapping("/employees/high-salary")
    public List<Employee> getHighSalaryEmployees(){
        return employeeService.getHighSalaryEmployees();
    }

    @GetMapping("/employees/{id}")
    public Employee getEmployeeById(@PathVariable int id){
        return employeeService.getEmployeeById(id);
    }

    @PostMapping("/employee")
    public Employee addEmployee(@RequestBody Employee e){
        return employeeService.addEmployee(e);
    }

    @PutMapping("/employee/{id}")
    public Employee updateEmployee(@PathVariable int id, @RequestBody Employee e){return employeeService.updateEmployee(id,e);}

    @DeleteMapping("/employee/{id}")
    public String deleteEmployee(@PathVariable int id){return employeeService.deleteEmployee(id);}
}
