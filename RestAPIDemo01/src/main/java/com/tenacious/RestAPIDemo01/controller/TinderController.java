package com.tenacious.RestAPIDemo01.controller;

import com.tenacious.RestAPIDemo01.dto.Users;
import com.tenacious.RestAPIDemo01.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
public class TinderController {

    @Autowired
    UserService userService ;



    @GetMapping("/getUsers")
    public ResponseEntity<List<Users>> getAllUsersData()
    {
        List<Users> allUsersData = userService.getAllUsersData();
        List<Users> filteredData = userService.filterUsersByGender(allUsersData);

        return ResponseEntity.ok(filteredData);
    }


    @PostMapping("/createUser")
    public String createUser(@RequestBody Users user)
    {
        return "User " + user.getName() + " created successfully!\n" +
                "Details: " + user;
    }

}
