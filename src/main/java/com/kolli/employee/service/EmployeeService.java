package com.kolli.employee.service;
import com.kolli.employee.dto.EmployeeRequest; import com.kolli.employee.exception.ResourceNotFoundException;
import com.kolli.employee.model.Employee; import com.kolli.employee.repository.EmployeeRepository;
import org.springframework.cache.annotation.*; import org.springframework.data.domain.*;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service
public class EmployeeService {
 private final EmployeeRepository repo;
 public EmployeeService(EmployeeRepository repo){this.repo=repo;}
 @Transactional public Employee create(EmployeeRequest r){ return repo.save(toEntity(r)); }
 @Cacheable(value="employees",key="#id")
 public Employee getById(Long id){ return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee not found: "+id)); }
 public Page<Employee> list(Pageable p){ return repo.findAll(p); }
 @CachePut(value="employees",key="#id") @Transactional
 public Employee update(Long id,EmployeeRequest r){ Employee e=getById(id); e.setName(r.getName()); e.setEmail(r.getEmail()); e.setDepartment(r.getDepartment()); e.setDesignation(r.getDesignation()); e.setSalary(r.getSalary()); return repo.save(e); }
 @CacheEvict(value="employees",key="#id") @Transactional
 public void delete(Long id){ if(!repo.existsById(id)) throw new ResourceNotFoundException("Employee not found: "+id); repo.deleteById(id); }
 private Employee toEntity(EmployeeRequest r){ return new Employee(r.getName(),r.getEmail(),r.getDepartment(),r.getDesignation(),r.getSalary()); }
}
