package com.example.successiveDigital.nishintGoyal.SpringBootW2.SpringBootMVC.and.RestFul.API.s.services;
import com.example.successiveDigital.nishintGoyal.SpringBootW2.SpringBootMVC.and.RestFul.API.s.dtos.EmployeeDto;
import com.example.successiveDigital.nishintGoyal.SpringBootW2.SpringBootMVC.and.RestFul.API.s.entities.EmployeeEntity;
import com.example.successiveDigital.nishintGoyal.SpringBootW2.SpringBootMVC.and.RestFul.API.s.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private  final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    public EmployeeDto createEmployeeById(EmployeeDto employeeDto) {
      //  ModelMapper mapper=new ModelMapper(); model mapper barr barr nahi banege iski bean banalengw takki barr barr new ke sath nahi banan pade

        EmployeeEntity dtoToEntity=modelMapper.map(employeeDto,EmployeeEntity.class);
        EmployeeEntity saved=employeeRepository.save(dtoToEntity);
        return modelMapper.map(saved,EmployeeDto.class);
    }

    public Optional<EmployeeDto> getEmployeeById(Long id) {
        Optional<EmployeeEntity> employeeEntity= employeeRepository.findById(id);
      //  ModelMapper mapper=new ModelMapper();
        return employeeEntity.map(employeeEntity1 -> modelMapper.map(employeeEntity1,EmployeeDto.class));
    }

    public List<EmployeeDto> getAllEmployee() {
        List<EmployeeEntity> allEntity=employeeRepository.findAll();
        List<EmployeeDto> employeeDtos=new ArrayList<>();
      //  ModelMapper mapper=new ModelMapper();

        for(EmployeeEntity e:allEntity){
            employeeDtos.add(modelMapper.map(e,EmployeeDto.class));
        }
        return employeeDtos;
    }

    public EmployeeDto updateEmployeeById(Long id, EmployeeDto employeeDto) {
        EmployeeEntity employeeEntity=employeeRepository.findById(id).orElse(null);
        modelMapper.map(employeeDto,employeeEntity);
        // ensure id preserve rahe
        employeeEntity.setId(id);
        EmployeeEntity updated=employeeRepository.save(employeeEntity);
        return  modelMapper.map(updated,EmployeeDto.class);
    }

    public boolean deleteEmployeeById(Long id) {
        if(!employeeRepository.existsById(id))
            return  false;

         employeeRepository.deleteById(id);
         return true;
    }

    public EmployeeDto updateEmployeeByIdPatch(Long id, HashMap<String, Object> updates) {
        if(!employeeRepository.existsById(id))
            return null;

        EmployeeEntity employeeEntity=employeeRepository.findById(id).get();

        updates.forEach((key,value)->{
            Field keyToUpdated= ReflectionUtils.findField(EmployeeEntity.class,key);
            keyToUpdated.setAccessible(true);
            ReflectionUtils.setField(keyToUpdated,employeeEntity,value);
        });

        return modelMapper.map(employeeRepository.save(employeeEntity),EmployeeDto.class);
    }
}
