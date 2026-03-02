package com.lpu.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
   
    private int id;

    private String name;
    private String phone;
    private String email;
    private double salary;
    private String department;

     public Employee() {
    }

     public Employee(int id,String name, String phone, String email, double salary, String department) {
    	 this.id=id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.salary = salary;
        this.department = department;
    }

 
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}