package com.example.EmployeeService.Controller;

import com.example.EmployeeService.Model.Employee;
import com.example.EmployeeService.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/list")
    public ResponseEntity<Object> getAllEmployees(){
        List<Employee> empList = employeeService.getAllEmployees();
        if(empList.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(empList);
    }

    @PreAuthorize("hasAnyRole('USER',ADMIN'")
    @GetMapping("/list/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable int id){
        Optional<Employee> emp = employeeService.getEmployeeById(id);

        if(emp.isEmpty()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return ResponseEntity.ok(emp.orElse(null));

    }
    @PreAuthorize("hasAuthority('EMPLOYEE_CREATE')")
    @PostMapping("/create")
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee){

        Employee emp = employeeService.createEmployee(employee);

        if(emp == null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(emp);
    }
    @PreAuthorize("hasAuthority('EMPLOYEE_UPDATE')")
    @PutMapping("/update/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable int id,
                                                   @RequestBody Employee employee){
        Employee updated = employeeService.updateEmployee(id, employee);

        return ResponseEntity.status(HttpStatus.OK).body(updated);

    }
    @PreAuthorize("hasAuthority('EMPLOYEE_DELETE')")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Object> deleteEmployee(@PathVariable int id){
        employeeService.deleteEmployee(id);
        return ResponseEntity.status(HttpStatus.OK).body("Employee " +
                "Deleted successfully for id :" + id);
    }
}
