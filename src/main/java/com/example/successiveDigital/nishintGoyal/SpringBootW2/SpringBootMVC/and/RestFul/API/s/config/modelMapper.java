package com.example.successiveDigital.nishintGoyal.SpringBootW2.SpringBootMVC.and.RestFul.API.s.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class modelMapper {
    @Bean
    public ModelMapper modelMapperFunc(){
        return new ModelMapper();
    }
}
