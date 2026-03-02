package com.lpu.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.lpu.demo.entity.Employee;
import com.lpu.demo.service.EmployeeService;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService service;

     @PostMapping("/addemployees")
    public Employee saveEmployee(@RequestBody Employee e) {
        return service.saveData(e);
    }

     @GetMapping("/getEmployees")
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }

     @GetMapping("/getByID")
    public Employee getEmployeeById(@RequestParam int id) {
        return service.getEmployeeById(id);
    }

 
    @DeleteMapping("/Deletemployees")
    public String deleteEmployee(@RequestParam int id) {
        service.deleteEmployee(id);
        return "Employee deleted successfully";
    }

     @GetMapping("/getByName")
    public List<Employee> getByName(@RequestParam String name) {
        return service.findByName(name);
    }

     @GetMapping ("/getByDepartment")
    public List<Employee> getByDepartment(@RequestParam String department) {
        return service.findByDepartment(department);
    }

     @GetMapping("/getByPhone")
    public List<Employee> getByPhone(@RequestParam String phone) {
        return service.findByPhone(phone);
    }

     @GetMapping("/getByEmail")
    public List<Employee> getByEmail(@RequestParam String email) {
        return service.findByEmail(email);
    }
 
     @PutMapping("/update")
     public Employee updateEmployee( @RequestParam int id,@RequestBody Employee employee) {

         return service.updateEmployee(id, employee);
     }

 

      @GetMapping("/max-salary")
     public Employee getMaxSalaryEmployee() {
         return service.getMaxSalaryEmployee();
     }

      @GetMapping("/min-salary")
     public Employee getMinSalaryEmployee() {
         return service.getMinSalaryEmployee();
     }
      @GetMapping("/rangeBetween")
      public List<Employee> getRange() {
    	  return service.getEmpRange();
      }
}