package org.example;

import org.codehaus.jackson.map.ObjectMapper;

import java.io.IOException;

//Serialization Example :- Java Object to JSON String
public class App 
{
    public static void main( String[] args ) throws IOException {

        Student student = new Student();
        student.setId(1);
        student.setName("Himanshu Pawar");
        student.setAge(22);
        student.setEmail("himanshupawar2203@gmail.com");
        student.setMobileNumber("7987766445");
        student.setAddress("Indore, Madhya Pradesh");
        student.setCourse("B.Tech IT");
        System.out.println(student);


        Student student1 = new Student();
        student1.setId(2);
        student1.setName("John Doe");
        student1.setAge(21);
        student1.setEmail("rajapawar22@gmail.com");
        student1.setMobileNumber("9876543210");
        student1.setAddress("Mumbai, Maharashtra");
        student1.setCourse("B.Tech CSE");
        System.out.println(student1);

        System.out.println("-----------------JSON------------------");

        ObjectMapper  objectMapper = new ObjectMapper(); //For JSON Conversion (Serialization :- Java Object to JSON String)
        String object1 = objectMapper.writeValueAsString(student);
        String object2 = objectMapper.writeValueAsString(student1);
        System.out.println(object1);

        System.out.println(object2);
    }
}
