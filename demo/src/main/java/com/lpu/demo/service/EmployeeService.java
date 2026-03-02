package com.lpu.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.demo.Repository.EmployeeRepository;
import com.lpu.demo.entity.Employee;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

     public Employee saveData(Employee e) {
        return repo.save(e);
    }

     public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

     public Employee getEmployeeById(int id) {
        return repo.findById(id).orElse(null);
    }

     public void deleteEmployee(int id) {
        repo.deleteById(id);
    }

     public List<Employee> findByName(String name) {
        return repo.findEmployeeByName(name);
    }

     public List<Employee> findByDepartment(String department) {
        return repo.findEmployeeByDepartment(department);
    }

     public List<Employee> findByPhone(String phone) {
        return repo.findEmployeeByPhone(phone);
    }

     public List<Employee> findByEmail(String email) {
        return repo.findEmployeeByEmail(email);
    }
     public Employee getMaxSalaryEmployee() {
         return repo.findEmployeeWithMaxSalary();
     }

      public Employee getMinSalaryEmployee() {
         return repo.findEmployeeWithMinSalary();
     }
      public Employee updateEmployee(int id, Employee employee) {

          Employee existingEmployee = repo.findById(id).orElse(null);

          if (existingEmployee != null) {
              existingEmployee.setName(employee.getName());
              existingEmployee.setDepartment(employee.getDepartment());
              existingEmployee.setSalary(employee.getSalary());
              existingEmployee.setPhone(employee.getPhone());
              existingEmployee.setEmail(employee.getEmail());

              return repo.save(existingEmployee);
          }

          return null;
      }
      
      public List<Employee> getEmpRange() {
    	  return repo.findEmployeesBetweenrange();
      }
}