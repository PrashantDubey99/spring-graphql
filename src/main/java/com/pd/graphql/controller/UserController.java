package com.pd.graphql.controller;

import com.pd.graphql.entity.User;
import com.pd.graphql.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {
    @Autowired
    UserService userService;

    @MutationMapping
    public User createUser(@Argument String name, @Argument String phone, @Argument String email, @Argument String password){
        User user = new User();
        user.setName(name);
        user.setPhone(phone);
        user.setEmail(email);
        user.setPassword(password);
        return userService.createUser(user);
    }

    @QueryMapping(name = "getUsers")
    public List<User> getAllUser(){
        return userService.findAll();
    }
    @QueryMapping
    public User findUserById(@Argument Long userId){
        return userService.findUserById(userId);
    }
    @MutationMapping
    public boolean deleteUser(@Argument Long userId){
        return userService.deleteUser(userId);
    }
}
