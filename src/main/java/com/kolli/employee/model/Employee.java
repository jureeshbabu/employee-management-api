package com.kolli.employee.model;
import javax.persistence.*; import java.io.Serializable;
@Entity @Table(name="employees")
public class Employee implements Serializable {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 @Column(nullable=false,unique=true) private String email;
 private String department; private String designation; private Double salary;
 public Employee(){} public Employee(String n,String e,String d,String des,Double s){name=n;email=e;department=d;designation=des;salary=s;}
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getName(){return name;} public void setName(String n){name=n;}
 public String getEmail(){return email;} public void setEmail(String e){email=e;}
 public String getDepartment(){return department;} public void setDepartment(String d){department=d;}
 public String getDesignation(){return designation;} public void setDesignation(String d){designation=d;}
 public Double getSalary(){return salary;} public void setSalary(Double s){salary=s;}
}
