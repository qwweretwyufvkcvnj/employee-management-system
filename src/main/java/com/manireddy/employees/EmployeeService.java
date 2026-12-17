package com.manireddy.employees;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
import java.util.Locale;
@Service
@Transactional(readOnly=true)
public class EmployeeService {
    private final EmployeeRepository repository;
    public EmployeeService(EmployeeRepository repository){this.repository=repository;}
    public List<Employee> list(String department, String search){
        String q=search==null?"":search.strip().toLowerCase(Locale.ROOT);
        return repository.findAll(Sort.by("name","id")).stream()
            .filter(e -> department==null || department.isBlank() || e.getDepartment().equalsIgnoreCase(department.strip()))
            .filter(e -> (e.getName()+" "+e.getEmail()+" "+e.getJobTitle()).toLowerCase(Locale.ROOT).contains(q))
            .toList();
    }
    public Employee get(long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Employee not found"));}
    @Transactional public Employee create(EmployeeRequest request){
        checkEmail(request.email(),null);
        return repository.saveAndFlush(new Employee(request));
    }
    @Transactional public Employee update(long id,EmployeeRequest request){
        Employee employee=get(id);
        checkEmail(request.email(),id);
        employee.update(request);
        return repository.saveAndFlush(employee);
    }
    @Transactional public void delete(long id){repository.delete(get(id));}
    private void checkEmail(String email, Long currentId){
        repository.findByEmail(email.trim().toLowerCase(Locale.ROOT)).filter(e->!e.getId().equals(currentId))
            .ifPresent(e->{throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already exists");});
    }
}
