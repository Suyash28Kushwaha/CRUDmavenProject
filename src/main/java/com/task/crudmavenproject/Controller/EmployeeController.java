package com.task.crudmavenproject.Controller;

import com.task.crudmavenproject.Entity.Employee;
import com.task.crudmavenproject.Response.ApiResponseWrapper;
import com.task.crudmavenproject.Services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@CrossOrigin(origins = "*")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/employee/add")
    public ResponseEntity<ApiResponseWrapper<Employee>> addEmployee(@Valid @RequestBody Employee employee) {
        Employee savedEmployee = employeeService.addEmployee(employee);
        return ResponseEntity.ok(ApiResponseWrapper.success("Employee created successfully", savedEmployee));
    }

    @GetMapping("/employee/all")
    public ResponseEntity<ApiResponseWrapper<List<Employee>>> getAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(ApiResponseWrapper.success("Employees fetched successfully", employees));
    }

    @GetMapping("/employee/{id}")
    public ResponseEntity<ApiResponseWrapper<Employee>> getEmployeeById(@PathVariable Long id) {
        Employee employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(ApiResponseWrapper.success("Employee found", employee));
    }

    @PutMapping("/employee/update/{id}")
    public ResponseEntity<ApiResponseWrapper<Employee>> updateEmployee(
            @PathVariable Long id, @Valid @RequestBody Employee employeeDetails) {
        Employee updatedEmployee = employeeService.updateEmployee(id, employeeDetails);
        return ResponseEntity.ok(ApiResponseWrapper.success("Employee updated successfully", updatedEmployee));
    }

    @DeleteMapping("/employee/delete/{id}")
    public ResponseEntity<ApiResponseWrapper<String>> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok(ApiResponseWrapper.success("Employee deleted successfully", "Deleted"));
    }
    @GetMapping("/employee/salary-range")
    public ResponseEntity<ApiResponseWrapper<List<Employee>>> getEmployeesBySalaryRange(
            @RequestParam Double minSalary,
            @RequestParam Double maxSalary) {

        List<Employee> employees = employeeService.getEmployeesBySalaryRange(minSalary, maxSalary);

        return ResponseEntity.ok(
                ApiResponseWrapper.success("Employees in salary range", employees)
        );
    }
}
