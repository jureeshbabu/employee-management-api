package com.kolli.employee.repository;
import com.kolli.employee.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface EmployeeRepository extends JpaRepository<Employee,Long>{ Optional<Employee> findByEmail(String email); }
