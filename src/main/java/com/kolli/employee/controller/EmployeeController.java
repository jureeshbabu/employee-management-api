package com.kolli.employee.controller;
import com.kolli.employee.dto.EmployeeRequest; import com.kolli.employee.model.Employee;
import com.kolli.employee.service.EmployeeService;
import org.springframework.data.domain.*; import org.springframework.http.*;
import org.springframework.web.bind.annotation.*; import javax.validation.Valid;
@RestController @RequestMapping("/api/employees")
public class EmployeeController {
 private final EmployeeService service;
 public EmployeeController(EmployeeService s){service=s;}
 @PostMapping public ResponseEntity<Employee> create(@Valid @RequestBody EmployeeRequest r){ return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r)); }
 @GetMapping("/{id}") public Employee get(@PathVariable Long id){ return service.getById(id); }
 @GetMapping public Page<Employee> list(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="10") int size,
   @RequestParam(defaultValue="id") String sortBy,@RequestParam(defaultValue="asc") String direction){
   Sort sort="desc".equalsIgnoreCase(direction)?Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
   return service.list(PageRequest.of(page,size,sort)); }
 @PutMapping("/{id}") public Employee update(@PathVariable Long id,@Valid @RequestBody EmployeeRequest r){ return service.update(id,r); }
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ service.delete(id); return ResponseEntity.noContent().build(); }
}
