package com.example.demo.dto;

public class UserProfileUpdateDTO {

    private String name;
    private String phone;
    private String position;

    public UserProfileUpdateDTO() {}

    public UserProfileUpdateDTO(String name, String phone, String position) {
        this.name = name;
        this.phone = phone;
        this.position = position;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
}