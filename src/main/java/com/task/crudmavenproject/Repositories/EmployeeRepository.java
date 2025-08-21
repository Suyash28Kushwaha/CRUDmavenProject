package com.task.crudmavenproject.Repositories;

import com.task.crudmavenproject.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findAllByDeletedFalse();
    Optional<Employee> findByIdAndDeletedFalse(Long id);
    boolean existsByEmailAndDeletedFalse(String email);
    List<Employee> findBySalaryBetweenAndDeletedFalse(Double minSalary, Double maxSalary);
}