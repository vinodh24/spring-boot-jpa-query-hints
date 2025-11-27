package com.vinodh.service;

import com.vinodh.entity.Employee;
import com.vinodh.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    @Autowired
    private EmployeeRepository repository;

    public Employee saveEmployee(Employee employee) {
        logger.info("Saving employee: {}", employee);
        Employee savedEmployee = repository.save(employee);
        logger.info("Employee saved with id: {}", savedEmployee.getId());
        return savedEmployee;
    }

    public List<Employee> fetchEmployees() {
        logger.info("Fetching all employees");
        return repository.findAllOptimized();
    }

    public Optional<Employee> getEmployeeById(Long id) {
        logger.info("Fetching employee with id: {}", id);
        return repository.findById(id);
    }

    public List<Employee> getEmployeesBySalary(double salary) {
        logger.info("Fetching employees with salary >= {}", salary);
        return repository.findEmployeesWithSalaryGreaterThan(salary);
    }

    public Employee updateEmployee(Long id, Employee employeeDetails) {
        logger.info("Updating employee with id: {}", id);
        Optional<Employee> existingEmployee = repository.findById(id);
        if (existingEmployee.isPresent()) {
            Employee emp = existingEmployee.get();
            emp.setName(employeeDetails.getName());
            emp.setSalary(employeeDetails.getSalary());
            emp.setDept(employeeDetails.getDept());
            Employee updatedEmployee = repository.save(emp);
            logger.info("Employee updated successfully: {}", updatedEmployee);
            return updatedEmployee;
        } else {
            logger.warn("Employee with id {} not found for update", id);
            return null;
        }
    }

    public boolean deleteEmployee(Long id) {
        logger.info("Deleting employee with id: {}", id);
        Optional<Employee> existingEmployee = repository.findById(id);
        if (existingEmployee.isPresent()) {
            repository.deleteById(id);
            logger.info("Employee deleted successfully with id: {}", id);
            return true;
        } else {
            logger.warn("Employee with id {} not found for deletion", id);
            return false;
        }
    }
}
