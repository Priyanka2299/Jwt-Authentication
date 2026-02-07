package com.example.JWT.controllers;

import com.example.JWT.models.User;
import com.example.JWT.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/home")
public class HomeController {
    @Autowired
    private UserService userService;
//    http://localhost:8081/home/users

    @GetMapping("/users")
    public List<User> getUser(){
        System.out.println("Getting Users");
        return this.userService.getUsers();
    }
    //Get current user -> if a user is logged in currently, it will be the current user

    @GetMapping("/current-user")
    public String getLoggedInUser(Principal principal){         //principal subject/user who is logged in
        return principal.getName();
    }

}
