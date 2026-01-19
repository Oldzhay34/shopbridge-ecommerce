package com.example.dto;

public class ProfileDetailsResponse {
    private boolean success;
    private UserProfileDto user;

    public ProfileDetailsResponse() {}

    public ProfileDetailsResponse(boolean success, UserProfileDto user) {
        this.success = success;
        this.user = user;
    }

    public boolean isSuccess() {
        return success;
    }
    public void setSuccess(boolean success) {
        this.success = success;
    }
    public UserProfileDto getUser() {
        return user;
    }
    public void setUser(UserProfileDto user) {
        this.user = user;
    }

    public static class UserProfileDto {
        private Long id;
        private String name;
        private String email;
        private String birthday; // ISO string
        private String sex;

        public UserProfileDto() {}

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
        public String getBirthday() {
            return birthday;
        }
        public void setBirthday(String birthday) {
            this.birthday = birthday;
        }
        public String getSex() {
            return sex;
        }
        public void setSex(String sex) {
            this.sex = sex;
        }
    }
}
