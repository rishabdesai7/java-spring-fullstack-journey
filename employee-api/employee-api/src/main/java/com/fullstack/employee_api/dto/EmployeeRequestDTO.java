package com.fullstack.employee_api.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class EmployeeRequestDTO {

    @NotBlank(
            message = "Name cannot be blank"
    )
    private String name;

    @NotBlank(
            message = "Message cannot be blank"
    )
    private String department;

    @Positive(
            message = "Salary must not be negative"
    )
    private double salary;
    public EmployeeRequestDTO() {
    }
    public EmployeeRequestDTO(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

}
