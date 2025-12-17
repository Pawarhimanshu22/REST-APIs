package com.tenacious.RestAPIDemo01.controller;

import com.tenacious.RestAPIDemo01.dto.Users;
import com.tenacious.RestAPIDemo01.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api")
public class TinderController {

    @Autowired
    UserService userService ;



    @GetMapping("/getUsers")
    public List<Users> getAllUsers()
    {
        List<Users> allUsersData = userService.getAllUsersData();
        return allUsersData;
    }
}
