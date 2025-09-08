package com.example.successiveDigital.nishintGoyal.SpringBootW2.SpringBootMVC.and.RestFul.API.s.controllers;

import com.example.successiveDigital.nishintGoyal.SpringBootW2.SpringBootMVC.and.RestFul.API.s.dtos.EmployeeDto;
import com.example.successiveDigital.nishintGoyal.SpringBootW2.SpringBootMVC.and.RestFul.API.s.services.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping(path="/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping(path="/create")
    public EmployeeDto createEmployeeById(@RequestBody EmployeeDto employeeDto){
        EmployeeDto createEmployee=employeeService.createEmployeeById(employeeDto);
        return  createEmployee;
    }

    @GetMapping(path="/{id}")
    public EmployeeDto getEmployeeById(@PathVariable Long id) {
        EmployeeDto employeeById= employeeService.getEmployeeById(id);
        return  employeeById;
    }

    @GetMapping(path="/all")
    public List<EmployeeDto> getAllEmployee(){
        return employeeService.getAllEmployee();
    }

    @PutMapping(path="/update/{id}")
    public EmployeeDto updateEmployeeById(@PathVariable Long id,@RequestBody EmployeeDto employeeDto){
        return employeeService.updateEmployeeById(id,employeeDto);
    }

    @DeleteMapping(path = "/delete/{id}")
    public boolean deleteEmployeeById(@PathVariable Long id){
         return employeeService.deleteEmployeeById(id);
    }

    @PatchMapping(path = "/{id}")
    public EmployeeDto updateEmployeeByIdPatch(@RequestBody HashMap<String,Object> updates,@PathVariable Long id){
        return employeeService.updateEmployeeByIdPatch(id,updates);
    }


}
