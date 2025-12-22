package com.tenacious.RestAPIDemo01.service;

import com.tenacious.RestAPIDemo01.dto.Users;

import java.util.List;

public interface UserService
{

    List<Users> getAllUsersData();


    List<Users> filterUsersByGender(List<Users> usersList);
}
