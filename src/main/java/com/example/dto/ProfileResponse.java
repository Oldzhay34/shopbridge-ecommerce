package com.example.dto;

import java.time.LocalDate;

public class ProfileResponse {

    private Long id;
    private String name;
    private String email;
    private LocalDate birthday;
    private String sex;
    private String role;

    public ProfileResponse(Long id, String name, String email,
                           LocalDate birthday, String sex, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.birthday = birthday;
        this.sex = sex;
        this.role = role;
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
   public String getEmail() {
        return email;
   }
   public void setEmail(String email) {
        this.email = email;
   }
   public LocalDate getBirthday() {
        return birthday;
   }
   public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
   }
   public String getSex(){
        return sex;
   }

    public void setSex(String sex) {
        this.sex = sex;
    }
    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
}
