package com.example.successiveDigital.nishintGoyal.SpringBootW2.SpringBootMVC.and.RestFul.API.s.controllers;

import com.example.successiveDigital.nishintGoyal.SpringBootW2.SpringBootMVC.and.RestFul.API.s.dtos.EmployeeDto;
import com.example.successiveDigital.nishintGoyal.SpringBootW2.SpringBootMVC.and.RestFul.API.s.exceptions.ResourceNotFoundException;
import com.example.successiveDigital.nishintGoyal.SpringBootW2.SpringBootMVC.and.RestFul.API.s.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
@RequestMapping(path="/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping(path="/create")
    public ResponseEntity<EmployeeDto> createEmployeeById(@RequestBody @Valid EmployeeDto employeeDto){
        EmployeeDto createEmployee=employeeService.createEmployeeById(employeeDto);
        return  new ResponseEntity<>(createEmployee,HttpStatus.CREATED);
    }

    @GetMapping(path="/{id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable Long id) {
        Optional<EmployeeDto> employeeById= employeeService.getEmployeeById(id);

      return employeeById.map(employeeDto -> ResponseEntity.ok(employeeDto))
               .orElseThrow(()->new ResourceNotFoundException("Employee not found"));
    }

    @GetMapping(path="/all")
    public ResponseEntity<List<EmployeeDto>> getAllEmployee(){

        return ResponseEntity.ok(employeeService.getAllEmployee());
    }

    @PutMapping(path="/update/{id}")
    public ResponseEntity<EmployeeDto> updateEmployeeById(@PathVariable Long id,@RequestBody EmployeeDto employeeDto){
        EmployeeDto employee= employeeService.updateEmployeeById(id,employeeDto);
        return ResponseEntity.ok(employee);
    }

    @DeleteMapping(path = "/delete/{id}")
    public ResponseEntity<Boolean> deleteEmployeeById(@PathVariable Long id){
         boolean flag= employeeService.deleteEmployeeById(id);
         if(flag==false){
             return ResponseEntity.notFound().build();
         }
         return ResponseEntity.ok(flag);
    }

    @PatchMapping(path = "patch/{id}")
    public ResponseEntity<EmployeeDto> updateEmployeeByIdPatch(@RequestBody HashMap<String,Object> updates,@PathVariable Long id){
        EmployeeDto employeeDto=employeeService.updateEmployeeByIdPatch(id,updates);
        if(employeeDto==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(employeeDto);
    }
}
