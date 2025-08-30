package com.anushk.jwtexample.DTOs;

import com.anushk.jwtexample.enums.Gender;

public class UserDetailRegisterRequestDTO {

    private String firstName;

    private String lastName;

    private Gender gender;

    private String address;

    private String pinCode;

    public UserDetailRegisterRequestDTO() {
        // Default constructor required by Jackson deserialization
    }

    public UserDetailRegisterRequestDTO(String firstName, String lastName, Gender gender,
            String address, String pinCode) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.address = address;
        this.pinCode = pinCode;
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

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPinCode() {
        return pinCode;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }
}
