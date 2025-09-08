package com.example.successiveDigital.nishintGoyal.SpringBootW2.SpringBootMVC.and.RestFul.API.s.dtos;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Setter;

//@Getter
//@Setter
//@AllArgsConstructor
//@NoArgsConstructor
public class EmployeeDto {

    private Long id;
    @NotBlank(message = "Name cannot be blank bro")
    @Size(min=3,max = 10,message = "Number of characters in name should me more than= 3 & less than =10")
    private String name;
    private Integer age;
    private Boolean above18;

    public EmployeeDto(){
    }

    public EmployeeDto(Long id,String name, Integer age, Boolean above18) {
        this.id=id;
        this.name = name;
        this.age = age;
        this.above18 = above18;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Boolean getAbove18() {
        return above18;
    }

    public void setAbove18(Boolean above18) {
        this.above18 = above18;
    }
}
