package com.example.controller;


import com.example.entity.Employee;
import com.example.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/test")
    public String getName() {
        return "Welcome to spring boot project";
    }

    @PostMapping("/insert")
    public String insertData(@RequestBody Employee employee) {
        System.out.println("Into insert method");
        employeeService.insertData(employee);
        return "Success";
    }

    @GetMapping("/hello")
    public String helloWord() {
        return "welcome to spring security program";
    }

    @GetMapping("/findById/{id}")
    public ResponseEntity<Employee> getEmployeeBy(@PathVariable("id") Long id) {

        System.out.println("Into Get method");
//        Employee detailById = employeeService.getDetailById(id);
        Employee detailById = new Employee();

        return ResponseEntity.ok(detailById);
    }

    @GetMapping("/admin")
    public String adminUser() {
        return "THis is admin user";
    }

    @GetMapping("/user")
    public String applicationUser() {
        return "This is Normal application user";
    }

    @GetMapping("/findall")
    @CacheEvict(cacheNames = "employee", allEntries = true)
    public ResponseEntity getEmployeeAll() {

        System.out.println("Into find all method");
        List<Employee> findAllEmp = employeeService.findAll();

        return ResponseEntity.ok(findAllEmp);
    }
}
