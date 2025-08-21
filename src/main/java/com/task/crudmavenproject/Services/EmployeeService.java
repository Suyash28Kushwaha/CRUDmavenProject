package com.task.crudmavenproject.Services;

import com.task.crudmavenproject.Entity.Employee;
import com.task.crudmavenproject.Entity.Event;
import com.task.crudmavenproject.Repositories.EmployeeRepository;
import com.task.crudmavenproject.Exception.ResourceNotFoundException;
import com.task.crudmavenproject.Repositories.EventRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EventRepository eventRepository;
    private final EventService eventService;

    public EmployeeService(EmployeeRepository employeeRepository, EventRepository eventRepository, EventService eventService) {
        this.employeeRepository = employeeRepository;
        this.eventRepository = eventRepository;
        this.eventService = eventService;
    }
    public Employee addEmployee(Employee employee) {
        Employee savedEmployee = employeeRepository.save(employee);

        eventService.createEvent(
                new Event("CREATE", "Created employee with id " + savedEmployee.getId())
        );
        return savedEmployee;
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAllByDeletedFalse();
    }

    public Employee getEmployeeById(Long id) {
        return employeeRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + id));
    }

    public Employee updateEmployee(Long id, Employee employeeDetails) {
        Employee employee = employeeRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + id));

        employee.setFirstName(employeeDetails.getFirstName());
        employee.setLastName(employeeDetails.getLastName());
        employee.setEmail(employeeDetails.getEmail());

        Employee updatedEmployee = employeeRepository.save(employee);

        eventService.createEvent(
                new Event("UPDATE", "Updated employee with id " + updatedEmployee.getId())
        );

        return updatedEmployee;
    }

    public void deleteEmployee(Long id) {
        Employee employee = employeeRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + id));

        employee.setDeleted(true);
        employeeRepository.save(employee);

        eventService.createEvent(
                new Event("DELETE", "Deleted employee with id " + id)
        );
    }
    public List<Employee> getEmployeesBySalaryRange(Double minSalary, Double maxSalary) {
        return employeeRepository.findBySalaryBetweenAndDeletedFalse(minSalary, maxSalary);

    }
}
