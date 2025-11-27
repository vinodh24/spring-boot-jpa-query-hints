package com.vinodh.controller;

import com.vinodh.entity.Employee;
import com.vinodh.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        logger.info("Request to create employee: {}", employee);
        Employee savedEmployee = employeeService.saveEmployee(employee);
        logger.info("Employee created successfully with id: {}", savedEmployee.getId());
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        logger.info("Fetching all employees");
        List<Employee> employees = employeeService.fetchEmployees();
        logger.info("Total employees fetched: {}", Optional.of(employees.size()));
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        logger.info("Fetching employee with id: {}", id);
        Optional<Employee> employee = employeeService.getEmployeeById(id);
        if (employee.isPresent()) {
            logger.info("Employee found: {}", employee.get());
            return ResponseEntity.ok(employee.get());
        } else {
            logger.warn("Employee with id {} not found", id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/salary/{amount}")
    public ResponseEntity<List<Employee>> getEmployeesBySalaryRange(@PathVariable double amount) {
        List<Employee> employees = employeeService.getEmployeesBySalary(amount);
        logger.info("Employees found: {}", Optional.of(employees.size()));
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/count")
    public ResponseEntity<String> getTotalEmployeeCount() {
        int count = employeeService.fetchEmployees().size();
        logger.info("Total employee count: {}", Optional.of(count));
        return ResponseEntity.ok("Total employee record count = " + count);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee employeeDetails) {
        logger.info("Request to update employee with id: {}", id);
        Optional<Employee> existingEmployee = employeeService.getEmployeeById(id);
        if (existingEmployee.isPresent()) {
            Employee updatedEmployee = employeeService.updateEmployee(id, employeeDetails);
            logger.info("Employee updated successfully: {}", updatedEmployee);
            return ResponseEntity.ok(updatedEmployee);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        logger.info("Request to delete employee with id: {}", id);
        boolean isDeleted = employeeService.deleteEmployee(id);
        if (isDeleted) {
            logger.info("Employee deleted successfully with id: {}", id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
