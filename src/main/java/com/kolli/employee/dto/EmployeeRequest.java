package com.kolli.employee.dto;
import javax.validation.constraints.*;
public class EmployeeRequest {
 @NotBlank(message="name is required") private String name;
 @NotBlank @Email(message="email must be valid") private String email;
 private String department; private String designation;
 @PositiveOrZero(message="salary must not be negative") private Double salary;
 public String getName(){return name;} public void setName(String n){name=n;}
 public String getEmail(){return email;} public void setEmail(String e){email=e;}
 public String getDepartment(){return department;} public void setDepartment(String d){department=d;}
 public String getDesignation(){return designation;} public void setDesignation(String d){designation=d;}
 public Double getSalary(){return salary;} public void setSalary(Double s){salary=s;}
}
