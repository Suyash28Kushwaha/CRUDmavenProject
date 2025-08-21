package com.task.crudmavenproject.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "emp_details")

public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name="first_name",nullable = false)
    @NotBlank(message = "First name cannot be blank")
    private String firstName;
    @Column(name="last_name", nullable = false)
    @NotBlank(message = "Last name cannot be blank")
    private String lastName;
    @Column(name="email",nullable = false, unique = true)
    @NotBlank(message = "Email cannot be blank")
    @Email(message = "The email must be valid and not empty")
    private String email;
    @Column(name="salary",nullable = false)
    private Double salary;
    @Column(name="deleted",nullable = false)
    private boolean deleted = false;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
