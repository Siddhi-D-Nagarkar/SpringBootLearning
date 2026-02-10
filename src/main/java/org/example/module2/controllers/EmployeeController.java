package org.example.module2.controllers;

import org.example.module2.annotation.VeryImportant;
import org.example.module2.dto.EmployeeDTO;
import org.example.module2.entities.EmployeeEntity;
import org.example.module2.repositories.EmployeeRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;


@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }


    @GetMapping(path = "/getSecretMessage")
    public String getMySuperSecretMessage(){
        return "Secret Message:- cdc";
    }

    @GetMapping("/{employeeID}")
    public EmployeeEntity getEmployeeById(@PathVariable("employeeID") Long empId){
        return employeeRepository.findById(empId).orElse(null);
    }

    @GetMapping("")
    public List<EmployeeEntity> getAllEmployees(@RequestParam(required = false) Integer age,
                                  @RequestParam(required = false) String sortBy){
        return this.employeeRepository.findAll();
    }

    @PostMapping()
    public EmployeeEntity createNewEmployee(@RequestBody EmployeeEntity inputEmp){
        return this.employeeRepository.save(inputEmp);
    }

    @PutMapping()
    public String updateEmployeeId(){
        return "Employee Updated";
    }

}
