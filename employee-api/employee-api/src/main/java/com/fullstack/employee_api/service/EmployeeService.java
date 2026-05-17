package com.fullstack.employee_api.service;

import com.fullstack.employee_api.pojo.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class EmployeeService {
    List<Employee> employees;

    public EmployeeService(){
        employees= new ArrayList<>();
        employees.add(new Employee(1, "Rahul", "IT", 60000));
        employees.add(new Employee(2, "Ankit", "HR", 45000));
        employees.add(new Employee(3, "Sneha", "Finance", 80000));
        employees.add(new Employee(4, "Priya", "IT", 70000));
        employees.add(new Employee(5, "Arjun", "Admin", 35000));
    }
    public List<Employee> getEmployees(){
        return employees;
    }
    public List<Employee> getHighSalaryEmployees(){
        return employees.stream().filter(e->e.getSalary() > 50000).toList();
    }
    public Employee getEmployeeById(int id){
        Optional<Employee> res =  employees.stream().filter(e->e.getId() == id).findFirst();
        return res.orElse(null);
    }
    public Employee addEmployee(Employee e){
        employees.add(e);
        return e;
    }
    public Employee updateEmployee(int id, Employee e){
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getId() == id) {
                e.setId(id);
                employees.set(i, e);
                return e;
            }
        }
        return null;
    }

    public String deleteEmployee(int id){
        return  employees.removeIf(e->e.getId() == id) ? "Deleted" : "Not found";
    }
}
