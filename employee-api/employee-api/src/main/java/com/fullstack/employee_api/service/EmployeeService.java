package com.fullstack.employee_api.service;

import com.fullstack.employee_api.pojo.Employee;
import com.fullstack.employee_api.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class EmployeeService {
    @Autowired
    EmployeeRepository er;

    public EmployeeService(){

    }
    public List<Employee> getEmployees(){
        return er.findAll();
    }
    public List<Employee> getHighSalaryEmployees(){
        return er.findAll().stream().filter(e->e.getSalary() > 50000).toList();
    }
    public Employee getEmployeeById(int id){
        return er.findById(id).orElse(null);
    }
    public Employee addEmployee(Employee e){
        return er.save(e);
    }
    public Employee updateEmployee(int id, Employee e){
        e.setId(id);
        return er.save(e);
    }

    public String deleteEmployee(int id){
        er.deleteById(id);
        return "deleted";
    }
}
