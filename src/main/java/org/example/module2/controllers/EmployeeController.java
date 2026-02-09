package org.example.module2.controllers;

import org.example.module2.annotation.VeryImportant;
import org.example.module2.dto.EmployeeDTO;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;


@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {

    @GetMapping(path = "/getSecretMessage")
    public String getMySuperSecretMessage(){
        return "Secret Message:- cdc";
    }

    @GetMapping("/{employeeID}")
    public EmployeeDTO getEmployeeById(@PathVariable("employeeID") Long empId){
        return EmployeeDTO.builder()
                .id(empId)
                .age(25)
                .email("temp@email.com")
                .name("test")
                .build();
    }

    @GetMapping("")
    public String getAllEmployees(@RequestParam(required = false) Integer age,
                                  @RequestParam(required = false) String sortBy){
        return "Hi age "+age+" "+sortBy ;
    }

    @PostMapping()
    public String createNewEmployee(){
        return "Hello createNewEmployee";
    }

    @PutMapping()
    public String updateEmployeeId(){
        return "Employee Updated";
    }

}
