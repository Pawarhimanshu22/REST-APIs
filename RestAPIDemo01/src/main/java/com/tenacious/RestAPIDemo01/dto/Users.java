package com.tenacious.RestAPIDemo01.dto;

public class Users {
    private String name;
    private String email;
    private String city;
    private int age;
    private String gender;
    private String education;
    private String jobTitle;
    private String interests;


    public Users(String name, String email, String city, int age, String gender, String education, String jobTitle, String interests)
    {
        this.name = name;
        this.email = email;
        this.city = city;
        this.age = age;
        this.gender = gender;
        this.education = education;
        this.jobTitle = jobTitle;
        this.interests = interests;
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

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getInterests() {
        return interests;
    }

    public void setInterests(String interests) {
        this.interests = interests;
    }

    @Override
    public String toString() {
        return "Users{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", city='" + city + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", education='" + education + '\'' +
                ", jobTitle='" + jobTitle + '\'' +
                ", interests='" + interests + '\'' +
                '}';
    }
}