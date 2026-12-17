package com.manireddy.employees;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService service;
    public EmployeeController(EmployeeService service){this.service=service;}
    @GetMapping public List<Employee> list(@RequestParam(required=false) String department,@RequestParam(required=false) String search){return service.list(department,search);}
    @GetMapping("/{id}") public Employee get(@PathVariable long id){return service.get(id);}
    @PostMapping public ResponseEntity<Employee> create(@Valid @RequestBody EmployeeRequest request){
        Employee employee=service.create(request);
        return ResponseEntity.created(URI.create("/api/employees/"+employee.getId())).body(employee);
    }
    @PutMapping("/{id}") public Employee update(@PathVariable long id,@Valid @RequestBody EmployeeRequest request){return service.update(id,request);}
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable long id){service.delete(id);}
}
