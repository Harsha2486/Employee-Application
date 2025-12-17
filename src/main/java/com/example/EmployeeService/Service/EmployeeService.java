package com.example.EmployeeService.Service;


import com.example.EmployeeService.Model.Employee;
import com.example.EmployeeService.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public Optional<Employee> getEmployeeById(int id){
        return employeeRepository.findById(id);
    }

    public Employee createEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(int id, Employee employee){
        Optional<Employee> optionalEmp = employeeRepository.findById(id);

        Employee existingEmp = optionalEmp.get();
        existingEmp.setName(employee.getName());
        existingEmp.setAge(employee.getAge());
        existingEmp.setEmail(employee.getEmail());
        return employeeRepository.save(existingEmp);
    }

    public void deleteEmployee(int id){
        employeeRepository.deleteById(id);
    }


}
