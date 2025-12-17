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

        System.out.println("-----------------JSON------------------");

        ObjectMapper  objectMapper = new ObjectMapper(); //For JSON Conversion (Serialization :- Java Object to JSON String)
        String object = objectMapper.writeValueAsString(student);
        System.out.println(object);
    }
}
