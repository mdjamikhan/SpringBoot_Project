package com.lpu.demo.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.lpu.demo.entity.Employee;

@Repository

public interface EmployeeRepository  extends JpaRepository<Employee, Integer>{
	
	
     @Query("SELECT e FROM Employee e WHERE e.name = :name")
    List<Employee> findEmployeeByName(@Param("name") String name);

     @Query("SELECT e FROM Employee e WHERE e.department = :dept")
    List<Employee> findEmployeeByDepartment(@Param("dept") String department);

 
     @Query("SELECT e FROM Employee e WHERE e.phone = :phone")
     List<Employee> findEmployeeByPhone(@Param("phone") String phone);
     
     @Query("SELECT e FROM Employee e WHERE e.email = :email")
    List<Employee> findEmployeeByEmail(@Param("email") String email);
     
     @Query("SELECT e FROM Employee e WHERE e.salary = (SELECT MAX(emp.salary) FROM Employee emp)")
     Employee findEmployeeWithMaxSalary();

      @Query("SELECT e FROM Employee e WHERE e.salary = (SELECT MIN(emp.salary) FROM Employee emp)")
     Employee findEmployeeWithMinSalary();
      
      @Query("SELECT e FROM Employee e WHERE e.salary BETWEEN 80000 AND 100000")
      List<Employee> findEmployeesBetweenrange();

}
