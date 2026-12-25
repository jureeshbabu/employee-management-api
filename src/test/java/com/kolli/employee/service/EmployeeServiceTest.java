package com.kolli.employee.service;
import com.kolli.employee.dto.EmployeeRequest; import com.kolli.employee.exception.ResourceNotFoundException;
import com.kolli.employee.model.Employee; import com.kolli.employee.repository.EmployeeRepository;
import org.junit.jupiter.api.*; import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*; import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*; import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {
 @Mock EmployeeRepository repo; @InjectMocks EmployeeService service;
 @Test void createSaves(){ EmployeeRequest r=new EmployeeRequest(); r.setName("Asha"); r.setEmail("asha@example.com");
   when(repo.save(any(Employee.class))).thenAnswer(i->i.getArgument(0));
   assertEquals("Asha",service.create(r).getName()); }
 @Test void getMissingThrows(){ when(repo.findById(99L)).thenReturn(Optional.empty());
   assertThrows(ResourceNotFoundException.class,()->service.getById(99L)); }
 @Test void deleteEvictsAndDeletes(){ when(repo.existsById(1L)).thenReturn(true); service.delete(1L); verify(repo).deleteById(1L); }
}
