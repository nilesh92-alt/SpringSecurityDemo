package com.example.service;

import com.example.entity.Employee;
import com.example.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public void insertData(Employee employee) {
        if (employee != null)
            System.out.println("INto insert method");
        employeeRepository.save(employee);
        System.out.println("Data save sucessfully");
    }

    @Cacheable(cacheNames = "employee", key = "#id")
    public Employee getDetailById(Long id) {
        Employee empDetails = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("No Data found for customer"));

        return empDetails;
    }

    public List<Employee> findAll() {

        Employee employee= new Employee();
        employee.setId(1L);
        employee.setName("Nilesh");
        employee.setEmail("Test@gmail.com");
        employee.setSalary(10000L);

        employeeRepository.save(employee);

        List<Employee> allDetail = employeeRepository.findAll();
        if (allDetail != null) {
            System.out.println("object is not null");
        }
        allDetail.stream().forEach(x -> System.out.println("Data" + x.getId()));
        System.out.println("Final detail " + allDetail);
        return allDetail;
    }
}
