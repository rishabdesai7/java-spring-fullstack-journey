package com.fullstack.employee_api.controller;

import com.fullstack.employee_api.dto.EmployeeRequestDTO;
import com.fullstack.employee_api.dto.EmployeeResponseDTO;
import com.fullstack.employee_api.pojo.Employee;
import com.fullstack.employee_api.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    static Employee reqToEmp(EmployeeRequestDTO req) {
        return new Employee(
                req.getName(),
                req.getDepartment(),
                req.getSalary()
        );
    }

    static EmployeeResponseDTO empToRes(Employee e) {
        return new EmployeeResponseDTO(
                e.getId(),
                e.getName(),
                e.getDepartment()
        );
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello Spring Boot";
    }

    @GetMapping("/employees")
    public List<EmployeeResponseDTO> getEmployees() {
        return employeeService.getEmployees().stream().map(EmployeeController::empToRes).toList();
    }


    @GetMapping("/employees/high-salary")
    public List<EmployeeResponseDTO> getHighSalaryEmployees() {
        return employeeService.getHighSalaryEmployees().stream().map(EmployeeController::empToRes).toList();
    }

    @GetMapping("/employees/{id}")
    public EmployeeResponseDTO getEmployeeById(@PathVariable int id) {
        return empToRes(employeeService.getEmployeeById(id));
    }

    @PostMapping("/employee")
    public EmployeeResponseDTO addEmployee(@Valid @RequestBody EmployeeRequestDTO e) {
        Employee employee = reqToEmp(e);
        employee = employeeService.addEmployee(employee);
        return empToRes(employee);
    }

    @PutMapping("/employee/{id}")
    public EmployeeResponseDTO updateEmployee(@PathVariable int id, @Valid @RequestBody EmployeeRequestDTO e) {
        return empToRes(employeeService.updateEmployee(id, reqToEmp(e)));
    }

    @DeleteMapping("/employee/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return employeeService.deleteEmployee(id);
    }
}
