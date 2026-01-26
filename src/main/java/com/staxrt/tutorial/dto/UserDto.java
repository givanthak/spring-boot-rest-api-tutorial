package com.staxrt.tutorial.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class UserDto {

    @NotNull(message = "First name cannot be null")
    @Size(min = 2, message = "First name should have at least 2 characters")
    @Size(max = 50, message = "First name should have at most 50 characters")
    private String firstName;

    @NotNull(message = "Last name cannot be null")
    @Size(min = 2, message = "Last name should have at least 2 characters")
    @Size(max = 50, message = "Last name should have at most 50 characters")
    private String lastName;

    @NotNull(message = "Email cannot be null")
    @Email(message = "Email should be valid")
    @Size(max = 100, message = "Email should have at most 100 characters")
    private String email;

    public UserDto() {
    }

    public UserDto(@NotNull(message = "First name cannot be null") String firstName,
            @NotNull(message = "Last name cannot be null") String lastName,
            @NotNull(message = "Email cannot be null") @Email(message = "Email should be valid") String email
) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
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

    @Override
    public String toString() {
        return "UserDto [firstName=" + firstName + ", lastName=" + lastName + ", email=" + email + "]";
    }

  

    





}
