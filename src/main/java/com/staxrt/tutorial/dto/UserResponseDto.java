package com.staxrt.tutorial.dto;

import java.util.Date;

public class UserResponseDto {
    private Long id;
    private String firstname;
    private String lastName;
    private String email;


    
   
    public UserResponseDto() {
    }
   
    public UserResponseDto(Long id, String firstname, String lastName, String email) {
        this.id = id;
        this.firstname = firstname;
        this.lastName = lastName;
        this.email = email;
        
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getFirstname() {
        return firstname;
    }
    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    


}
